import java.util.ArrayList;
import java.util.List;

/**
 * Optimización de mirilla (peephole) sobre el ensamblador ya generado.
 *
 * Se mira cada instrucción junto con la siguiente. Entre las dos solo puede
 * haber comentarios o líneas en blanco: una etiqueta corta la ventana,
 * porque a ella se puede llegar saltando desde otro sitio, y entonces los
 * registros pueden tener otros valores.
 *
 * Reglas:
 *  1. sw rA, X   seguido de  lw rB, X    -> el lw sobra (rB == rA) o es mv rB, rA
 *     (el valor que se acaba de guardar sigue en rA: no hace falta leerlo).
 *  2. lw rA, X   seguido de  lw rB, X    -> el segundo es mv rB, rA (o sobra)
 *     siempre que rA no sea el registro base de X.
 *  3. lw rA, X   seguido de  sw rA, X    -> el sw sobra (guarda lo mismo que hay).
 *  4. mv rA, rA                          -> sobra.
 *  5. j L        seguido de  L:          -> sobra (salta a la instrucción siguiente).
 *
 * Se repite hasta que no cambia nada, porque al quitar una instrucción
 * pueden quedar juntas otras dos a las que se les puede aplicar una regla.
 */
public class Mirilla {

    /** Número de instrucciones eliminadas en la última llamada a optimizar. */
    public int eliminadas;

    public String optimizar(String codigo) {
        List<String> lineas = new ArrayList<>(List.of(codigo.split("\n", -1)));
        eliminadas = 0;
        boolean cambio = true;
        while (cambio) {
            cambio = false;
            for (int i = 0; i < lineas.size(); i++) {
                String[] a = instruccion(lineas.get(i));
                if (a == null) continue;

                // Regla 4: mv rA, rA
                if (a[0].equals("mv") && a.length == 3 && a[1].equals(a[2])) {
                    lineas.remove(i);
                    eliminadas++;
                    cambio = true;
                    i--;
                    continue;
                }

                // Regla 5: j L justo antes de L:
                if (a[0].equals("j") && a.length == 2 && saltaALaSiguiente(lineas, i, a[1])) {
                    lineas.remove(i);
                    eliminadas++;
                    cambio = true;
                    i--;
                    continue;
                }

                int j = siguiente(lineas, i);
                if (j < 0) continue;
                String[] b = instruccion(lineas.get(j));
                if (b == null || a.length != 3 || b.length != 3 || !a[2].equals(b[2])) continue;
                String dir = a[2];

                if (a[0].equals("sw") && b[0].equals("lw")) {                     // Regla 1
                    reemplazar(lineas, j, a[1], b[1], "el valor ya está en " + a[1]);
                    cambio = true;
                } else if (a[0].equals("lw") && b[0].equals("lw")
                           && !a[1].equals(base(dir))) {                           // Regla 2
                    reemplazar(lineas, j, a[1], b[1], "ya se ha cargado en " + a[1]);
                    cambio = true;
                } else if (a[0].equals("lw") && b[0].equals("sw") && a[1].equals(b[1])
                           && !a[1].equals(base(dir))) {                           // Regla 3
                    lineas.remove(j);
                    eliminadas++;
                    cambio = true;
                }
            }
        }
        return String.join("\n", lineas);
    }

    /** El lw de la línea j pasa a ser mv destino, origen; si son el mismo registro, desaparece. */
    private void reemplazar(List<String> lineas, int j, String origen, String destino, String motivo) {
        if (origen.equals(destino)) {
            lineas.remove(j);
            eliminadas++;
        } else {
            // No se elimina ninguna instrucción, pero un mv no accede a memoria.
            lineas.set(j, String.format("        %-7s %-15s# mirilla: %s", "mv", destino + ", " + origen, motivo));
        }
    }

    /** ¿Las líneas que siguen a i (antes de la próxima instrucción) incluyen la etiqueta L? */
    private static boolean saltaALaSiguiente(List<String> lineas, int i, String etiqueta) {
        for (int k = i + 1; k < lineas.size(); k++) {
            String l = lineas.get(k).strip();
            if (l.isEmpty() || l.startsWith("#")) continue;
            if (l.endsWith(":")) {
                if (l.equals(etiqueta + ":")) return true;
                continue;                       // otra etiqueta: puede venir L después
            }
            return false;                       // hay una instrucción antes de L
        }
        return false;
    }

    /** Índice de la siguiente instrucción, saltando comentarios y líneas vacías; -1 si antes hay una etiqueta. */
    private static int siguiente(List<String> lineas, int i) {
        for (int k = i + 1; k < lineas.size(); k++) {
            String l = lineas.get(k).strip();
            if (l.isEmpty() || l.startsWith("#")) continue;
            return instruccion(lineas.get(k)) != null ? k : -1;
        }
        return -1;
    }

    /**
     * Separa una línea de instrucción en {operación, operando1, ...}.
     * Devuelve null si no es una instrucción (etiqueta, directiva, comentario).
     */
    private static String[] instruccion(String linea) {
        if (linea.isEmpty() || !Character.isWhitespace(linea.charAt(0))) return null;   // etiqueta
        String l = linea.strip();
        int c = l.indexOf('#');
        if (c >= 0) l = l.substring(0, c).strip();
        if (l.isEmpty() || l.startsWith(".")) return null;
        String[] partes = l.split("\\s+", 2);
        if (partes.length == 1) return new String[] { partes[0] };
        String[] ops = partes[1].split(",");
        String[] r = new String[ops.length + 1];
        r[0] = partes[0];
        for (int k = 0; k < ops.length; k++) r[k + 1] = ops[k].strip();
        return r;
    }

    /** Registro base de una dirección "desplazamiento(registro)". */
    private static String base(String dir) {
        int p = dir.indexOf('('), q = dir.indexOf(')');
        return p >= 0 && q > p ? dir.substring(p + 1, q) : "";
    }
}
