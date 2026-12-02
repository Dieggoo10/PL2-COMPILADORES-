import java.util.List;
import java.util.Set;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ParseTreeProperty;

/**
 * Generación de código RISC-V (RV32IM, para Ripes) directamente desde el
 * árbol sintáctico, con un visitor. Sigue los patrones de riscv/PATRONES.md
 * (los mismos que los ejemplos 1 a 12 hechos a mano).
 *
 * Expresiones: cada visita deja el valor en el siguiente temporal libre
 * (t0, t1, ... t6) y devuelve su número. En un operador binario el
 * resultado queda en el temporal del operando izquierdo y se libera el
 * derecho. 'ocupados' es el número de temporales en uso. Una llamada a una
 * función void devuelve -1.
 *
 * Registro de activación (s0 = sp al entrar en la función):
 *     s0-4  ra
 *     s0-8  s0 del llamador
 *     s0-12 parámetro 1, s0-16 parámetro 2, ...
 *     variables locales escalares (también las de bloques anidados)
 *     arrays locales
 *     relleno hasta múltiplo de 16                 <- sp
 *     (temporales guardados durante una llamada)
 */
public class GeneradorRiscV extends CMinusBaseVisitor<Integer> {

    /** Error de un límite del generador (p. ej. demasiados temporales). */
    public static class LimiteExcedido extends RuntimeException {
        public final int linea;
        public LimiteExcedido(int linea, String msg) { super(msg); this.linea = linea; }
    }

    private static final int NUM_TEMPORALES = 7;   // t0..t6

    /** Nombres que no se pueden usar como etiqueta tal cual (registros e instrucciones). */
    private static final Set<String> RESERVADOS = Set.of(
        "zero", "ra", "sp", "gp", "tp", "fp", "pc",
        "add", "addi", "sub", "mul", "mulh", "mulhu", "mulhsu", "div", "divu", "rem", "remu",
        "and", "andi", "or", "ori", "xor", "xori", "sll", "slli", "srl", "srli", "sra", "srai",
        "slt", "slti", "sltu", "sltiu", "lui", "auipc", "lb", "lh", "lw", "lbu", "lhu",
        "sb", "sh", "sw", "beq", "bne", "blt", "bge", "bltu", "bgeu", "bgt", "ble", "bgtu", "bleu",
        "beqz", "bnez", "blez", "bgez", "bltz", "bgtz", "jal", "jalr", "j", "jr", "ret", "call",
        "tail", "nop", "li", "la", "mv", "not", "neg", "seqz", "snez", "sltz", "sgtz",
        "ecall", "ebreak", "fence", "csrr", "csrw", "csrrw", "csrrs", "csrrc");

    private final AnalizadorSemantico sem;
    private final CMinusParser.ProgramContext programa;
    private final StringBuilder out = new StringBuilder();

    private int ocupados;           // temporales en uso
    private int etiquetas;          // contador para etiquetas únicas
    private Simbolo funcionActual;
    private boolean usaArrays;      // hace falta la rutina error_indice

    public GeneradorRiscV(AnalizadorSemantico sem, CMinusParser.ProgramContext programa) {
        this.sem = sem;
        this.programa = programa;
    }

    // ------------------------------------------------------------------
    // Utilidades
    // ------------------------------------------------------------------

    private void ins(String op, String args) {
        out.append(String.format("        %-7s %s%n", op, args));
    }

    private void ins(String op) { out.append("        ").append(op).append('\n'); }

    private void etiqueta(String e) { out.append(e).append(":\n"); }

    private void comentario(String c) { out.append("        # ").append(c).append('\n'); }

    private String t(int k) { return "t" + k; }

    private int nuevo(ParserRuleContext ctx) {
        if (ocupados >= NUM_TEMPORALES) {
            throw new LimiteExcedido(ctx.getStart().getLine(),
                "expresión demasiado compleja: necesita más de " + NUM_TEMPORALES + " temporales");
        }
        return ocupados++;
    }

