import java.util.ArrayList;
import java.util.List;

/**
 * AST del log: un nodo por cada linea del log (setup, turno, accion, sub-linea...).
 * Cada nodo guarda el nombre de la regla de la gramatica de la que sale y los datos
 * de esa linea ya extraidos (jugadores, cartas, numeros...).
 */
public class astPokemon {

    /** Referencia a un Pokemon: "Jugador's Carta" (dueno puede ser null) o solo "Carta". */
    public static class Ref {
        public final String dueno;
        public final String carta;

        public Ref(String dueno, String carta) {
            this.dueno = dueno;
            this.carta = carta;
        }

        public String toString() {
            return dueno == null ? carta : dueno + "'s " + carta;
        }
    }

    public static class Nodo {
        public final String regla;
        public final int linea;
        public final List<String> jugadores = new ArrayList<>();
        public final List<String> cartas = new ArrayList<>();
        public final List<Ref> refs = new ArrayList<>();
        public final List<Integer> numeros = new ArrayList<>();
        public final List<String> palabras = new ArrayList<>();   // palabras clave de la linea (bench, hand...)
        public String nombre;                                     // nombre de ataque/habilidad o condicion
        public final List<Nodo> hijos = new ArrayList<>();

        public Nodo(String regla, int linea) {
            this.regla = regla;
            this.linea = linea;
        }

        public String jug(int i) {
            return i < jugadores.size() ? jugadores.get(i) : null;
        }

        public String carta(int i) {
            return i < cartas.size() ? cartas.get(i) : null;
        }

        public Ref ref(int i) {
            return i < refs.size() ? refs.get(i) : null;
        }

        public int num(int i) {
            return i < numeros.size() ? numeros.get(i) : 0;
        }

        public boolean tiene(String palabra) {
            for (String p : palabras) {
                if (p.equalsIgnoreCase(palabra)) {
                    return true;
                }
            }
            return false;
        }
    }

    /** Devuelve el AST como texto indentado, un nodo por linea. */
    public static String imprimir(Nodo n) {
        StringBuilder sb = new StringBuilder();
        imprimir(n, 0, sb);
        return sb.toString();
    }

    private static void imprimir(Nodo n, int nivel, StringBuilder sb) {
        for (int i = 0; i < nivel; i++) {
            sb.append("  ");
        }
        sb.append(n.regla).append(" (l.").append(n.linea).append(")");
        if (!n.jugadores.isEmpty()) sb.append(" jugadores=").append(n.jugadores);
        if (!n.cartas.isEmpty()) sb.append(" cartas=").append(n.cartas);
        if (!n.refs.isEmpty()) sb.append(" pokemon=").append(n.refs);
        if (!n.numeros.isEmpty()) sb.append(" numeros=").append(n.numeros);
        if (n.nombre != null) sb.append(" nombre=").append(n.nombre);
        sb.append('\n');
        for (Nodo h : n.hijos) {
            imprimir(h, nivel + 1, sb);
        }
    }
}