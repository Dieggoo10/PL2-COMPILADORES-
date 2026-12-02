import java.util.ArrayList;
import java.util.List;

/**
 * Entrada de la tabla de símbolos.
 *
 * Guarda lo que necesitan el análisis semántico (categoría, tipo, si es
 * array, parámetros de una función) y la generación de código (dónde vive
 * cada variable: etiqueta global o desplazamiento respecto a s0, y el
 * tamaño del marco de cada función).
 */
public class Simbolo {
    public enum Categoria { VARIABLE, PARAMETRO, FUNCION }

    public final String nombre;
    public final Categoria categoria;
    public final Tipo tipo;            // tipo de la variable o tipo de retorno
    public final boolean esArray;      // variable o parámetro array
    public final int linea;            // línea de la declaración (0 = predefinida)

    public int tamano;                 // nº de elementos (solo arrays declarados)
    public boolean global;             // variable global (vive en .data)
    public int desplazamiento;         // locales y parámetros: posición respecto a s0
    public String ambito;              // nombre del ámbito donde se declaró

    // Solo funciones
    public final List<Simbolo> parametros = new ArrayList<>();
    public final List<Simbolo> locales = new ArrayList<>();   // de todos sus bloques
    public int tamanoMarco;            // bytes del registro de activación
    public boolean predefinida;        // input y output

    public Simbolo(String nombre, Categoria categoria, Tipo tipo, boolean esArray, int linea) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.tipo = tipo;
        this.esArray = esArray;
        this.linea = linea;
    }

    public boolean esFuncion() { return categoria == Categoria.FUNCION; }

    /** Descripción de una línea para el volcado de la tabla (opción -tabla). */
    public String describir() {
        StringBuilder sb = new StringBuilder();
        String cat = categoria == Categoria.VARIABLE ? "variable" : categoria == Categoria.PARAMETRO ? "parámetro" : "función";
        sb.append(String.format("%-12s %-9s %-5s", nombre, cat, tipo));
        if (esFuncion()) {
            sb.append(" (");
            for (int i = 0; i < parametros.size(); i++) {
                Simbolo p = parametros.get(i);
                if (i > 0) sb.append(", ");
                sb.append(p.tipo).append(p.esArray ? "[]" : "");
            }
            sb.append(")");
            if (!predefinida) sb.append("  marco=").append(tamanoMarco).append(" bytes");
            else sb.append("  predefinida");
        } else {
            if (esArray) sb.append(tamano > 0 ? "[" + tamano + "]" : "[] (referencia)");
            sb.append(global ? "  global" : "  " + desplazamiento + "(s0)");
        }
        if (linea > 0) sb.append("  línea ").append(linea);
        return sb.toString();
    }
}
