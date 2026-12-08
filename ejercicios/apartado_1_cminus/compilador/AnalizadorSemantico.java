import java.util.ArrayList;
import java.util.List;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.ParseTreeProperty;

/**
 * Análisis semántico de C-: recorre el árbol sintáctico con un visitor,
 * construye la tabla de símbolos y hace las comprobaciones del enunciado.
 *
 * Cada visita de una expresión devuelve su Tipo. VOID solo lo devuelve la
 * llamada a una función void; en cualquier sitio donde se necesita un
 * valor se comprueba con valor(). ERROR evita mensajes en cascada.
 *
 * Además deja anotado en el árbol (ParseTreeProperty) el símbolo al que se
 * refiere cada variable, cada llamada y cada función, y calcula los
 * desplazamientos de parámetros y locales en el registro de activación,
 * para que el generador de código no tenga que volver a buscar nada.
 */
public class AnalizadorSemantico extends CMinusBaseVisitor<Tipo> {

    private final Errores errores;
    private final TablaSimbolos tabla;

    /** Símbolo de cada VarContext, CallContext y FunDeclarationContext. */
    public final ParseTreeProperty<Simbolo> simbolos = new ParseTreeProperty<>();
    /** Variables globales en orden de declaración (para la sección .data). */
    public final List<Simbolo> globales = new ArrayList<>();

    private Simbolo funcionActual;
    private int desplazamiento;                 // último desplazamiento asignado (negativo)
    private List<Simbolo> arraysLocales;        // se colocan al final del marco
    private int bloques;                        // para nombrar los ámbitos de bloque

    public AnalizadorSemantico(Errores errores, boolean volcarTabla) {
        this.errores = errores;
        this.tabla = new TablaSimbolos(volcarTabla);
    }

    /** Tamaño máximo de un array (4 MiB): así 4 * tamaño nunca desborda un int. */
    static final int MAX_ELEMENTOS = 1 << 20;

    private void error(int linea, String msg) { errores.semantico(linea, msg); }

    // ------------------------------------------------------------------
    // Reglas de mezcla de tipos (tabla del README)
    // int y char son numéricos y se mezclan libremente; bool es aparte.
    // ERROR y VOID no se comprueban (ya han dado su propio error).
    // ------------------------------------------------------------------

    private static boolean comprobable(Tipo t) { return t != Tipo.ERROR && t != Tipo.VOID; }

    /** Operando de + - * / % - < <= > >= o índice: no puede ser bool. */
    private void numerico(Tipo t, ParserRuleContext e, String donde) {
        if (t == Tipo.BOOL) {
            error(linea(e), donde + " no admite valores bool (" + e.getText() + ")");
        }
    }

    /** Asignación, argumento o return: un bool solo con otro bool. */
    private void asignable(Tipo destino, Tipo origen, ParserRuleContext e, String donde) {
        if (!comprobable(destino) || !comprobable(origen)) return;
        if ((destino == Tipo.BOOL) != (origen == Tipo.BOOL)) {
            error(linea(e), donde + ": no se puede usar un valor " + origen
                + " donde se espera " + destino + " (" + e.getText() + ")");
        }
    }

    private static int linea(ParserRuleContext ctx) { return ctx.getStart().getLine(); }

    /** Comprueba que una expresión da un valor (no es la llamada a una función void). */
    private Tipo valor(Tipo t, ParserRuleContext ctx) {
        if (t == Tipo.VOID) {
            error(linea(ctx), "la llamada " + ctx.getText()
                + " es a una función void y no puede usarse como valor en una expresión");
            return Tipo.ERROR;
        }
        return t;
    }

    /** Inserta un símbolo si no hay otro igual en el ámbito actual. */
    private boolean declarar(Simbolo s) {
        Simbolo previo = tabla.buscarEnActual(s.nombre);
        if (previo != null) {
            if (previo.predefinida) {
                error(s.linea, s.nombre + " es una función predefinida y no puede volver a declararse");
            } else {
                error(s.linea, s.nombre + " ya está declarado en este ámbito (línea " + previo.linea + ")");
            }
            return false;
        }
        tabla.insertar(s);
        return true;
    }

