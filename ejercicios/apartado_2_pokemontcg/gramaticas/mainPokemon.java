import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeWalker;

public class mainPokemon {

    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            System.err.println("Uso: java mainPokemon ../logs_tcg_live/partida.txt [--turnos]");
            return;
        }
        Path entrada = Path.of(args[0]);
        String texto = Files.readString(entrada, StandardCharsets.UTF_8);
        if (!texto.endsWith("\n")) {
            texto += "\n";    // casi todas las reglas terminan en NL
        }

        // 1) Analisis lexico
        PokemonTCGLexer lexer = new PokemonTCGLexer(CharStreams.fromString(texto));
        erroresPokemon erroresLexer = new erroresPokemon("LEXICO");
        lexer.removeErrorListeners();
        lexer.addErrorListener(erroresLexer);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();
        if (erroresLexer.hayErrores()) {
            erroresLexer.mostrar();
            System.err.println("LOG RECHAZADO: errores lexicos.");
            System.exit(1);
        }

        // 2) Analisis sintactico
        PokemonTCGParser parser = new PokemonTCGParser(tokens);
        erroresPokemon erroresParser = new erroresPokemon("SINTACTICO");
        parser.removeErrorListeners();
        parser.addErrorListener(erroresParser);
        ParseTree arbol = parser.gameLog();
        if (erroresParser.hayErrores() || tokens.LA(1) != Token.EOF) {
            erroresParser.mostrar();
            System.err.println("LOG RECHAZADO: errores sintacticos.");
            System.exit(1);
        }
        System.out.println("LOG ACEPTADO por la gramatica.");

        // 3) Visitor: arbol de ANTLR -> AST propio
        astPokemon.Nodo ast = new constructorAst().visit(arbol);
        String textoAST = astPokemon.imprimir(ast);
        

        // 4) Listener: ParseTreeWalker recorre el arbol y el listener acumula el estado de la partida
        analizadorPartida analizador = new analizadorPartida();
        ParseTreeWalker.DEFAULT.walk(analizador, arbol);
        
        System.out.println("=== RESUMEN DE LA PARTIDA ===");
        System.out.print(analizador.resumen());

        System.out.println("=== SE HA CREADO UNA CARPETA EN /salidas ===");
        System.out.println("=== CONTIENE EL AST, EL RESUMEN Y EL ANALISIS POR TURNOS  ===");

        // 5) Guardado en carpeta individual dentro de salidas/
        String nombreArchivo = entrada.getFileName().toString();
        String nombrePartida = nombreArchivo.contains(".")
                ? nombreArchivo.substring(0, nombreArchivo.lastIndexOf('.'))
                : nombreArchivo;

        Path carpetaSalida = Path.of("salidas", nombrePartida);
        Files.createDirectories(carpetaSalida);

        Files.writeString(carpetaSalida.resolve("ast.txt"), textoAST, StandardCharsets.UTF_8);
        Files.writeString(carpetaSalida.resolve("turnos.txt"), analizador.traza(), StandardCharsets.UTF_8);
        Files.writeString(carpetaSalida.resolve("resumen.txt"), analizador.resumen(), StandardCharsets.UTF_8);
    }
}