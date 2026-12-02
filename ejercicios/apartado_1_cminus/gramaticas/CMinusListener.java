// Generated from CMinus.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CMinusParser}.
 */
public interface CMinusListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CMinusParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(CMinusParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(CMinusParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#declaration}.
	 * @param ctx the parse tree
	 */
	void enterDeclaration(CMinusParser.DeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#declaration}.
	 * @param ctx the parse tree
	 */
	void exitDeclaration(CMinusParser.DeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVarDeclaration(CMinusParser.VarDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#varDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVarDeclaration(CMinusParser.VarDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#typeSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterTypeSpecifier(CMinusParser.TypeSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#typeSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitTypeSpecifier(CMinusParser.TypeSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#funDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunDeclaration(CMinusParser.FunDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#funDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunDeclaration(CMinusParser.FunDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#params}.
	 * @param ctx the parse tree
	 */
	void enterParams(CMinusParser.ParamsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#params}.
	 * @param ctx the parse tree
	 */
	void exitParams(CMinusParser.ParamsContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#paramList}.
	 * @param ctx the parse tree
	 */
	void enterParamList(CMinusParser.ParamListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#paramList}.
	 * @param ctx the parse tree
	 */
	void exitParamList(CMinusParser.ParamListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#param}.
	 * @param ctx the parse tree
	 */
	void enterParam(CMinusParser.ParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#param}.
	 * @param ctx the parse tree
	 */
	void exitParam(CMinusParser.ParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#compoundStmt}.
	 * @param ctx the parse tree
	 */
	void enterCompoundStmt(CMinusParser.CompoundStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#compoundStmt}.
	 * @param ctx the parse tree
	 */
	void exitCompoundStmt(CMinusParser.CompoundStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#localDeclarations}.
	 * @param ctx the parse tree
	 */
	void enterLocalDeclarations(CMinusParser.LocalDeclarationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#localDeclarations}.
	 * @param ctx the parse tree
	 */
	void exitLocalDeclarations(CMinusParser.LocalDeclarationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(CMinusParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(CMinusParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#expressionStmt}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStmt(CMinusParser.ExpressionStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#expressionStmt}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStmt(CMinusParser.ExpressionStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#selectionStmt}.
	 * @param ctx the parse tree
	 */
	void enterSelectionStmt(CMinusParser.SelectionStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#selectionStmt}.
	 * @param ctx the parse tree
	 */
	void exitSelectionStmt(CMinusParser.SelectionStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#iterationStmt}.
	 * @param ctx the parse tree
	 */
	void enterIterationStmt(CMinusParser.IterationStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#iterationStmt}.
	 * @param ctx the parse tree
	 */
	void exitIterationStmt(CMinusParser.IterationStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#forStmt}.
	 * @param ctx the parse tree
	 */
	void enterForStmt(CMinusParser.ForStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#forStmt}.
	 * @param ctx the parse tree
	 */
	void exitForStmt(CMinusParser.ForStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmt(CMinusParser.ReturnStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmt(CMinusParser.ReturnStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(CMinusParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(CMinusParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalOrExpression(CMinusParser.LogicalOrExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalOrExpression(CMinusParser.LogicalOrExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalAndExpression(CMinusParser.LogicalAndExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalAndExpression(CMinusParser.LogicalAndExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#var}.
	 * @param ctx the parse tree
	 */
	void enterVar(CMinusParser.VarContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#var}.
	 * @param ctx the parse tree
	 */
	void exitVar(CMinusParser.VarContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#simpleExpression}.
	 * @param ctx the parse tree
	 */
	void enterSimpleExpression(CMinusParser.SimpleExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#simpleExpression}.
	 * @param ctx the parse tree
	 */
	void exitSimpleExpression(CMinusParser.SimpleExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#relop}.
	 * @param ctx the parse tree
	 */
	void enterRelop(CMinusParser.RelopContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#relop}.
	 * @param ctx the parse tree
	 */
	void exitRelop(CMinusParser.RelopContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveExpression(CMinusParser.AdditiveExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveExpression(CMinusParser.AdditiveExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#term}.
	 * @param ctx the parse tree
	 */
	void enterTerm(CMinusParser.TermContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#term}.
	 * @param ctx the parse tree
	 */
	void exitTerm(CMinusParser.TermContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpression(CMinusParser.UnaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpression(CMinusParser.UnaryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#factor}.
	 * @param ctx the parse tree
	 */
	void enterFactor(CMinusParser.FactorContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#factor}.
	 * @param ctx the parse tree
	 */
	void exitFactor(CMinusParser.FactorContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#call}.
	 * @param ctx the parse tree
	 */
	void enterCall(CMinusParser.CallContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#call}.
	 * @param ctx the parse tree
	 */
	void exitCall(CMinusParser.CallContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#args}.
	 * @param ctx the parse tree
	 */
	void enterArgs(CMinusParser.ArgsContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#args}.
	 * @param ctx the parse tree
	 */
	void exitArgs(CMinusParser.ArgsContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusParser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(CMinusParser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusParser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(CMinusParser.ArgListContext ctx);
}