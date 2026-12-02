import java.util.ArrayList;
import java.util.List;

/** Lista de errores encontrados (léxicos, sintácticos y semánticos). */
public class Errores {
    private final List<String> mensajes = new ArrayList<>();

    public void lexico(int linea, String msg)     { mensajes.add("Error léxico (línea " + linea + "): " + msg); }
    public void sintactico(int linea, String msg) { mensajes.add("Error sintáctico (línea " + linea + "): " + msg); }
    public void semantico(int linea, String msg)  { mensajes.add("Error semántico (línea " + linea + "): " + msg); }
    public void limite(int linea, String msg)     { mensajes.add("Error (línea " + linea + "): " + msg); }

    public boolean hay() { return !mensajes.isEmpty(); }
    public int cantidad() { return mensajes.size(); }
    public List<String> lista() { return mensajes; }
}
