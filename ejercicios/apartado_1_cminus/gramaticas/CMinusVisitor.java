// Generated from CMinus.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CMinusParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CMinusVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CMinusParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(CMinusParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#declaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclaration(CMinusParser.DeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#varDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDeclaration(CMinusParser.VarDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#typeSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTypeSpecifier(CMinusParser.TypeSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#funDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunDeclaration(CMinusParser.FunDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(CMinusParser.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#paramList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(CMinusParser.ParamListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam(CMinusParser.ParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#compoundStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompoundStmt(CMinusParser.CompoundStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#localDeclarations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLocalDeclarations(CMinusParser.LocalDeclarationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(CMinusParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#expressionStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStmt(CMinusParser.ExpressionStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#selectionStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSelectionStmt(CMinusParser.SelectionStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#iterationStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIterationStmt(CMinusParser.IterationStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#forStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(CMinusParser.ForStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#returnStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(CMinusParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(CMinusParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#logicalOrExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalOrExpression(CMinusParser.LogicalOrExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#logicalAndExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalAndExpression(CMinusParser.LogicalAndExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#var}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVar(CMinusParser.VarContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#simpleExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSimpleExpression(CMinusParser.SimpleExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#relop}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelop(CMinusParser.RelopContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#additiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveExpression(CMinusParser.AdditiveExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#term}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTerm(CMinusParser.TermContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#unaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpression(CMinusParser.UnaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#factor}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFactor(CMinusParser.FactorContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#call}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCall(CMinusParser.CallContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#args}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgs(CMinusParser.ArgsContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusParser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(CMinusParser.ArgListContext ctx);
}