import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Token;

/**
 * Traductor de logs de Pokémon TCG Live a retransmisión en directo (PL2, Apartado 2).
 *
 * Uso:
 *   java Traductor log.txt [-semilla N] [-o salida.txt]
 *
 * Si el log tiene errores léxicos o sintácticos se muestran y no se traduce.
 * La semilla (por defecto 1) fija las elecciones aleatorias: la misma semilla
 * produce siempre el mismo texto.
 */
public class Traductor {

    public static void main(String[] args) throws IOException {
        PrintStream out = new PrintStream(System.out, true, StandardCharsets.UTF_8);
        String fichero = null, salida = null;
        long semilla = 1;
        for (int i = 0; i < args.length; i++) {
            if (args[i].equals("-semilla") && i + 1 < args.length) {
                try {
                    semilla = Long.parseLong(args[++i]);
                } catch (NumberFormatException ex) {
                    out.println("La semilla tiene que ser un número entero: " + args[i]);
                    System.exit(2);
                }
            } else if (args[i].equals("-o") && i + 1 < args.length) {
                salida = args[++i];
            } else {
                fichero = args[i];
            }
        }
        if (fichero == null) {
            out.println("Uso: java Traductor log.txt [-semilla N] [-o salida.txt]");
            System.exit(2);
        }

        String texto = Files.readString(Path.of(fichero), StandardCharsets.UTF_8);
        if (!texto.endsWith("\n")) texto += "\n";    // casi todas las reglas terminan en NL

        // 1) Análisis léxico y sintáctico (gramática de la PL1)
        PokemonTCGLexer lexer = new PokemonTCGLexer(CharStreams.fromString(texto));
        erroresPokemon erroresLexer = new erroresPokemon("LEXICO");
        lexer.removeErrorListeners();
        lexer.addErrorListener(erroresLexer);
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();
        PokemonTCGParser parser = new PokemonTCGParser(tokens);
        erroresPokemon erroresParser = new erroresPokemon("SINTACTICO");
        parser.removeErrorListeners();
        parser.addErrorListener(erroresParser);
        PokemonTCGParser.GameLogContext arbol = parser.gameLog();
        if (erroresLexer.hayErrores() || erroresParser.hayErrores() || tokens.LA(1) != Token.EOF) {
            System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));
            if (erroresLexer.hayErrores()) erroresLexer.mostrar();
            if (erroresParser.hayErrores()) erroresParser.mostrar();
            System.err.println("LOG RECHAZADO: no se traduce.");
            System.exit(1);
        }

        // 2) Del árbol a la partida (eventos por turno)
        Partida partida = Partida.desdeArbol(arbol);

        // 3) De la partida al texto
        String narracion = new Narrador(partida, semilla).narrar();
        String titulo = partida.jugadores.size() >= 2
                ? "Retransmisión: " + partida.jugadores.get(0) + " contra " + partida.jugadores.get(1)
                : "Retransmisión de la partida";
        String resultado = titulo + "\n\n" + narracion;

        if (salida != null) {
            Files.writeString(Path.of(salida), resultado, StandardCharsets.UTF_8);
            out.println("Retransmisión guardada en " + salida);
        } else {
            out.print(resultado);
        }
    }
}
