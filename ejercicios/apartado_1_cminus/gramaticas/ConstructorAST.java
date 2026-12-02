public class ConstructorAST extends CMinusBaseVisitor<NodoAST> {

    @Override
    public NodoAST visitProgram(CMinusParser.ProgramContext ctx) {
        NodoAST programa = new NodoAST("Programa");
        for (var declaracion : ctx.declaration()) {
            programa.agregarHijo(visit(declaracion));
        }
        return programa;
    }

    @Override
    public NodoAST visitDeclaration(CMinusParser.DeclarationContext ctx) {
        return ctx.varDeclaration() != null
            ? visit(ctx.varDeclaration()) : visit(ctx.funDeclaration());
    }

    @Override
    public NodoAST visitVarDeclaration(CMinusParser.VarDeclarationContext ctx) {
        String tipo = ctx.typeSpecifier().getText();
        String nombre = ctx.ID().getText();
        if (ctx.NUM() != null) {
            return new NodoAST("DeclaracionArray", nombre)
                .agregarHijo(new NodoAST("Tipo", tipo))
                .agregarHijo(new NodoAST("Tamano", ctx.NUM().getText()));
        }
        return new NodoAST("DeclaracionVariable", nombre)
            .agregarHijo(new NodoAST("Tipo", tipo));
    }

    @Override
    public NodoAST visitFunDeclaration(CMinusParser.FunDeclarationContext ctx) {
        return new NodoAST("Funcion", ctx.ID().getText())
            .agregarHijo(new NodoAST("TipoRetorno", ctx.typeSpecifier().getText()))
            .agregarHijo(visit(ctx.params()))
            .agregarHijo(visit(ctx.compoundStmt()));
    }

    @Override
    public NodoAST visitParams(CMinusParser.ParamsContext ctx) {
        return ctx.paramList() != null
            ? visit(ctx.paramList()) : new NodoAST("Parametros");
    }

    @Override
    public NodoAST visitParamList(CMinusParser.ParamListContext ctx) {
        NodoAST parametros = new NodoAST("Parametros");
        for (var parametro : ctx.param()) {
            parametros.agregarHijo(visit(parametro));
        }
        return parametros;
    }

    @Override
    public NodoAST visitParam(CMinusParser.ParamContext ctx) {
        boolean esArray = ctx.getText().endsWith("[]");
        return new NodoAST(esArray ? "ParametroArray" : "Parametro", ctx.ID().getText())
            .agregarHijo(new NodoAST("Tipo", ctx.typeSpecifier().getText()));
    }

    @Override
    public NodoAST visitCompoundStmt(CMinusParser.CompoundStmtContext ctx) {
        NodoAST bloque = new NodoAST("Bloque");
        for (var declaracion : ctx.localDeclarations()) {
            bloque.agregarHijo(visit(declaracion));
        }
        for (var sentencia : ctx.statement()) {
            bloque.agregarHijo(visit(sentencia));
        }
        return bloque;
    }

    @Override
    public NodoAST visitLocalDeclarations(CMinusParser.LocalDeclarationsContext ctx) {
        return visit(ctx.varDeclaration());
    }

    @Override
    public NodoAST visitStatement(CMinusParser.StatementContext ctx) {
        if (ctx.expressionStmt() != null) return visit(ctx.expressionStmt());
        if (ctx.compoundStmt() != null) return visit(ctx.compoundStmt());
        if (ctx.selectionStmt() != null) return visit(ctx.selectionStmt());
        if (ctx.iterationStmt() != null) return visit(ctx.iterationStmt());
        if (ctx.forStmt() != null) return visit(ctx.forStmt());
        return visit(ctx.returnStmt());
    }

    @Override
    public NodoAST visitExpressionStmt(CMinusParser.ExpressionStmtContext ctx) {
        return ctx.expression() == null ? new NodoAST("SentenciaVacia")
            : new NodoAST("SentenciaExpresion").agregarHijo(visit(ctx.expression()));
    }

    @Override
    public NodoAST visitSelectionStmt(CMinusParser.SelectionStmtContext ctx) {
        NodoAST nodo = new NodoAST("If")
            .agregarHijo(visit(ctx.expression()))
            .agregarHijo(visit(ctx.statement(0)));
        if (ctx.ELSE() != null) nodo.agregarHijo(visit(ctx.statement(1)));
        return nodo;
    }

    @Override
    public NodoAST visitIterationStmt(CMinusParser.IterationStmtContext ctx) {
        return new NodoAST("While")
            .agregarHijo(visit(ctx.expression()))
            .agregarHijo(visit(ctx.statement()));
    }

    @Override
    public NodoAST visitForStmt(CMinusParser.ForStmtContext ctx) {
        return new NodoAST("For")
            .agregarHijo(crearParteFor("Inicializacion", ctx.inicializacion))
            .agregarHijo(crearParteFor("Condicion", ctx.condicion))
            .agregarHijo(crearParteFor("Actualizacion", ctx.actualizacion))
            .agregarHijo(visit(ctx.statement()));
    }

    private NodoAST crearParteFor(String nombre, CMinusParser.ExpressionContext expresion) {
        NodoAST parte = new NodoAST(nombre);
        if (expresion != null) parte.agregarHijo(visit(expresion));
        return parte;
    }

    @Override
    public NodoAST visitReturnStmt(CMinusParser.ReturnStmtContext ctx) {
        NodoAST nodo = new NodoAST("Return");
        if (ctx.expression() != null) nodo.agregarHijo(visit(ctx.expression()));
        return nodo;
    }

    @Override
    public NodoAST visitExpression(CMinusParser.ExpressionContext ctx) {
        if (ctx.var() != null) {
            return new NodoAST("Asignacion")
                .agregarHijo(visit(ctx.var()))
                .agregarHijo(visit(ctx.expression()));
        }
        return visit(ctx.logicalOrExpression());
    }

    @Override
    public NodoAST visitLogicalOrExpression(CMinusParser.LogicalOrExpressionContext ctx) {
        NodoAST resultado = visit(ctx.logicalAndExpression(0));
        for (int i = 1; i < ctx.logicalAndExpression().size(); i++) {
            resultado = new NodoAST("Operador", "||")
                .agregarHijo(resultado)
                .agregarHijo(visit(ctx.logicalAndExpression(i)));
        }
        return resultado;
    }

    @Override
    public NodoAST visitLogicalAndExpression(CMinusParser.LogicalAndExpressionContext ctx) {
        NodoAST resultado = visit(ctx.simpleExpression(0));
        for (int i = 1; i < ctx.simpleExpression().size(); i++) {
            resultado = new NodoAST("Operador", "&&")
                .agregarHijo(resultado)
                .agregarHijo(visit(ctx.simpleExpression(i)));
        }
        return resultado;
    }

    @Override
    public NodoAST visitVar(CMinusParser.VarContext ctx) {
        if (ctx.expression() != null) {
            return new NodoAST("AccesoArray", ctx.ID().getText())
                .agregarHijo(visit(ctx.expression()));
        }
        return new NodoAST("Variable", ctx.ID().getText());
    }

    @Override
    public NodoAST visitSimpleExpression(CMinusParser.SimpleExpressionContext ctx) {
        NodoAST izquierdo = visit(ctx.additiveExpression(0));
        if (ctx.relop() == null) return izquierdo;
        return new NodoAST("Operador", ctx.relop().getText())
            .agregarHijo(izquierdo)
            .agregarHijo(visit(ctx.additiveExpression(1)));
    }

    @Override
    public NodoAST visitAdditiveExpression(CMinusParser.AdditiveExpressionContext ctx) {
        NodoAST resultado = visit(ctx.term(0));
        for (int i = 1; i < ctx.term().size(); i++) {
            resultado = new NodoAST("Operador", ctx.getChild(2 * i - 1).getText())
                .agregarHijo(resultado).agregarHijo(visit(ctx.term(i)));
        }
        return resultado;
    }

    @Override
    public NodoAST visitTerm(CMinusParser.TermContext ctx) {
        NodoAST resultado = visit(ctx.unaryExpression(0));
        for (int i = 1; i < ctx.unaryExpression().size(); i++) {
            resultado = new NodoAST("Operador", ctx.getChild(2 * i - 1).getText())
                .agregarHijo(resultado).agregarHijo(visit(ctx.unaryExpression(i)));
        }
        return resultado;
    }

    @Override
    public NodoAST visitUnaryExpression(CMinusParser.UnaryExpressionContext ctx) {
        if (ctx.unaryExpression() != null) {
            return new NodoAST("OperadorUnario", ctx.op.getText())
                .agregarHijo(visit(ctx.unaryExpression()));
        }
        return visit(ctx.factor());
    }

    @Override
    public NodoAST visitFactor(CMinusParser.FactorContext ctx) {
        if (ctx.expression() != null) return visit(ctx.expression());
        if (ctx.var() != null) return visit(ctx.var());
        if (ctx.call() != null) return visit(ctx.call());
        if (ctx.CHAR_LITERAL() != null) {
            return new NodoAST("Caracter", ctx.CHAR_LITERAL().getText());
        }
        if (ctx.TRUE() != null) return new NodoAST("Booleano", "true");
        if (ctx.FALSE() != null) return new NodoAST("Booleano", "false");
        return new NodoAST("Numero", ctx.NUM().getText());
    }

    @Override
    public NodoAST visitCall(CMinusParser.CallContext ctx) {
        return new NodoAST("Llamada", ctx.ID().getText()).agregarHijo(visit(ctx.args()));
    }

    @Override
    public NodoAST visitArgs(CMinusParser.ArgsContext ctx) {
        return ctx.argList() != null ? visit(ctx.argList()) : new NodoAST("Argumentos");
    }

    @Override
    public NodoAST visitArgList(CMinusParser.ArgListContext ctx) {
        NodoAST argumentos = new NodoAST("Argumentos");
        for (var expresion : ctx.expression()) {
            argumentos.agregarHijo(visit(expresion));
        }
        return argumentos;
    }
}