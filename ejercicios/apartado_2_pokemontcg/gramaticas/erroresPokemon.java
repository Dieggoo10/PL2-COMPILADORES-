import java.util.ArrayList;
import java.util.List;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.Lexer;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;


public final class erroresPokemon extends BaseErrorListener {

    private final String fase;
    private final List<String> errores = new ArrayList<>();

    public erroresPokemon(String fase) {
        this.fase = fase;
    }

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                            int line, int charPositionInLine, String msg,
                            RecognitionException e) {
        StringBuilder sb = new StringBuilder();
        sb.append('[').append(fase).append("] linea ").append(line)
          .append(':').append(charPositionInLine).append(" -> ").append(msg);

        CharStream cs = null;
        int longitud = 1;
        if (offendingSymbol instanceof Token) {
            Token t = (Token) offendingSymbol;
            cs = t.getInputStream();
            longitud = Math.max(1, t.getStopIndex() - t.getStartIndex() + 1);
        } else if (recognizer instanceof Lexer) {
            cs = ((Lexer) recognizer).getInputStream();
        }

        String textoLinea = lineaDeEntrada(cs, line);
        if (textoLinea != null) {
            sb.append('\n').append("    ").append(textoLinea);
            sb.append('\n').append("    ");
            for (int i = 0; i < charPositionInLine; i++) {
                sb.append(' ');
            }
            for (int i = 0; i < longitud; i++) {
                sb.append('^');
            }
        }
        errores.add(sb.toString());
    }

    /** Devuelve la linea (1-based) del texto de entrada, sin salto de linea, o null. */
    private static String lineaDeEntrada(CharStream cs, int linea) {
        if (cs == null || linea < 1) {
            return null;
        }
        String todo = cs.toString();
        String[] lineas = todo.split("\r?\n", -1);
        if (linea > lineas.length) {
            return null;
        }
        return lineas[linea - 1];
    }

    public boolean hayErrores() {
        return !errores.isEmpty();
    }

    public int cantidad() {
        return errores.size();
    }

    public List<String> lista() {
        return new ArrayList<>(errores);
    }

    public void mostrar() {
        for (String e : errores) {
            System.err.println(e);
        }
        System.err.println("(" + errores.size() + " error(es) " + fase + ")");
    }
}