    private void liberar() { ocupados--; }

    /** Etiqueta en ensamblador de una variable global o función. */
    public static String nombre(String id) {
        return RESERVADOS.contains(id) ? id + "_" : id;
    }

    /** Texto fuente de un nodo, en una sola línea (para los comentarios). */
    private static String fuente(ParserRuleContext ctx) {
        String s = ctx.getStart().getInputStream()
            .getText(Interval.of(ctx.getStart().getStartIndex(), ctx.getStop().getStopIndex()));
        s = s.replaceAll("\\s+", " ").trim();
        return s.length() > 70 ? s.substring(0, 67) + "..." : s;
    }

    private static boolean cabeEn12(int n) { return n >= -2048 && n <= 2047; }

    // ------------------------------------------------------------------
    // Programa
    // ------------------------------------------------------------------

    public String generar() {
        visit(programa);
        return out.toString();
    }

    @Override
    public Integer visitProgram(CMinusParser.ProgramContext ctx) {
        out.append("# Código generado por el compilador de C- (PL2)\n");
        if (!sem.globales.isEmpty()) {
            out.append("\n        .data\n");
            for (Simbolo g : sem.globales) {
                String et = nombre(g.nombre) + ":";
                if (g.esArray) {
                    out.append(String.format("%-15s .zero %d%s# %s %s[%d];%n", et, 4 * g.tamano,
                        " ".repeat(Math.max(1, 9 - String.valueOf(4 * g.tamano).length())),
                        g.tipo, g.nombre, g.tamano));
                } else {
                    out.append(String.format("%-15s .word 0        # %s %s;%n", et, g.tipo, g.nombre));
                }
            }
        }
        out.append("\n        .text\n");
        out.append(String.format("        %-7s %-15s# arranque: llamar a main...%n", "call", "main"));
        out.append(String.format("        %-7s %-15s# ...y terminar cuando vuelva%n", "li", "a7, 10"));
        ins("ecall");

        for (CMinusParser.DeclarationContext d : ctx.declaration()) {
            if (d.funDeclaration() != null) visit(d.funDeclaration());
        }

        if (usaArrays) {
            out.append("\n# Índice negativo: terminar con la llamada 93 y código de salida 1.\n");
            etiqueta("error_indice");
            ins("li", "a0, 1");
            ins("li", "a7, 93");
            ins("ecall");
        }
        return null;
    }

    @Override
    public Integer visitFunDeclaration(CMinusParser.FunDeclarationContext ctx) {
        Simbolo f = sem.simbolos.get(ctx);
        funcionActual = f;
        int marco = f.tamanoMarco;
        String et = nombre(f.nombre);

        out.append("\n# ---------------------------------------------------------------\n");
        out.append("# ").append(fuente(ctx.typeSpecifier())).append(' ').append(f.nombre)
           .append('(').append(fuente(ctx.params())).append(")\n");
        out.append("# Marco de ").append(marco).append(" bytes");
        if (!f.parametros.isEmpty()) out.append("; parámetros:");
        for (Simbolo p : f.parametros) out.append(' ').append(p.nombre).append('=').append(p.desplazamiento).append("(s0)");
        if (!f.locales.isEmpty()) {
            out.append("\n# Locales:");
            for (Simbolo l : f.locales) {
                out.append(' ').append(l.nombre).append(l.esArray ? "[" + l.tamano + "]" : "")
                   .append('=').append(l.desplazamiento).append("(s0)");
            }
        }
        out.append("\n# ---------------------------------------------------------------\n");
        etiqueta(et);
        comentario("--- prólogo ---");
        if (cabeEn12(marco)) {
            ins("addi", "sp, sp, -" + marco);
            ins("sw", "ra, " + (marco - 4) + "(sp)");
            ins("sw", "s0, " + (marco - 8) + "(sp)");
            ins("addi", "s0, sp, " + marco);
        } else {                          // marco grande (arrays locales grandes)
            ins("li", "t0, " + marco);
            ins("sub", "sp, sp, t0");
            ins("add", "t0, sp, t0");
            ins("sw", "ra, -4(t0)");
            ins("sw", "s0, -8(t0)");
            ins("mv", "s0, t0");
        }
        for (int i = 0; i < f.parametros.size(); i++) {
            Simbolo p = f.parametros.get(i);
            out.append(String.format("        %-7s %-15s# %s%n", "sw",
                "a" + i + ", " + p.desplazamiento + "(s0)", p.nombre));
        }

        CMinusParser.CompoundStmtContext cuerpo = ctx.compoundStmt();
        for (CMinusParser.StatementContext s : cuerpo.statement()) visit(s);

        out.append('\n');
        etiqueta(et + "_fin");
        comentario("--- epílogo ---");
        if (cabeEn12(marco)) {
            ins("lw", "ra, " + (marco - 4) + "(sp)");
            ins("lw", "s0, " + (marco - 8) + "(sp)");
            ins("addi", "sp, sp, " + marco);
        } else {
            ins("mv", "t0, s0");
            ins("lw", "ra, -4(t0)");
            ins("lw", "s0, -8(t0)");
            ins("mv", "sp, t0");
        }
        ins("ret");
        funcionActual = null;
        return null;
    }

