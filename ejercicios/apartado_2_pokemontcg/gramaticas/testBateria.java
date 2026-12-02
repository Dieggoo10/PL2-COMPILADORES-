import org.antlr.v4.runtime.*;
import java.io.File;
import java.nio.charset.StandardCharsets;

public class testBateria {
    public static void main(String[] args) {
        File carpeta = new File("../logs_tcg_live"); 
        File[] archivos = carpeta.listFiles((dir, name) -> name.endsWith(".txt"));

        if (archivos == null || archivos.length == 0) {
            System.out.println("No se encontraron archivos .txt en la carpeta especificada.");
            return;
        }

        int exitos = 0;
        int fallos = 0;

        System.out.println("Iniciando batería de pruebas...");
        System.out.println("=========================================");

        for (File archivo : archivos) {
            System.out.print("Analizando " + archivo.getName() + " ... ");
            
            try {
                // 1. Cargar el archivo forzando UTF-8 (vital para evitar errores de codificación)
                CharStream input = CharStreams.fromFileName(archivo.getAbsolutePath(), StandardCharsets.UTF_8);
                
                // 2. Instanciar Lexer y Parser
                PokemonTCGLexer lexer = new PokemonTCGLexer(input);
                CommonTokenStream tokens = new CommonTokenStream(lexer);
                PokemonTCGParser parser = new PokemonTCGParser(tokens);
                
                // 3. Quitar el ErrorListener por defecto e inyectar el nuestro
                parser.removeErrorListeners();
                ContadorErrores errorListener = new ContadorErrores();
                parser.addErrorListener(errorListener);
                
                // 4. Lanzar la regla principal de la gramática
                parser.gameLog(); 
                
                // 5. Evaluar el resultado
                if (errorListener.tieneErrores()) {
                    System.out.println(" FALLO (" + errorListener.getContador() + " errores sintácticos)");
                    fallos++;
                } else {
                    System.out.println(" ÉXITO");
                    exitos++;
                }
                
            } catch (Exception e) {
                System.out.println(" ERROR FATAL de lectura: " + e.getMessage());
                fallos++;
            }
        }

        System.out.println("=========================================");
        System.out.println("Resultados de la batería:");
        System.out.println("Total procesados : " + (exitos + fallos));
        System.out.println("Correctos        : " + exitos);
        System.out.println("Fallidos         : " + fallos);
    }
}

// Clase auxiliar para atrapar y contar los errores sin que colapsen la consola
class ContadorErrores extends BaseErrorListener {
    private int contador = 0;

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line, int charPositionInLine, String msg, RecognitionException e) {
        contador++;
        // Descomenta la siguiente línea si quieres ver el detalle exacto de dónde falla cada archivo:
        System.err.println("\n    [Línea " + line + ":" + charPositionInLine + "] " + msg);
    }

    public boolean tieneErrores() {
        return contador > 0;
    }

    public int getContador() {
        return contador;
    }
}