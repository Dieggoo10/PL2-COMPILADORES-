import java.util.List;

/**
 * Utilidades de redacción en castellano: números en letra, concordancia de
 * número, enumeraciones, ordinales y mayúsculas.
 */
public final class Texto {

    private Texto() { }

    private static final String[] NUMEROS = {
        "cero", "uno", "dos", "tres", "cuatro", "cinco", "seis", "siete", "ocho", "nueve",
        "diez", "once", "doce", "trece", "catorce", "quince", "dieciséis", "diecisiete",
        "dieciocho", "diecinueve", "veinte"
    };

    private static final String[] ORDINALES = {
        "", "primer", "segundo", "tercer", "cuarto", "quinto", "sexto", "séptimo",
        "octavo", "noveno", "décimo", "undécimo", "duodécimo"
    };

    /** Número en letra (hasta veinte) delante de un sustantivo: "un premio", "una carta", "tres cartas". */
    public static String numero(int n, boolean femenino) {
        if (n == 1) return femenino ? "una" : "un";
        if (n >= 0 && n < NUMEROS.length) return NUMEROS[n];
        return Integer.toString(n);
    }

    /**
     * Junta los nombres repetidos: [Frillish, Riolu, Frillish] -> [prefijo+"dos Frillish", prefijo+"Riolu"]
     * (en el orden de la primera aparición).
     */
    public static List<String> agrupar(List<String> nombres, String prefijo) {
        java.util.Map<String, Integer> cuenta = new java.util.LinkedHashMap<>();
        for (String n : nombres) cuenta.merge(n, 1, Integer::sum);
        List<String> r = new java.util.ArrayList<>();
        cuenta.forEach((n, k) -> r.add(prefijo + (k == 1 ? n : numero(k, true) + " " + n)));
        return r;
    }

    /** "una carta", "tres cartas", "un premio", "dos premios"... */
    public static String cantidad(int n, String singular, String plural, boolean femenino) {
        return numero(n, femenino) + " " + (n == 1 ? singular : plural);
    }

    public static String cartas(int n) {
        return cantidad(n, "carta", "cartas", true);
    }

    public static String premios(int n) {
        return cantidad(n, "premio", "premios", false);
    }

    /** Ordinal masculino apocopado delante del sustantivo: "primer turno", "tercer premio". */
    public static String ordinal(int n) {
        return n > 0 && n < ORDINALES.length ? ORDINALES[n] : n + ".º";
    }

    /**
     * Enumeración: "A", "A y B", "A, B y C". La conjunción pasa a "e" delante
     * de una palabra que empieza por el sonido i ("Riolu e Ivysaur").
     */
    public static String lista(List<String> elementos) {
        int n = elementos.size();
        if (n == 0) return "";
        if (n == 1) return elementos.get(0);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n - 1; i++) {
            if (i > 0) sb.append(", ");
            sb.append(elementos.get(i));
        }
        sb.append(conjuncion(elementos.get(n - 1))).append(elementos.get(n - 1));
        return sb.toString();
    }

    /** " y " o " e " según cómo empiece la palabra siguiente. */
    public static String conjuncion(String siguiente) {
        String s = siguiente.toLowerCase();
        boolean sonidoI = (s.startsWith("i") || s.startsWith("hi")) && !s.startsWith("hie") && !s.startsWith("ia")
                && !s.startsWith("io") && !s.startsWith("iu");
        return sonidoI ? " e " : " y ";
    }

    /** Primera letra en mayúscula (saltando signos de apertura). */
    public static String mayuscula(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLetter(c)) {
                return s.substring(0, i) + Character.toUpperCase(c) + s.substring(i + 1);
            }
            if (c != '¡' && c != '¿' && c != ' ') break;
        }
        return s;
    }

    /** Cierra una frase: mayúscula inicial y punto final (si no termina ya en signo). */
    public static String frase(String s) {
        s = s.strip();
        if (s.isEmpty()) return s;
        char ult = s.charAt(s.length() - 1);
        if (ult != '.' && ult != '!' && ult != '?') s += ".";
        s = mayuscula(s);
        // Tras "!" o "?" empieza otra frase: mayúscula (saltando el "¡" de apertura).
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("([!?] +¡?)(\\p{Ll})").matcher(s);
        StringBuilder sb = new StringBuilder();
        while (m.find()) m.appendReplacement(sb, m.group(1) + m.group(2).toUpperCase());
        m.appendTail(sb);
        return sb.toString();
    }

    /** Sustituye {clave} por su valor: rellenar("{a} y {b}", "a", x, "b", y). */
    public static String rellenar(String plantilla, Object... pares) {
        String s = plantilla;
        for (int i = 0; i + 1 < pares.length; i += 2) {
            s = s.replace("{" + pares[i] + "}", String.valueOf(pares[i + 1]));
        }
        return s;
    }

    /** Tipo de energía en castellano (las cartas mantienen su nombre, los tipos se traducen). */
    public static String tipoEnergia(String tipo) {
        if (tipo == null) return "";
        switch (tipo) {
            case "Grass": return "Planta";
            case "Fighting": return "Lucha";
            case "Darkness": return "Oscuridad";
            case "Psychic": return "Psíquico";
            case "Metal": return "Metal";
            case "Fire": return "Fuego";
            case "Water": return "Agua";
            case "Lightning": return "Rayo";
            default: return tipo;
        }
    }

    /** Estado especial en castellano, como participio: "envenenado", "quemado"... */
    public static String estado(String condicion) {
        if (condicion == null) return "afectado";
        switch (condicion) {
            case "Poisoned": return "envenenado";
            case "Burned": return "quemado";
            case "Asleep": return "dormido";
            case "Confused": return "confundido";
            case "Paralyzed": return "paralizado";
            default: return condicion;
        }
    }

    /** Estado especial como causa: "el veneno", "la quemadura"... */
    public static String causaEstado(String condicion) {
        if (condicion == null) return "el estado especial";
        switch (condicion) {
            case "Poisoned": return "el veneno";
            case "Burned": return "la quemadura";
            case "Asleep": return "el sueño";
            case "Confused": return "la confusión";
            case "Paralyzed": return "la parálisis";
            default: return "el estado " + condicion;
        }
    }
}