    // ------------------------------------------------------------------
    // Sentencias
    // ------------------------------------------------------------------

    @Override
    public Integer visitCompoundStmt(CMinusParser.CompoundStmtContext ctx) {
        for (CMinusParser.StatementContext s : ctx.statement()) visit(s);
        return null;
    }

    @Override
    public Integer visitExpressionStmt(CMinusParser.ExpressionStmtContext ctx) {
        if (ctx.expression() == null) return null;      // sentencia vacía ';'
        out.append('\n');
        comentario(fuente(ctx));
        visit(ctx.expression());
        ocupados = 0;
        return null;
    }

    /** Evalúa una condición en t0 y salta a 'falso' si vale 0. */
    private void condicion(CMinusParser.ExpressionContext e, String falso) {
        int r = visit(e);
        ins("beqz", t(r) + ", " + falso);
        ocupados = 0;
    }

    @Override
    public Integer visitSelectionStmt(CMinusParser.SelectionStmtContext ctx) {
        int k = ++etiquetas;
        boolean conElse = ctx.ELSE() != null;
        out.append('\n');
        comentario("if (" + fuente(ctx.expression()) + ")");
        condicion(ctx.expression(), conElse ? "si_else" + k : "si_fin" + k);
        visit(ctx.statement(0));
        if (conElse) {
            ins("j", "si_fin" + k);
            etiqueta("si_else" + k);
            visit(ctx.statement(1));
        }
        etiqueta("si_fin" + k);
        return null;
    }

    @Override
    public Integer visitIterationStmt(CMinusParser.IterationStmtContext ctx) {
        int k = ++etiquetas;
        out.append('\n');
        comentario("while (" + fuente(ctx.expression()) + ")");
        etiqueta("mientras_ini" + k);
        condicion(ctx.expression(), "mientras_fin" + k);
        visit(ctx.statement());
        ins("j", "mientras_ini" + k);
        etiqueta("mientras_fin" + k);
        return null;
    }

    @Override
    public Integer visitForStmt(CMinusParser.ForStmtContext ctx) {
        int k = ++etiquetas;
        out.append('\n');
        comentario("for (" + (ctx.inicializacion != null ? fuente(ctx.inicializacion) : "") + "; "
            + (ctx.condicion != null ? fuente(ctx.condicion) : "") + "; "
            + (ctx.actualizacion != null ? fuente(ctx.actualizacion) : "") + ")");
        if (ctx.inicializacion != null) {
            visit(ctx.inicializacion);
            ocupados = 0;
        }
        etiqueta("para_ini" + k);
        if (ctx.condicion != null) condicion(ctx.condicion, "para_fin" + k);
        visit(ctx.statement());
        if (ctx.actualizacion != null) {
            comentario(fuente(ctx.actualizacion));
            visit(ctx.actualizacion);
            ocupados = 0;
        }
        ins("j", "para_ini" + k);
        etiqueta("para_fin" + k);
        return null;
    }