    // ------------------------------------------------------------------
    // Programa y declaraciones
    // ------------------------------------------------------------------

    @Override
    public Tipo visitProgram(CMinusParser.ProgramContext ctx) {
        tabla.abrir("global");

        // int input(void) y void output(int x), predefinidas
        Simbolo input = new Simbolo("input", Simbolo.Categoria.FUNCION, Tipo.INT, false, 0);
        input.predefinida = true;
        tabla.insertar(input);
        Simbolo output = new Simbolo("output", Simbolo.Categoria.FUNCION, Tipo.VOID, false, 0);
        output.predefinida = true;
        output.parametros.add(new Simbolo("x", Simbolo.Categoria.PARAMETRO, Tipo.INT, false, 0));
        tabla.insertar(output);

        for (CMinusParser.DeclarationContext d : ctx.declaration()) visit(d);

        // La última declaración tiene que ser void main(void)
        List<CMinusParser.DeclarationContext> decls = ctx.declaration();
        CMinusParser.DeclarationContext ultima = decls.get(decls.size() - 1);
        CMinusParser.FunDeclarationContext f = ultima.funDeclaration();
        boolean esMain = f != null
            && f.ID().getText().equals("main")
            && f.typeSpecifier().getText().equals("void")
            && f.params().VOID() != null;
        if (!esMain) {
            error(linea(ultima), "la última declaración del programa debe ser void main(void)");
        }

        tabla.cerrar();
        return null;
    }

    @Override
    public Tipo visitVarDeclaration(CMinusParser.VarDeclarationContext ctx) {
        Tipo tipo = Tipo.de(ctx.typeSpecifier().getText());
        Token id = ctx.ID().getSymbol();
        boolean esArray = ctx.NUM() != null;
        if (tipo == Tipo.VOID) {
            error(id.getLine(), "la variable " + id.getText() + " no puede ser de tipo void");
            tipo = Tipo.INT;   // se declara igualmente para no dar más errores
        }
        Simbolo s = new Simbolo(id.getText(), Simbolo.Categoria.VARIABLE, tipo, esArray, id.getLine());
        if (esArray) {
            s.tamano = numero(ctx.NUM().getSymbol());
            if (s.tamano <= 0) {
                error(id.getLine(), "el array " + id.getText() + " debe tener al menos un elemento");
                s.tamano = 1;
            } else if (s.tamano > MAX_ELEMENTOS) {
                error(id.getLine(), "el array " + id.getText() + " es demasiado grande (máximo "
                    + MAX_ELEMENTOS + " elementos)");
                s.tamano = 1;
            }
        }
        if (!declarar(s)) return null;

        if (tabla.esGlobal()) {
            s.global = true;
            globales.add(s);
        } else if (esArray) {
            arraysLocales.add(s);       // su sitio se decide al terminar la función
        } else {
            desplazamiento -= 4;
            s.desplazamiento = desplazamiento;
        }
        if (!s.global) funcionActual.locales.add(s);
        return null;
    }

