/**
 * Tipos que maneja el análisis semántico de C-.
 * ERROR se usa para no repetir mensajes en cascada cuando una
 * subexpresión ya ha dado un error.
 */
public enum Tipo {
    INT("int"), CHAR("char"), BOOL("bool"), VOID("void"), ERROR("<error>");

    private final String nombre;

    Tipo(String nombre) { this.nombre = nombre; }

    @Override
    public String toString() { return nombre; }

    /** Tipo a partir del texto de un typeSpecifier. */
    public static Tipo de(String texto) {
        switch (texto) {
            case "int":  return INT;
            case "char": return CHAR;
            case "bool": return BOOL;
            default:     return VOID;
        }
    }
}
