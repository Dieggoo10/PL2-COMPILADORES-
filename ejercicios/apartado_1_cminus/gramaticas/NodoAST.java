import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class NodoAST {
    private final String tipo;
    private final String valor;
    private final List<NodoAST> hijos = new ArrayList<>();

    public NodoAST(String tipo) {
        this(tipo, null);
    }

    public NodoAST(String tipo, String valor) {
        this.tipo = Objects.requireNonNull(tipo);
        this.valor = valor;
    }

    public NodoAST agregarHijo(NodoAST hijo) {
        hijos.add(Objects.requireNonNull(hijo));
        return this;
    }

    public String getTipo() { return tipo; }
    public String getValor() { return valor; }
    public List<NodoAST> getHijos() { return List.copyOf(hijos); }

    public void imprimir() { imprimir(0); }

    private void imprimir(int profundidad) {
        String etiqueta = tipo;
        if (valor != null) {
            etiqueta += ": " + valor;
        }
        System.out.println("  ".repeat(profundidad) + etiqueta);
        for (NodoAST hijo : hijos) {
            hijo.imprimir(profundidad + 1);
        }
    }
}