    @Override
    public Tipo visitFunDeclaration(CMinusParser.FunDeclarationContext ctx) {
        Tipo tipo = Tipo.de(ctx.typeSpecifier().getText());
        Token id = ctx.ID().getSymbol();
        Simbolo f = new Simbolo(id.getText(), Simbolo.Categoria.FUNCION, tipo, false, id.getLine());
        simbolos.put(ctx, f);
        // Se declara antes de analizar el cuerpo, para permitir la recursión.
        declarar(f);

        funcionActual = f;
        desplazamiento = -8;            // s0-4: ra, s0-8: s0 del llamador
        arraysLocales = new ArrayList<>();
        tabla.abrir("función " + f.nombre);

        // Parámetros (comparten ámbito con las locales del principio del cuerpo)
        if (ctx.params().paramList() != null) {
            for (CMinusParser.ParamContext p : ctx.params().paramList().param()) {
                Tipo tp = Tipo.de(p.typeSpecifier().getText());
                Token pid = p.ID().getSymbol();
                boolean esArray = p.getChildCount() > 2;   // typeSpecifier ID '[' ']'
                if (tp == Tipo.VOID) {
                    error(pid.getLine(), "el parámetro " + pid.getText() + " no puede ser de tipo void");
                    tp = Tipo.INT;
                }
                Simbolo ps = new Simbolo(pid.getText(), Simbolo.Categoria.PARAMETRO, tp, esArray, pid.getLine());
                desplazamiento -= 4;    // un array se pasa por referencia: 4 bytes
                ps.desplazamiento = desplazamiento;
                f.parametros.add(ps);
                declarar(ps);
            }
        }
        if (f.parametros.size() > 8) {
            error(id.getLine(), "la función " + f.nombre
                + " tiene más de 8 parámetros; el compilador solo pasa argumentos en a0-a7");
        }

        // Cuerpo: mismo ámbito que los parámetros
        CMinusParser.CompoundStmtContext cuerpo = ctx.compoundStmt();
        for (CMinusParser.LocalDeclarationsContext d : cuerpo.localDeclarations()) visit(d);
        for (CMinusParser.StatementContext s : cuerpo.statement()) visit(s);

        // El enunciado solo pide que cada return de una función no void lleve
        // valor (visitReturnStmt), no que todos los caminos acaben en return.
        // Por eso esto es un aviso, como el warning de GCC: el análisis no
        // sabe, p. ej., que tras if (x < 0) ... if (x == 0) ... if (x > 0)
        // no queda ningún caso, y no debe rechazar programas válidos.
        if (tipo != Tipo.VOID && !siempreDevuelve(cuerpo.statement())) {
            errores.aviso(cuerpo.getStop().getLine(), "la función " + f.nombre + " es de tipo " + tipo
                + " y puede terminar sin devolver un valor (falta un return)");
        }

        // Los arrays locales van al final del marco, debajo de los escalares,
        // para que los escalares queden siempre cerca de s0.
        for (Simbolo a : arraysLocales) {
            desplazamiento -= 4 * a.tamano;
            a.desplazamiento = desplazamiento;     // dirección de a[0] = s0 + desplazamiento
        }
        f.tamanoMarco = (-desplazamiento + 15) / 16 * 16;

        tabla.cerrar();
        funcionActual = null;
        return null;
    }

    // ------------------------------------------------------------------
    // ¿Termina siempre con return?
    // ------------------------------------------------------------------

    /** Una secuencia de sentencias no llega a su final si alguna de ellas no lo hace. */
    private static boolean siempreDevuelve(List<CMinusParser.StatementContext> sentencias) {
        for (CMinusParser.StatementContext s : sentencias) {
            if (siempreDevuelve(s)) return true;
        }
        return false;
    }

    /**
     * true si la ejecución de la sentencia nunca sigue con la siguiente:
     * acaba en un return por todos los caminos o es un bucle que no termina
     * (C- no tiene break, así que de un bucle con condición siempre cierta
     * solo se sale con return).
     */
    private static boolean siempreDevuelve(CMinusParser.StatementContext s) {
        if (s.returnStmt() != null) return true;
        if (s.compoundStmt() != null) return siempreDevuelve(s.compoundStmt().statement());
        if (s.selectionStmt() != null) {
            var si = s.selectionStmt();
            Integer c = GeneradorRiscV.constante(si.expression());
            boolean entonces = siempreDevuelve(si.statement(0));
            boolean sino = si.ELSE() != null && siempreDevuelve(si.statement(1));
            if (c == null) return entonces && sino;
            return c != 0 ? entonces : sino;       // condición constante: solo cuenta una rama
        }
        if (s.iterationStmt() != null) {
            Integer c = GeneradorRiscV.constante(s.iterationStmt().expression());
            return c != null && c != 0;
        }
        if (s.forStmt() != null) {
            var cond = s.forStmt().condicion;
            if (cond == null) return true;          // for (...; ; ...) no termina
            Integer c = GeneradorRiscV.constante(cond);
            return c != null && c != 0;
        }
        return false;
    }

