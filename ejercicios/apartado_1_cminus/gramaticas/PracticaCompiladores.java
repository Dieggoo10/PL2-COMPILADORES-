import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.tree.ParseTree;

public class PracticaCompiladores{
    public static void main(String[] args) {
        // Sin argumentos analiza ../pruebas_cminus; con uno, un archivo o carpeta.
        if (args.length > 1) {
            System.out.println("Uso: PracticaCompiladores [archivo.c | carpeta]");
            return;
        }
        Path entrada = Path.of(args.length == 0 ? "../pruebas_cminus" : args[0]);
        if (Files.isRegularFile(entrada)) {
            analizarArchivo(entrada);
            return;
        }
        if (!Files.isDirectory(entrada)) {
            System.out.println("No existe el archivo o carpeta: " + entrada.toAbsolutePath());
            return;
        }
        try (Stream<Path> archivos = Files.list(entrada)) {
            var lista = archivos.filter(Files::isRegularFile)
                .filter(p -> p.toString().endsWith(".c"))
                .sorted(Comparator.comparing(p -> p.getFileName().toString()))
                .toList();
            if (lista.isEmpty()) {
                System.out.println("No hay archivos .c en: " + entrada.toAbsolutePath());
            }
            for (Path archivo : lista) analizarArchivo(archivo);
        } catch (IOException e) {
            System.out.println("No se pudo leer la carpeta: " + e.getMessage());
        }
    }

    private static void analizarArchivo(Path archivo) {
        System.out.println();
        System.out.println("Archivo: " + archivo.getFileName());
        int[] errores = {0};
        BaseErrorListener detector = new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer,
                    Object simbolo, int linea, int columna,
                    String mensaje, RecognitionException e) {
                errores[0]++;
                String fase = recognizer instanceof Lexer ? "LEXICO" : "SINTACTICO";
                System.out.println("  [" + fase + "] " + archivo.getFileName()
                    + " - linea " + linea + ", columna " + (columna + 1)
                    + ": " + mensaje);
            }
        };
        try {
            CMinusLexer lexer = new CMinusLexer(
                CharStreams.fromPath(archivo, StandardCharsets.UTF_8));
            lexer.removeErrorListeners();
            lexer.addErrorListener(detector);
            CMinusParser parser = new CMinusParser(new CommonTokenStream(lexer));
            parser.removeErrorListeners();
            parser.addErrorListener(detector);
            ParseTree arbol = parser.program();
            System.out.println(errores[0] == 0
                ? "Resultado: ACEPTADO" : "Resultado: RECHAZADO");
            if (errores[0] == 0) {
                NodoAST ast = new ConstructorAST().visit(arbol);
                System.out.println("AST:");
                ast.imprimir();
            }
        } catch (IOException e) {
            System.out.println("ERROR DE LECTURA: " + e.getMessage());
        }
    }
}