    @Override
    public Integer visitReturnStmt(CMinusParser.ReturnStmtContext ctx) {
        out.append('\n');
        comentario(fuente(ctx));
        if (ctx.expression() != null) {
            int r = visit(ctx.expression());
            ins("mv", "a0, " + t(r));
            ocupados = 0;
        }
        ins("j", nombre(funcionActual.nombre) + "_fin");
        return null;
    }

    // ------------------------------------------------------------------
    // Expresiones
    // ------------------------------------------------------------------

    @Override
    public Integer visitExpression(CMinusParser.ExpressionContext ctx) {
        if (ctx.var() == null) return visit(ctx.logicalOrExpression());

        CMinusParser.VarContext v = ctx.var();
        Simbolo s = sem.simbolos.get(v);
        if (v.expression() != null) {
            // v[E1] = E2: dirección en tK, valor en tK+1
            int dir = direccionElemento(v);
            int val = visit(ctx.expression());
            ins("sw", t(val) + ", 0(" + t(dir) + ")");
            ins("mv", t(dir) + ", " + t(val));      // el valor sigue disponible (a = v[i] = 3)
            liberar();
            return dir;
        }
        int val = visit(ctx.expression());
        if (s.global) {
            int aux = nuevo(ctx);
            ins("la", t(aux) + ", " + nombre(s.nombre));
            ins("sw", t(val) + ", 0(" + t(aux) + ")");
            liberar();
        } else {
            ins("sw", t(val) + ", " + s.desplazamiento + "(s0)");
        }
        return val;     // el valor queda en tK: a = b = 7 sale solo
    }

    @Override
    public Integer visitLogicalOrExpression(CMinusParser.LogicalOrExpressionContext ctx) {
        List<CMinusParser.LogicalAndExpressionContext> ops = ctx.logicalAndExpression();
        if (ops.size() == 1) return visit(ops.get(0));
        // Cortocircuito: en cuanto un operando es cierto, el resultado es 1.
        String fin = "o_fin" + (++etiquetas);
        int r = visit(ops.get(0));
        for (int i = 1; i < ops.size(); i++) {
            ins("snez", t(r) + ", " + t(r));
            ins("bnez", t(r) + ", " + fin);
            liberar();
            visit(ops.get(i));          // vuelve a quedar en t(r)
        }
        ins("snez", t(r) + ", " + t(r));
        etiqueta(fin);
        return r;
    }

    @Override
    public Integer visitLogicalAndExpression(CMinusParser.LogicalAndExpressionContext ctx) {
        List<CMinusParser.SimpleExpressionContext> ops = ctx.simpleExpression();
        if (ops.size() == 1) return visit(ops.get(0));
        // Cortocircuito: en cuanto un operando es falso (0), el resultado es 0.
        String fin = "y_fin" + (++etiquetas);
        int r = visit(ops.get(0));
        for (int i = 1; i < ops.size(); i++) {
            ins("beqz", t(r) + ", " + fin);
            liberar();
            visit(ops.get(i));
        }
        ins("snez", t(r) + ", " + t(r));
        etiqueta(fin);
        return r;
    }

    @Override
    public Integer visitSimpleExpression(CMinusParser.SimpleExpressionContext ctx) {
        int a = visit(ctx.additiveExpression(0));
        if (ctx.relop() == null) return a;
        int b = visit(ctx.additiveExpression(1));
        String ta = t(a), tb = t(b);
        switch (ctx.relop().getText()) {
            case "<":  ins("slt", ta + ", " + ta + ", " + tb); break;
            case ">":  ins("slt", ta + ", " + tb + ", " + ta); break;
            case "<=": ins("slt", ta + ", " + tb + ", " + ta); ins("xori", ta + ", " + ta + ", 1"); break;
            case ">=": ins("slt", ta + ", " + ta + ", " + tb); ins("xori", ta + ", " + ta + ", 1"); break;
            case "==": ins("sub", ta + ", " + ta + ", " + tb); ins("seqz", ta + ", " + ta); break;
            default:   ins("sub", ta + ", " + ta + ", " + tb); ins("snez", ta + ", " + ta); break;
        }
        liberar();
        return a;
    }

