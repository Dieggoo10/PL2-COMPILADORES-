import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Tabla de símbolos con ámbitos anidados (Tema 6): una pila de ámbitos,
 * cada uno con una tabla hash nombre -> Simbolo.
 *
 *   - ámbito global: funciones (input y output predefinidas) y variables
 *     globales;
 *   - ámbito de función: parámetros y variables del principio del cuerpo
 *     (comparten ámbito, como pide la especificación);
 *   - ámbito de bloque: cada { } anidado.
 *
 * La búsqueda va del ámbito más interno al global, así que una
 * declaración interna oculta a las de fuera.
 */
public class TablaSimbolos {

    public static class Ambito {
        public final String nombre;
        public final int nivel;
        public final Map<String, Simbolo> simbolos = new LinkedHashMap<>();

        Ambito(String nombre, int nivel) {
            this.nombre = nombre;
            this.nivel = nivel;
        }
    }

    private final Deque<Ambito> pila = new ArrayDeque<>();
    private final boolean volcar;   // imprimir cada ámbito al cerrarlo

    public TablaSimbolos(boolean volcar) { this.volcar = volcar; }

    public void abrir(String nombre) {
        pila.push(new Ambito(nombre, pila.size()));
    }

    public void cerrar() {
        Ambito a = pila.pop();
        if (volcar) {
            System.out.println("  Ámbito " + a.nombre + " (nivel " + a.nivel + "):");
            if (a.simbolos.isEmpty()) System.out.println("      (vacío)");
            for (Simbolo s : a.simbolos.values()) System.out.println("      " + s.describir());
        }
    }

    public Ambito actual() { return pila.peek(); }

    public boolean esGlobal() { return pila.size() == 1; }

    /** Busca solo en el ámbito actual (para detectar redeclaraciones). */
    public Simbolo buscarEnActual(String nombre) {
        return pila.peek().simbolos.get(nombre);
    }

    /** Busca desde el ámbito más interno hasta el global. */
    public Simbolo buscar(String nombre) {
        for (Ambito a : pila) {           // ArrayDeque itera desde la cima
            Simbolo s = a.simbolos.get(nombre);
            if (s != null) return s;
        }
        return null;
    }

    public void insertar(Simbolo s) {
        s.ambito = pila.peek().nombre;
        pila.peek().simbolos.put(s.nombre, s);
    }
}
