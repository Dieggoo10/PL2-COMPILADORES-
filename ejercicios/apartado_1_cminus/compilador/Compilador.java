import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;

/**
 * Compilador de C- a RISC-V (PL2).
 *
 * Uso:
 *   java Compilador [-tabla] [-O0] fichero.c [salida.s]
 *   java Compilador [-tabla] [-O0] carpeta [carpeta_salida]   (compila todos los .c)
 *
 * Fases: análisis léxico y sintáctico (ANTLR) -> análisis semántico con
 * tabla de símbolos -> generación de código. Si alguna fase encuentra
 * errores se muestran todos y no se genera el .s.
 * Con -tabla se muestra el contenido de cada ámbito al cerrarlo.
 * Con -O0 se desactivan las optimizaciones (plegado de constantes y
 * mirilla), para comparar el código antes y después.
 */
public class Compilador {

    /** Optimizaciones activas (por defecto sí; -O0 las desactiva). */
    private static boolean optimizar = true;

    public static void main(String[] args) throws IOException {
        boolean tabla = false;
        List<String> resto = new ArrayList<>();
        for (String a : args) {
            if (a.equals("-tabla")) tabla = true;
            else if (a.equals("-O0")) optimizar = false;
            else resto.add(a);
        }
        if (resto.isEmpty() || resto.size() > 2) {
            System.out.println("Uso: java Compilador [-tabla] [-O0] fichero.c [salida.s]");
            System.out.println("     java Compilador [-tabla] [-O0] carpeta [carpeta_salida]");
            System.exit(2);
        }
        Path entrada = Path.of(resto.get(0));
        if (Files.isDirectory(entrada)) {
            List<Path> ficheros;
            try (Stream<Path> s = Files.list(entrada)) {
                ficheros = s.filter(p -> p.toString().endsWith(".c"))
                    .sorted(Comparator.comparing(p -> p.getFileName().toString())).toList();
            }
            Path destino = resto.size() == 2 ? Path.of(resto.get(1)) : null;
            if (destino != null) Files.createDirectories(destino);
            int aceptados = 0;
            for (Path p : ficheros) {
                Path s = salidaPorDefecto(p);
                if (destino != null) s = destino.resolve(s.getFileName());
                if (compilar(p, s, tabla)) aceptados++;
            }
            System.out.println();
            System.out.println(aceptados + " de " + ficheros.size() + " programas compilados sin errores.");
            return;
        }
        if (!Files.isRegularFile(entrada)) {
            System.out.println("No existe el fichero: " + entrada.toAbsolutePath());
            System.exit(2);
        }
        Path salida = resto.size() == 2 ? Path.of(resto.get(1)) : salidaPorDefecto(entrada);
        System.exit(compilar(entrada, salida, tabla) ? 0 : 1);
    }

    /** prog.c -> prog.s; si no acaba en .c se añade .s (nunca coincide con la entrada). */
    private static Path salidaPorDefecto(Path c) {
        String n = c.getFileName().toString();
        String base = n.endsWith(".c") ? n.substring(0, n.length() - 2) : n;
        return c.resolveSibling(base + ".s");
    }

    /** Compila un fichero. Devuelve true si no hay errores y se ha generado el .s. */
    public static boolean compilar(Path fuente, Path salida, boolean volcarTabla) throws IOException {
        System.out.println();
        System.out.println("=== " + fuente.getFileName());
        // Nunca se escribe ni se borra el propio fichero de entrada.
        if (Files.exists(salida) && Files.isSameFile(fuente, salida)) {
            System.out.println("El fichero de salida no puede ser el mismo que el de entrada: " + salida);
            return false;
        }
        Errores errores = new Errores();

        // 1. Análisis léxico y sintáctico
        CMinusLexer lexer = new CMinusLexer(CharStreams.fromPath(fuente, StandardCharsets.UTF_8));
        lexer.removeErrorListeners();
        lexer.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> r, Object o, int linea, int col,
                                    String msg, RecognitionException e) {
                String texto = msg.replaceFirst("^token recognition error at: ", "");
                errores.lexico(linea, "símbolo no reconocido " + texto + " (columna " + (col + 1) + ")");
            }
        });
        CMinusParser parser = new CMinusParser(new CommonTokenStream(lexer));
        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> r, Object o, int linea, int col,
                                    String msg, RecognitionException e) {
                errores.sintactico(linea, traducir(msg) + " (columna " + (col + 1) + ")");
            }
        });
        CMinusParser.ProgramContext arbol = parser.program();

        // 2. Análisis semántico (solo si el árbol está bien formado)
        AnalizadorSemantico sem = null;
        if (!errores.hay()) {
            if (volcarTabla) System.out.println("Tabla de símbolos:");
            sem = new AnalizadorSemantico(errores, volcarTabla);
            sem.visit(arbol);
        }

        // 3. Generación de código
        String codigo = null;
        if (!errores.hay()) {
            try {
                codigo = new GeneradorRiscV(sem, arbol, optimizar).generar();
                if (optimizar) codigo = new Mirilla().optimizar(codigo);
            } catch (GeneradorRiscV.LimiteExcedido e) {
                errores.limite(e.linea, e.getMessage());
            }
        }

        for (String m : errores.avisos()) System.out.println(m);
        if (errores.hay()) {
            for (String m : errores.lista()) System.out.println(m);
            System.out.println("Programa RECHAZADO: " + errores.cantidad()
                + (errores.cantidad() == 1 ? " error" : " errores") + ". No se genera código.");
            Files.deleteIfExists(salida);    // no dejar un .s de una compilación anterior
            return false;
        }
        Files.writeString(salida, codigo, StandardCharsets.UTF_8);
        System.out.println("Programa ACEPTADO. Código generado en " + salida);
        return true;
    }

    /** Traduce al castellano los mensajes más habituales de ANTLR. */
    private static String traducir(String msg) {
        return msg
            .replace("extraneous input", "sobra")
            .replace("mismatched input", "no se esperaba")
            .replace("missing", "falta")
            .replace("no viable alternative at input", "no se reconoce la construcción")
            .replace(" expecting ", "; se esperaba ")
            .replace("<EOF>", "fin de fichero");
    }
}