    @Override
    public Integer visitAdditiveExpression(CMinusParser.AdditiveExpressionContext ctx) {
        int a = visit(ctx.term(0));
        for (int i = 1; i < ctx.term().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            int b = visit(ctx.term(i));
            ins(op.equals("+") ? "add" : "sub", t(a) + ", " + t(a) + ", " + t(b));
            liberar();
        }
        return a;
    }

    @Override
    public Integer visitTerm(CMinusParser.TermContext ctx) {
        int a = visit(ctx.unaryExpression(0));
        for (int i = 1; i < ctx.unaryExpression().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            int b = visit(ctx.unaryExpression(i));
            String ins = op.equals("*") ? "mul" : op.equals("/") ? "div" : "rem";
            ins(ins, t(a) + ", " + t(a) + ", " + t(b));
            liberar();
        }
        return a;
    }

    @Override
    public Integer visitUnaryExpression(CMinusParser.UnaryExpressionContext ctx) {
        if (ctx.factor() != null) return visit(ctx.factor());
        int r = visit(ctx.unaryExpression());
        if (ctx.op.getText().equals("-")) ins("neg", t(r) + ", " + t(r));
        else ins("seqz", t(r) + ", " + t(r));      // !x  es 1 si x == 0
        return r;
    }

    @Override
    public Integer visitFactor(CMinusParser.FactorContext ctx) {
        if (ctx.expression() != null) return visit(ctx.expression());
        if (ctx.var() != null) return visit(ctx.var());
        if (ctx.call() != null) return visit(ctx.call());
        int r = nuevo(ctx);
        if (ctx.NUM() != null) {
            ins("li", t(r) + ", " + ctx.NUM().getText());
        } else if (ctx.CHAR_LITERAL() != null) {
            String lit = ctx.CHAR_LITERAL().getText();
            out.append(String.format("        %-7s %-15s# %s%n", "li", t(r) + ", " + codigoCaracter(lit), lit));
        } else {
            ins("li", t(r) + ", " + (ctx.TRUE() != null ? 1 : 0));
        }
        return r;
    }

    /** Código ASCII de un literal de carácter ('a', '\n', ...). */
    static int codigoCaracter(String lit) {
        String c = lit.substring(1, lit.length() - 1);
        if (c.charAt(0) != '\\') return c.charAt(0);
        switch (c.charAt(1)) {
            case 'n': return 10;
            case 'r': return 13;
            case 't': return 9;
            case '0': return 0;
            default:  return c.charAt(1);      // \' y \\
        }
    }

    /** Valor de una variable (simple o indexada). */
    @Override
    public Integer visitVar(CMinusParser.VarContext ctx) {
        Simbolo s = sem.simbolos.get(ctx);
        if (ctx.expression() != null) {
            int r = direccionElemento(ctx);
            ins("lw", t(r) + ", 0(" + t(r) + ")");
            return r;
        }
        int r = nuevo(ctx);
        if (s.global) {
            ins("la", t(r) + ", " + nombre(s.nombre));
            ins("lw", t(r) + ", 0(" + t(r) + ")");
        } else {
            ins("lw", t(r) + ", " + s.desplazamiento + "(s0)");
        }
        return r;
    }