    // ------------------------------------------------------------------
    // Sentencias
    // ------------------------------------------------------------------

    @Override
    public Tipo visitCompoundStmt(CMinusParser.CompoundStmtContext ctx) {
        // Solo llegan aquí los bloques anidados: el cuerpo de una función
        // se trata en visitFunDeclaration.
        tabla.abrir("bloque " + (++bloques) + " (línea " + linea(ctx) + ")");
        visitChildren(ctx);
        tabla.cerrar();
        return null;
    }

    @Override
    public Tipo visitExpressionStmt(CMinusParser.ExpressionStmtContext ctx) {
        // Aquí sí se admite una llamada a una función void.
        if (ctx.expression() != null) visit(ctx.expression());
        return null;
    }

    @Override
    public Tipo visitSelectionStmt(CMinusParser.SelectionStmtContext ctx) {
        valor(visit(ctx.expression()), ctx.expression());
        for (CMinusParser.StatementContext s : ctx.statement()) visit(s);
        return null;
    }

    @Override
    public Tipo visitIterationStmt(CMinusParser.IterationStmtContext ctx) {
        valor(visit(ctx.expression()), ctx.expression());
        visit(ctx.statement());
        return null;
    }

    @Override
    public Tipo visitForStmt(CMinusParser.ForStmtContext ctx) {
        if (ctx.inicializacion != null) visit(ctx.inicializacion);
        if (ctx.condicion != null) valor(visit(ctx.condicion), ctx.condicion);
        if (ctx.actualizacion != null) visit(ctx.actualizacion);
        visit(ctx.statement());
        return null;
    }

    @Override
    public Tipo visitReturnStmt(CMinusParser.ReturnStmtContext ctx) {
        if (ctx.expression() != null) {
            Tipo t = valor(visit(ctx.expression()), ctx.expression());
            if (funcionActual.tipo == Tipo.VOID) {
                error(linea(ctx), "la función " + funcionActual.nombre
                    + " es void y no puede devolver un valor");
            } else {
                asignable(funcionActual.tipo, t, ctx.expression(),
                    "return de " + funcionActual.nombre);
            }
        } else if (funcionActual.tipo != Tipo.VOID) {
            error(linea(ctx), "la función " + funcionActual.nombre
                + " es de tipo " + funcionActual.tipo + " y su return debe llevar un valor");
        }
        return null;
    }

    // ------------------------------------------------------------------
    // Expresiones
    // ------------------------------------------------------------------

    @Override
    public Tipo visitExpression(CMinusParser.ExpressionContext ctx) {
        if (ctx.var() == null) return visit(ctx.logicalOrExpression());
        Tipo destino = visit(ctx.var());
        Tipo origen = valor(visit(ctx.expression()), ctx.expression());
        asignable(destino, origen, ctx.expression(), "asignación a " + ctx.var().getText());
        return destino;
    }

    @Override
    public Tipo visitLogicalOrExpression(CMinusParser.LogicalOrExpressionContext ctx) {
        if (ctx.logicalAndExpression().size() == 1) return visit(ctx.logicalAndExpression(0));
        for (var e : ctx.logicalAndExpression()) valor(visit(e), e);
        return Tipo.BOOL;
    }

    @Override
    public Tipo visitLogicalAndExpression(CMinusParser.LogicalAndExpressionContext ctx) {
        if (ctx.simpleExpression().size() == 1) return visit(ctx.simpleExpression(0));
        for (var e : ctx.simpleExpression()) valor(visit(e), e);
        return Tipo.BOOL;
    }

