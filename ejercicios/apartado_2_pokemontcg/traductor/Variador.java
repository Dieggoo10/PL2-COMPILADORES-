import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * Elige entre varias formas de decir lo mismo.
 *
 * - La elección es aleatoria, pero con un generador inicializado con la
 *   semilla: la misma semilla da siempre el mismo texto.
 * - Para cada tipo de frase (la "clave") recuerda las últimas opciones
 *   usadas y no las repite mientras queden otras: así dos frases cercanas
 *   del mismo tipo no salen con la misma fórmula.
 */
public class Variador {

    private final Random azar;
    private final Map<String, Deque<Integer>> recientes = new HashMap<>();

    public Variador(long semilla) {
        azar = new Random(semilla);
    }

    /** Devuelve una de las opciones, evitando las usadas hace poco con la misma clave. */
    public String elige(String clave, String... opciones) {
        if (opciones.length == 1) return opciones[0];
        Deque<Integer> usadas = recientes.computeIfAbsent(clave, k -> new ArrayDeque<>());
        // Se recuerdan tantas como se pueda sin bloquear la elección
        // (con 2 opciones se alternan; con 5 no se repite ninguna de las 3 últimas).
        int memoria = Math.min(opciones.length - 1, Math.max(1, opciones.length * 2 / 3));
        List<Integer> libres = new ArrayList<>();
        for (int i = 0; i < opciones.length; i++) {
            if (!usadas.contains(i)) libres.add(i);
        }
        // Además, si se puede, que no empiece por el mismo verbo que las últimas
        // elecciones de cualquier tipo ("recurrió a X ... y recurrió a Y").
        List<Integer> sinVerboRepetido = new ArrayList<>();
        for (int i : libres) {
            if (!verbosRecientes.contains(primeraPalabra(opciones[i]))) sinVerboRepetido.add(i);
        }
        if (!sinVerboRepetido.isEmpty()) libres = sinVerboRepetido;
        int elegida = libres.get(azar.nextInt(libres.size()));
        usadas.addLast(elegida);
        while (usadas.size() > memoria) usadas.removeFirst();
        verbosRecientes.addLast(primeraPalabra(opciones[elegida]));
        while (verbosRecientes.size() > 8) verbosRecientes.removeFirst();
        return opciones[elegida];
    }

    private final Deque<String> verbosRecientes = new ArrayDeque<>();

    /** Primera palabra "de contenido" de la plantilla (salta marcadores como {J}). */
    private static String primeraPalabra(String plantilla) {
        for (String w : plantilla.trim().split("[\\s,:]+")) {
            if (!w.isEmpty() && !w.startsWith("{")) return w.toLowerCase();
        }
        return "";
    }

    /** Verdadero con probabilidad p (para decidir si se añade un detalle opcional). */
    public boolean probabilidad(double p) {
        return azar.nextDouble() < p;
    }
}