    /** Deja en un temporal la dirección de v[E], comprobando que E no es negativo. */
    private int direccionElemento(CMinusParser.VarContext v) {
        usaArrays = true;
        int r = visit(v.expression());
        ins("bltz", t(r) + ", error_indice");
        ins("slli", t(r) + ", " + t(r) + ", 2");
        int b = nuevo(v);
        direccionBase(sem.simbolos.get(v), b);
        ins("add", t(r) + ", " + t(b) + ", " + t(r));
        liberar();
        return r;
    }

    /** Dirección del primer elemento de un array (global, local o parámetro). */
    private void direccionBase(Simbolo s, int r) {
        if (s.global) {
            ins("la", t(r) + ", " + nombre(s.nombre));
        } else if (s.categoria == Simbolo.Categoria.PARAMETRO) {
            ins("lw", t(r) + ", " + s.desplazamiento + "(s0)");   // guarda la dirección
        } else if (cabeEn12(s.desplazamiento)) {
            ins("addi", t(r) + ", s0, " + s.desplazamiento);
        } else {
            ins("li", t(r) + ", " + s.desplazamiento);
            ins("add", t(r) + ", s0, " + t(r));
        }
    }

    @Override
    public Integer visitCall(CMinusParser.CallContext ctx) {
        Simbolo f = sem.simbolos.get(ctx);
        List<CMinusParser.ExpressionContext> args = ctx.args().argList() == null
            ? List.of() : ctx.args().argList().expression();

        if (f.predefinida && f.nombre.equals("output")) {
            int r = visit(args.get(0));
            ins("mv", "a0, " + t(r));
            ins("li", "a7, 1");
            ins("ecall");
            ins("li", "a0, 10");
            ins("li", "a7, 11");
            ins("ecall");
            liberar();
            return -1;
        }
        if (f.predefinida) {
            throw new LimiteExcedido(ctx.getStart().getLine(),
                "input() no está implementada en la generación de código (Ripes no tiene lectura de enteros)");
        }

        int vivos = ocupados;       // temporales que hay que conservar durante la llamada
        int n = args.size();
        // 1. Argumentos de izquierda a derecha, en temporales. Si no caben
        //    todos en t0..t6 junto a los vivos, cada argumento se apila en
        //    cuanto se calcula y luego se cargan en a0..a7 desde la pila.
        boolean enPila = vivos + n > NUM_TEMPORALES;
        if (enPila) comentario("argumentos de " + f.nombre + " en la pila (no caben en temporales)");
        for (int i = 0; i < n; i++) {
            int r;
            if (f.parametros.get(i).esArray) {
                CMinusParser.VarContext v = AnalizadorSemantico.varDesnuda(args.get(i));
                r = nuevo(ctx);
                direccionBase(sem.simbolos.get(v), r);
            } else {
                r = visit(args.get(i));
            }
            if (enPila) {
                ins("addi", "sp, sp, -4");
                ins("sw", t(r) + ", 0(sp)");
                liberar();
            }
        }
        if (enPila) {
            for (int i = 0; i < n; i++) ins("lw", "a" + i + ", " + 4 * (n - 1 - i) + "(sp)");
            ins("addi", "sp, sp, " + 4 * n);
        } else {
            for (int i = 0; i < n; i++) ins("mv", "a" + i + ", " + t(vivos + i));
        }
        ocupados = vivos;
        // 2. Guardar los temporales en uso
        for (int i = 0; i < vivos; i++) {
            ins("addi", "sp, sp, -4");
            out.append(String.format("        %-7s %-15s# guardar temporal vivo%n", "sw", t(i) + ", 0(sp)"));
        }
        // 3. Llamar y recoger el resultado
        ins("call", nombre(f.nombre));
        int res = -1;
        if (f.tipo != Tipo.VOID) {
            res = nuevo(ctx);
            ins("mv", t(res) + ", a0");
        }
        // 4. Recuperar los temporales en orden inverso
        for (int i = vivos - 1; i >= 0; i--) {
            out.append(String.format("        %-7s %-15s# recuperar temporal%n", "lw", t(i) + ", 0(sp)"));
            ins("addi", "sp, sp, 4");
        }
        return res;
    }
}