    @Override
    public Tipo visitSimpleExpression(CMinusParser.SimpleExpressionContext ctx) {
        if (ctx.relop() == null) return visit(ctx.additiveExpression(0));
        String op = ctx.relop().getText();
        var izq = ctx.additiveExpression(0);
        var der = ctx.additiveExpression(1);
        Tipo ti = valor(visit(izq), izq);
        Tipo td = valor(visit(der), der);
        if (op.equals("==") || op.equals("!=")) {
            if (comprobable(ti) && comprobable(td) && (ti == Tipo.BOOL) != (td == Tipo.BOOL)) {
                error(linea(ctx), "el operador " + op + " compara dos numéricos o dos bool, no "
                    + ti + " con " + td + " (" + ctx.getText() + ")");
            }
        } else {
            numerico(ti, izq, "el operador " + op);
            numerico(td, der, "el operador " + op);
        }
        return Tipo.BOOL;
    }

    @Override
    public Tipo visitAdditiveExpression(CMinusParser.AdditiveExpressionContext ctx) {
        if (ctx.term().size() == 1) return visit(ctx.term(0));
        for (var e : ctx.term()) numerico(valor(visit(e), e), e, "la suma o resta");
        return Tipo.INT;
    }

    @Override
    public Tipo visitTerm(CMinusParser.TermContext ctx) {
        if (ctx.unaryExpression().size() == 1) return visit(ctx.unaryExpression(0));
        for (var e : ctx.unaryExpression()) {
            numerico(valor(visit(e), e), e, "la multiplicación, división o módulo");
        }
        return Tipo.INT;
    }

    @Override
    public Tipo visitUnaryExpression(CMinusParser.UnaryExpressionContext ctx) {
        if (ctx.factor() != null) return visit(ctx.factor());
        Tipo t = valor(visit(ctx.unaryExpression()), ctx.unaryExpression());
        if (ctx.op.getText().equals("!")) return Tipo.BOOL;
        numerico(t, ctx.unaryExpression(), "el menos unario");
        return Tipo.INT;
    }

    @Override
    public Tipo visitFactor(CMinusParser.FactorContext ctx) {
        if (ctx.expression() != null) return visit(ctx.expression());
        if (ctx.var() != null) return visit(ctx.var());
        if (ctx.call() != null) return visit(ctx.call());
        if (ctx.NUM() != null) {
            numero(ctx.NUM().getSymbol());
            return Tipo.INT;
        }
        if (ctx.CHAR_LITERAL() != null) return Tipo.CHAR;
        return Tipo.BOOL;   // true / false
    }

    /** Uso de una variable (como valor o como destino de una asignación). */
    @Override
    public Tipo visitVar(CMinusParser.VarContext ctx) {
        String nombre = ctx.ID().getText();
        int lin = ctx.ID().getSymbol().getLine();
        boolean indexada = ctx.expression() != null;
        if (indexada) {
            numerico(valor(visit(ctx.expression()), ctx.expression()), ctx.expression(),
                "el índice de " + nombre);
        }

        Simbolo s = tabla.buscar(nombre);
        if (s == null) {
            error(lin, "la variable " + nombre + " no está declarada");
            return Tipo.ERROR;
        }
        if (s.esFuncion()) {
            error(lin, nombre + " es una función y no puede usarse como variable");
            return Tipo.ERROR;
        }
        simbolos.put(ctx, s);
        if (indexada && !s.esArray) {
            error(lin, "la variable " + nombre + " no es un array y no puede indexarse");
            return Tipo.ERROR;
        }
        if (!indexada && s.esArray) {
            error(lin, "el array " + nombre + " solo puede usarse indexado"
                + " (o como argumento de un parámetro array)");
            return Tipo.ERROR;
        }
        return s.tipo;
    }

