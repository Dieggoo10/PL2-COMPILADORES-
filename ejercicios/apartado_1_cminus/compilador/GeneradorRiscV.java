import java.util.List;
import java.util.Set;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeProperty;

/**
 * Generación de código RISC-V (RV32IM, para Ripes) directamente desde el
 * árbol sintáctico, con un visitor. Sigue los mismos patrones que los
 * ejemplos 1 a 12 hechos a mano de la carpeta riscv/.
 *
 * Expresiones: cada visita deja el valor en el siguiente temporal libre
 * (t0, t1, ... t5) y devuelve su número. En un operador binario el
 * resultado queda en el temporal del operando izquierdo y se libera el
 * derecho. 'ocupados' es el número de temporales en uso. Una llamada a una
 * función void devuelve -1.
 *
 * t6 no se reparte: es el registro auxiliar (AUX) para direcciones que se
 * usan en el momento (la de una global, la base de un array) y para
 * recuperar un operando que se ha tenido que guardar en la pila.
 *
 * Sin límite de temporales: si al ir a evaluar el segundo operando de una
 * operación ya no queda ningún temporal libre, el primero se guarda en la
 * pila, el segundo se calcula en ese mismo temporal y el primero se
 * recupera en t6 justo antes de operar (apilarSiLleno / desapilar).
 * 'pilaExtra' cuenta lo apilado así, para que en cada call sp quede
 * alineado a 16 bytes (convenio de llamada de RISC-V).
 *
 * Optimizaciones (se desactivan con -O0):
 *  - plegado de constantes: una (sub)expresión cuyos operandos son todos
 *    constantes se calcula al compilar y se genera un solo li;
 *  - mirilla (clase Mirilla): elimina cargas y almacenamientos
 *    redundantes, mv inútiles y saltos a la instrucción siguiente.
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

    private static final int NUM_TEMPORALES = 6;   // t0..t5 para valores intermedios
    private static final String AUX = "t6";        // registro auxiliar (no se reparte)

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

    private final boolean optimizar;
    private int ocupados;           // temporales en uso
    private int pilaExtra;          // bytes apilados de 4 en 4 por encima del marco
    private int etiquetas;          // contador para etiquetas únicas
    private Simbolo funcionActual;
    private boolean usaArrays;      // hace falta la rutina error_indice
    private boolean usaInput;       // hace falta la rutina de input()

    public GeneradorRiscV(AnalizadorSemantico sem, CMinusParser.ProgramContext programa) {
        this(sem, programa, true);
    }

    public GeneradorRiscV(AnalizadorSemantico sem, CMinusParser.ProgramContext programa, boolean optimizar) {
        this.sem = sem;
        this.programa = programa;
        this.optimizar = optimizar;
    }

    // ------------------------------------------------------------------
    // Utilidades
    // ------------------------------------------------------------------

    private void ins(String op, String args) {
        out.append(String.format("        %-7s %s%n", op, args));
    }

    private void ins(String op) { out.append("        ").append(op).append('\n'); }

    private void etiqueta(String e) { out.append(e).append(":\n"); }

    private void comentario(String c) { out.append("        # ").append(equilibrado(c)).append('\n'); }

    /**
     * Ripes puede negarse a ensamblar una línea cuyo comentario deja un
     * paréntesis sin cerrar (pasa al recortar el fuente a 70 caracteres o con
     * el literal '('). Si no cuadran, se cambian por corchetes.
     */
    private static String equilibrado(String c) {
        long abre = c.chars().filter(ch -> ch == '(').count();
        long cierra = c.chars().filter(ch -> ch == ')').count();
        return abre == cierra ? c : c.replace('(', '[').replace(')', ']');
    }

    private String t(int k) { return "t" + k; }

    private int nuevo(ParserRuleContext ctx) {
        // No debería pasar nunca: toda evaluación empieza con al menos un
        // temporal libre gracias a apilarSiLleno. Se deja como comprobación.
        if (ocupados >= NUM_TEMPORALES) {
            throw new LimiteExcedido(ctx.getStart().getLine(),
                "error interno del generador: no quedan temporales libres");
        }
        return ocupados++;
    }

    private void liberar() { ocupados--; }

    /**
     * Se llama con el primer operando ya calculado en t(a), antes de evaluar
     * el segundo. Si no queda ningún temporal libre, guarda t(a) en la pila y
     * lo libera, de modo que el segundo operando se calcule en t(a).
     * Devuelve true si lo ha apilado (entonces hay que llamar a desapilar).
     */
    private boolean apilarSiLleno(int a) {
        if (ocupados < NUM_TEMPORALES) return false;
        comentario("no quedan temporales libres: " + t(a) + " se guarda en la pila");
        ins("addi", "sp, sp, -4");
        ins("sw", t(a) + ", 0(sp)");
        pilaExtra += 4;
        liberar();
        return true;
    }

    /** Recupera en AUX (t6) el operando guardado por apilarSiLleno. */
    private String desapilar() {
        ins("lw", AUX + ", 0(sp)");
        ins("addi", "sp, sp, 4");
        pilaExtra -= 4;
        return AUX;
    }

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
        boolean conInput = llamaAInput(ctx);
        if (!sem.globales.isEmpty() || conInput) {
            out.append("\n        .data\n");
            if (conInput) {
                // Buffer de la línea que lee input(). El '_' no puede aparecer en
                // un identificador de C-, así que no choca con ninguna global.
                out.append(String.format("%-15s .zero %d%s# línea leída por input()%n",
                    "_buffer_input:", TAM_BUFFER_INPUT + 4, "        "));
            }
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
        if (usaInput) rutinaInput();
        return null;
    }

    /** ¿Hay alguna llamada a input() en el subárbol? (input no se puede redeclarar) */
    private static boolean llamaAInput(ParseTree n) {
        if (n instanceof CMinusParser.CallContext c && c.ID().getText().equals("input")) return true;
        for (int i = 0; i < n.getChildCount(); i++) {
            if (llamaAInput(n.getChild(i))) return true;
        }
        return false;
    }

    private static final int TAM_BUFFER_INPUT = 16;

    /**
     * int input(void): lee una línea de la consola con la llamada 63 (read,
     * a0 = 0 entrada estándar, a1 = buffer, a2 = tamaño máximo; devuelve en
     * a0 los bytes leídos) y la convierte a entero: salta espacios, admite
     * un '-' y acumula dígitos hasta el primer carácter que no lo sea.
     * Es una función hoja: solo usa a0-a2, a7 y t0-t3, que conserva el
     * llamador (los temporales vivos ya se guardan en visitCall).
     */
    private void rutinaInput() {
        out.append("\n# ---------------------------------------------------------------\n");
        out.append("# int input(void): lee una línea (llamada 63) y la convierte a entero\n");
        out.append("# ---------------------------------------------------------------\n");
        etiqueta("input");
        ins("li", "a0, 0               # 0 = entrada estándar (consola)");
        ins("la", "a1, _buffer_input");
        ins("li", "a2, " + TAM_BUFFER_INPUT);
        ins("li", "a7, 63");
        ins("ecall");
        ins("bgez", "a0, _input_leido     # a0 = bytes leídos (negativo si error)");
        ins("li", "a0, 0");
        etiqueta("_input_leido");
        ins("add", "t0, a1, a0          # marcar el final de lo leído con un 0");
        ins("sb", "zero, 0(t0)");
        ins("mv", "t0, a1              # t0 recorre el buffer");
        ins("li", "a0, 0               # a0 = valor acumulado");
        ins("li", "t1, 0               # t1 = 1 si es negativo");
        etiqueta("_input_espacios");
        ins("lbu", "t2, 0(t0)");
        ins("li", "t3, 32              # ' '");
        ins("bne", "t2, t3, _input_signo");
        ins("addi", "t0, t0, 1");
        ins("j", "_input_espacios");
        etiqueta("_input_signo");
        ins("li", "t3, 45              # '-'");
        ins("bne", "t2, t3, _input_digito");
        ins("li", "t1, 1");
        ins("addi", "t0, t0, 1");
        etiqueta("_input_digito");
        ins("lbu", "t2, 0(t0)");
        ins("addi", "t2, t2, -48         # carácter -> dígito");
        ins("bltz", "t2, _input_fin       # menor que '0': se acaba el número");
        ins("li", "t3, 9");
        ins("bgt", "t2, t3, _input_fin    # mayor que '9': se acaba el número");
        ins("li", "t3, 10");
        ins("mul", "a0, a0, t3");
        ins("add", "a0, a0, t2");
        ins("addi", "t0, t0, 1");
        ins("j", "_input_digito");
        etiqueta("_input_fin");
        ins("beqz", "t1, _input_ret");
        ins("neg", "a0, a0");
        etiqueta("_input_ret");
        ins("ret");
    }

    @Override
    public Integer visitFunDeclaration(CMinusParser.FunDeclarationContext ctx) {
        Simbolo f = sem.simbolos.get(ctx);
        funcionActual = f;
        pilaExtra = 0;
        int marco = f.tamanoMarco;
        String et = nombre(f.nombre);

        out.append("\n# ---------------------------------------------------------------\n");
        out.append("# ").append(equilibrado(fuente(ctx.typeSpecifier()) + " " + f.nombre
           + "(" + fuente(ctx.params()) + ")")).append('\n');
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
            boolean apilado = apilarSiLleno(dir);
            int val = visit(ctx.expression());
            if (apilado) {                          // la dirección estaba en la pila
                ins("sw", t(val) + ", 0(" + desapilar() + ")");
                return val;                         // val == dir: mismo temporal
            }
            ins("sw", t(val) + ", 0(" + t(dir) + ")");
            ins("mv", t(dir) + ", " + t(val));      // el valor sigue disponible (a = v[i] = 3)
            liberar();
            return dir;
        }
        int val = visit(ctx.expression());
        if (s.global) {
            ins("la", AUX + ", " + nombre(s.nombre));
            ins("sw", t(val) + ", 0(" + AUX + ")");
        } else {
            ins("sw", t(val) + ", " + s.desplazamiento + "(s0)");
        }
        return val;     // el valor queda en tK: a = b = 7 sale solo
    }

    @Override
    public Integer visitLogicalOrExpression(CMinusParser.LogicalOrExpressionContext ctx) {
        List<CMinusParser.LogicalAndExpressionContext> ops = ctx.logicalAndExpression();
        if (ops.size() == 1) return visit(ops.get(0));
        Integer c = plegar(ctx);
        if (c != null) return cargarConstante(ctx, c);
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
        Integer c = plegar(ctx);
        if (c != null) return cargarConstante(ctx, c);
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
        if (ctx.relop() == null) return visit(ctx.additiveExpression(0));
        Integer c = plegar(ctx);
        if (c != null) return cargarConstante(ctx, c);
        int a = visit(ctx.additiveExpression(0));
        boolean apilado = apilarSiLleno(a);
        int b = visit(ctx.additiveExpression(1));
        // Si el izquierdo se apiló, se recupera en t6 y el resultado va a t(a) (== t(b)).
        String ta = t(a), tb = t(b), izq = apilado ? desapilar() : ta;
        switch (ctx.relop().getText()) {
            case "<":  ins("slt", ta + ", " + izq + ", " + tb); break;
            case ">":  ins("slt", ta + ", " + tb + ", " + izq); break;
            case "<=": ins("slt", ta + ", " + tb + ", " + izq); ins("xori", ta + ", " + ta + ", 1"); break;
            case ">=": ins("slt", ta + ", " + izq + ", " + tb); ins("xori", ta + ", " + ta + ", 1"); break;
            case "==": ins("sub", ta + ", " + izq + ", " + tb); ins("seqz", ta + ", " + ta); break;
            default:   ins("sub", ta + ", " + izq + ", " + tb); ins("snez", ta + ", " + ta); break;
        }
        if (!apilado) liberar();
        return a;
    }

    @Override
    public Integer visitAdditiveExpression(CMinusParser.AdditiveExpressionContext ctx) {
        if (ctx.term().size() == 1) return visit(ctx.term(0));
        Integer c = plegar(ctx);
        if (c != null) return cargarConstante(ctx, c);
        int a = visit(ctx.term(0));
        for (int i = 1; i < ctx.term().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            operar(op.equals("+") ? "add" : "sub", a, ctx.term(i));
        }
        return a;
    }

    @Override
    public Integer visitTerm(CMinusParser.TermContext ctx) {
        if (ctx.unaryExpression().size() == 1) return visit(ctx.unaryExpression(0));
        Integer c = plegar(ctx);
        if (c != null) return cargarConstante(ctx, c);
        int a = visit(ctx.unaryExpression(0));
        for (int i = 1; i < ctx.unaryExpression().size(); i++) {
            String op = ctx.getChild(2 * i - 1).getText();
            operar(op.equals("*") ? "mul" : op.equals("/") ? "div" : "rem", a, ctx.unaryExpression(i));
        }
        return a;
    }

    /**
     * t(a) = t(a) op derecho. Si al evaluar el derecho no quedaría ningún
     * temporal libre, el izquierdo pasa por la pila (ver apilarSiLleno).
     */
    private void operar(String instr, int a, ParserRuleContext derecho) {
        boolean apilado = apilarSiLleno(a);
        int b = visit(derecho);
        String izq = apilado ? desapilar() : t(a);
        ins(instr, t(a) + ", " + izq + ", " + t(b));
        if (!apilado) liberar();
    }

    @Override
    public Integer visitUnaryExpression(CMinusParser.UnaryExpressionContext ctx) {
        if (ctx.factor() != null) return visit(ctx.factor());
        Integer c = plegar(ctx);
        if (c != null) return cargarConstante(ctx, c);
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
            // Se escribe el valor en decimal, no el texto: "010" es 10 en C- pero
            // un ensamblador podría leerlo en octal. El semántico ya comprobó que cabe.
            ins("li", t(r) + ", " + Integer.parseInt(ctx.NUM().getText()));
        } else if (ctx.CHAR_LITERAL() != null) {
            String lit = ctx.CHAR_LITERAL().getText();
            out.append(String.format("        %-7s %-15s# %s%n", "li", t(r) + ", " + codigoCaracter(lit),
            lit.equals("'('") || lit.equals("')'") ? "carácter paréntesis" : lit));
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
        Integer indice = plegarExpresion(v.expression());
        if (indice != null && indice < 0) {
            // Índice constante negativo: se sabe al compilar que el programa acaba en error_indice
            ins("j", "error_indice");
        }
        int r = visit(v.expression());
        if (indice == null) ins("bltz", t(r) + ", error_indice");   // constante >= 0: no hace falta
        ins("slli", t(r) + ", " + t(r) + ", 2");
        direccionBase(sem.simbolos.get(v), AUX);
        ins("add", t(r) + ", " + AUX + ", " + t(r));
        return r;
    }

    /** Dirección del primer elemento de un array (global, local o parámetro) en el registro reg. */
    private void direccionBase(Simbolo s, String reg) {
        if (s.global) {
            ins("la", reg + ", " + nombre(s.nombre));
        } else if (s.categoria == Simbolo.Categoria.PARAMETRO) {
            ins("lw", reg + ", " + s.desplazamiento + "(s0)");   // guarda la dirección
        } else if (cabeEn12(s.desplazamiento)) {
            ins("addi", reg + ", s0, " + s.desplazamiento);
        } else {
            ins("li", reg + ", " + s.desplazamiento);
            ins("add", reg + ", s0, " + reg);
        }
    }

    // ------------------------------------------------------------------
    // Optimización: plegado de constantes
    // ------------------------------------------------------------------

    /** Carga en un temporal nuevo el valor ya calculado de una expresión constante. */
    private int cargarConstante(ParserRuleContext ctx, int valor) {
        int r = nuevo(ctx);
        out.append(String.format("        %-7s %-15s# plegado: %s%n", "li", t(r) + ", " + valor, equilibrado(fuente(ctx))));
        return r;
    }

    /** Valor de la expresión si se puede plegar (y las optimizaciones están activas); si no, null. */
    private Integer plegar(ParserRuleContext ctx) {
        return optimizar ? constante(ctx) : null;
    }

    private Integer plegarExpresion(CMinusParser.ExpressionContext e) {
        return optimizar ? constante(e) : null;
    }

    /**
     * Calcula al compilar el valor de una expresión formada solo por
     * constantes (números, caracteres, true/false) y operadores. Devuelve
     * null si depende de alguna variable o llamada, o si al calcularla
     * habría una división entre cero (ese error se deja para la ejecución).
     * La aritmética de int en Java es la misma que la de RV32IM (32 bits en
     * complemento a 2, división truncada hacia cero), así que el resultado
     * coincide con el que daría el programa.
     * También la usa el análisis semántico (¿una función termina siempre con
     * return?), así que no supone que las constantes caben en 32 bits.
     */
    static Integer constante(ParserRuleContext ctx) {
        if (ctx instanceof CMinusParser.ExpressionContext e) {
            return e.var() != null ? null : constante(e.logicalOrExpression());
        }
        if (ctx instanceof CMinusParser.LogicalOrExpressionContext o) {
            boolean cierto = false;
            for (var op : o.logicalAndExpression()) {
                Integer v = constante(op);
                if (v == null) return null;
                cierto |= v != 0;
            }
            return o.logicalAndExpression().size() == 1 ? constante(o.logicalAndExpression(0)) : (cierto ? 1 : 0);
        }
        if (ctx instanceof CMinusParser.LogicalAndExpressionContext y) {
            boolean cierto = true;
            for (var op : y.simpleExpression()) {
                Integer v = constante(op);
                if (v == null) return null;
                cierto &= v != 0;
            }
            return y.simpleExpression().size() == 1 ? constante(y.simpleExpression(0)) : (cierto ? 1 : 0);
        }
        if (ctx instanceof CMinusParser.SimpleExpressionContext s) {
            Integer a = constante(s.additiveExpression(0));
            if (a == null || s.relop() == null) return a;
            Integer b = constante(s.additiveExpression(1));
            if (b == null) return null;
            boolean r = switch (s.relop().getText()) {
                case "<" -> a < b;
                case ">" -> a > b;
                case "<=" -> a <= b;
                case ">=" -> a >= b;
                case "==" -> a.intValue() == b.intValue();
                default -> a.intValue() != b.intValue();
            };
            return r ? 1 : 0;
        }
        if (ctx instanceof CMinusParser.AdditiveExpressionContext ad) {
            Integer acc = constante(ad.term(0));
            for (int i = 1; acc != null && i < ad.term().size(); i++) {
                Integer b = constante(ad.term(i));
                if (b == null) return null;
                acc = ad.getChild(2 * i - 1).getText().equals("+") ? acc + b : acc - b;
            }
            return acc;
        }
        if (ctx instanceof CMinusParser.TermContext te) {
            Integer acc = constante(te.unaryExpression(0));
            for (int i = 1; acc != null && i < te.unaryExpression().size(); i++) {
                Integer b = constante(te.unaryExpression(i));
                if (b == null) return null;
                String op = te.getChild(2 * i - 1).getText();
                if (op.equals("*")) { acc = acc * b; continue; }
                if (b == 0) return null;                     // división entre cero: no se pliega
                acc = op.equals("/") ? acc / b : acc % b;
            }
            return acc;
        }
        if (ctx instanceof CMinusParser.UnaryExpressionContext u) {
            if (u.factor() != null) return constante(u.factor());
            Integer v = constante(u.unaryExpression());
            if (v == null) return null;
            return u.op.getText().equals("-") ? -v : (v == 0 ? 1 : 0);
        }
        if (ctx instanceof CMinusParser.FactorContext f) {
            if (f.expression() != null) return constante(f.expression());
            if (f.NUM() != null) {
                try {
                    return Integer.parseInt(f.NUM().getText());
                } catch (NumberFormatException e) {
                    return null;                             // no cabe: ya es un error semántico
                }
            }
            if (f.CHAR_LITERAL() != null) return codigoCaracter(f.CHAR_LITERAL().getText());
            if (f.TRUE() != null) return 1;
            if (f.FALSE() != null) return 0;
            return null;                                     // variable o llamada
        }
        return null;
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
        // input() es una llamada normal (sin argumentos) a la rutina 'input'
        // que se añade al final del programa (ver rutinaInput).
        if (f.predefinida) usaInput = true;

        int vivos = ocupados;       // temporales que hay que conservar durante la llamada
        int n = args.size();
        // 1. Argumentos de izquierda a derecha, en temporales. Si no caben
        //    todos en t0..t5 junto a los vivos, cada argumento se apila en
        //    cuanto se calcula y luego se cargan en a0..a7 desde la pila.
        boolean enPila = vivos + n > NUM_TEMPORALES;
        if (enPila) comentario("argumentos de " + f.nombre + " en la pila (no caben en temporales)");
        for (int i = 0; i < n; i++) {
            int r;
            if (f.parametros.get(i).esArray) {
                CMinusParser.VarContext v = AnalizadorSemantico.varDesnuda(args.get(i));
                r = nuevo(ctx);
                direccionBase(sem.simbolos.get(v), t(r));
            } else {
                r = visit(args.get(i));
            }
            if (enPila) {
                ins("addi", "sp, sp, -4");
                ins("sw", t(r) + ", 0(sp)");
                pilaExtra += 4;
                liberar();
            }
        }
        if (enPila) {
            for (int i = 0; i < n; i++) ins("lw", "a" + i + ", " + 4 * (n - 1 - i) + "(sp)");
            ins("addi", "sp, sp, " + 4 * n);
            pilaExtra -= 4 * n;
        } else {
            for (int i = 0; i < n; i++) ins("mv", "a" + i + ", " + t(vivos + i));
        }
        ocupados = vivos;
        // 2. Guardar los temporales en uso. Se reserva un bloque que, junto a
        //    lo que ya haya apilado (pilaExtra), deje sp alineado a 16 bytes
        //    en el call, como exige el convenio de llamada de RISC-V.
        int reserva = 4 * vivos;
        reserva += (16 - (pilaExtra + reserva) % 16) % 16;
        if (reserva > 0) {
            out.append(String.format("        %-7s %-15s# %s%n", "addi", "sp, sp, -" + reserva,
                vivos > 0 ? "guardar temporales vivos (sp alineado a 16)" : "alinear sp a 16 bytes"));
        }
        for (int i = 0; i < vivos; i++) {
            out.append(String.format("        %-7s %-15s# guardar temporal vivo%n", "sw",
                t(i) + ", " + 4 * i + "(sp)"));
        }
        // 3. Llamar y recoger el resultado
        ins("call", nombre(f.nombre));
        int res = -1;
        if (f.tipo != Tipo.VOID) {
            res = nuevo(ctx);
            ins("mv", t(res) + ", a0");
        }
        // 4. Recuperar los temporales en orden inverso
        for (int i = 0; i < vivos; i++) {
            out.append(String.format("        %-7s %-15s# recuperar temporal%n", "lw",
                t(i) + ", " + 4 * i + "(sp)"));
        }
        if (reserva > 0) ins("addi", "sp, sp, " + reserva);
        return res;
    }
}