    @Override
    public Tipo visitCall(CMinusParser.CallContext ctx) {
        String nombre = ctx.ID().getText();
        int lin = ctx.ID().getSymbol().getLine();
        List<CMinusParser.ExpressionContext> args = ctx.args().argList() == null
            ? List.of() : ctx.args().argList().expression();

        Simbolo f = tabla.buscar(nombre);
        if (f == null || !f.esFuncion()) {
            if (f == null) error(lin, "la función " + nombre + " no está declarada");
            else error(lin, nombre + " no es una función y no puede llamarse");
            for (var a : args) valor(visit(a), a);
            return Tipo.ERROR;
        }
        simbolos.put(ctx, f);

        if (args.size() != f.parametros.size()) {
            error(lin, "la función " + nombre + " espera " + f.parametros.size()
                + (f.parametros.size() == 1 ? " argumento" : " argumentos")
                + " y recibe " + args.size());
        }
        for (int i = 0; i < args.size(); i++) {
            CMinusParser.ExpressionContext a = args.get(i);
            Simbolo p = i < f.parametros.size() ? f.parametros.get(i) : null;
            if (p != null && p.esArray) {
                comprobarArgumentoArray(a, f, i + 1);
            } else {
                Tipo t = valor(visit(a), a);
                // output admite int, char y bool (ver README)
                if (p != null && !f.predefinida) {
                    asignable(p.tipo, t, a, "argumento " + (i + 1) + " de " + nombre);
                }
            }
        }
        return f.tipo;
    }

    /** Un parámetro array solo recibe el nombre de un array (sin índice). */
    private void comprobarArgumentoArray(CMinusParser.ExpressionContext a, Simbolo f, int n) {
        CMinusParser.VarContext v = varDesnuda(a);
        String msg = "el argumento " + n + " de " + f.nombre + " debe ser un array";
        if (v == null) {
            visit(a);
            error(linea(a), msg);
            return;
        }
        Simbolo s = tabla.buscar(v.ID().getText());
        if (s == null) {
            error(linea(a), "la variable " + v.ID().getText() + " no está declarada");
        } else if (s.esFuncion()) {
            error(linea(a), s.nombre + " es una función y no puede usarse como variable");
        } else if (!s.esArray) {
            error(linea(a), msg + " y " + s.nombre + " no lo es");
        } else if (s.tipo != f.parametros.get(n - 1).tipo) {
            error(linea(a), "el argumento " + n + " de " + f.nombre + " debe ser un array de "
                + f.parametros.get(n - 1).tipo + " y " + s.nombre + " es de " + s.tipo);
            simbolos.put(v, s);
        } else {
            simbolos.put(v, s);
        }
    }

    /** Si la expresión es solo un nombre de variable sin índice, lo devuelve. */
    public static CMinusParser.VarContext varDesnuda(CMinusParser.ExpressionContext e) {
        if (e.var() != null) return null;   // asignación
        var or = e.logicalOrExpression();
        if (or.logicalAndExpression().size() != 1) return null;
        var and = or.logicalAndExpression(0);
        if (and.simpleExpression().size() != 1) return null;
        var simple = and.simpleExpression(0);
        if (simple.relop() != null) return null;
        var add = simple.additiveExpression(0);
        if (add.term().size() != 1) return null;
        var term = add.term(0);
        if (term.unaryExpression().size() != 1) return null;
        var un = term.unaryExpression(0);
        if (un.factor() == null || un.factor().var() == null) return null;
        var v = un.factor().var();
        return v.expression() == null ? v : null;
    }

    /** Valor de una constante entera, comprobando que cabe en 32 bits. */
    private int numero(Token t) {
        try {
            return Integer.parseInt(t.getText());
        } catch (NumberFormatException e) {
            error(t.getLine(), "la constante " + t.getText() + " no cabe en un entero de 32 bits");
            return 0;
        }
    }
}
