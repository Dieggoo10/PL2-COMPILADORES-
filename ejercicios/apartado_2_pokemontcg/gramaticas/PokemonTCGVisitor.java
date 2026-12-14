// Generated from PokemonTCG.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link PokemonTCGParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface PokemonTCGVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#gameLog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitGameLog(PokemonTCGParser.GameLogContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#setupSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetupSection(PokemonTCGParser.SetupSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#setupLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSetupLine(PokemonTCGParser.SetupLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#coinFlipChoiceLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoinFlipChoiceLine(PokemonTCGParser.CoinFlipChoiceLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#coinFlipWinLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoinFlipWinLine(PokemonTCGParser.CoinFlipWinLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#coinFlipDecisionLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoinFlipDecisionLine(PokemonTCGParser.CoinFlipDecisionLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#drawInitialHandLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrawInitialHandLine(PokemonTCGParser.DrawInitialHandLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#mulliganLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulliganLine(PokemonTCGParser.MulliganLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#mulliganRevealedHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulliganRevealedHeader(PokemonTCGParser.MulliganRevealedHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#mulliganDrawLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulliganDrawLine(PokemonTCGParser.MulliganDrawLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#playCardLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlayCardLine(PokemonTCGParser.PlayCardLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#turnSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTurnSection(PokemonTCGParser.TurnSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#turnHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTurnHeader(PokemonTCGParser.TurnHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#turnAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTurnAction(PokemonTCGParser.TurnActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#drawAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDrawAction(PokemonTCGParser.DrawActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#playAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlayAction(PokemonTCGParser.PlayActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#attachEnergyAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttachEnergyAction(PokemonTCGParser.AttachEnergyActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#evolveAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEvolveAction(PokemonTCGParser.EvolveActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#retreatAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRetreatAction(PokemonTCGParser.RetreatActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#switchAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchAction(PokemonTCGParser.SwitchActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#attackAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttackAction(PokemonTCGParser.AttackActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#extraDamageClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExtraDamageClause(PokemonTCGParser.ExtraDamageClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#abilityOrCardEffectAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAbilityOrCardEffectAction(PokemonTCGParser.AbilityOrCardEffectActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#timeoutAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTimeoutAction(PokemonTCGParser.TimeoutActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#prizeAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrizeAction(PokemonTCGParser.PrizeActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#koAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKoAction(PokemonTCGParser.KoActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#cardAddedHandAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCardAddedHandAction(PokemonTCGParser.CardAddedHandActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#activeSpotUpdateAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActiveSpotUpdateAction(PokemonTCGParser.ActiveSpotUpdateActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#discardAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDiscardAction(PokemonTCGParser.DiscardActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#damageCounterAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDamageCounterAction(PokemonTCGParser.DamageCounterActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#healAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitHealAction(PokemonTCGParser.HealActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#activateAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActivateAction(PokemonTCGParser.ActivateActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#effectUsedAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEffectUsedAction(PokemonTCGParser.EffectUsedActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#endTurnAction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndTurnAction(PokemonTCGParser.EndTurnActionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLine(PokemonTCGParser.SubLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineDraw}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineDraw(PokemonTCGParser.SubLineDrawContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineShuffleDeck}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineShuffleDeck(PokemonTCGParser.SubLineShuffleDeckContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineShuffleHand}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineShuffleHand(PokemonTCGParser.SubLineShuffleHandContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineDiscard}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineDiscard(PokemonTCGParser.SubLineDiscardContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineAttach}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineAttach(PokemonTCGParser.SubLineAttachContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineEvolve}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineEvolve(PokemonTCGParser.SubLineEvolveContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineSwitch}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineSwitch(PokemonTCGParser.SubLineSwitchContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineMoveCard}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineMoveCard(PokemonTCGParser.SubLineMoveCardContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineDamageCounters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineDamageCounters(PokemonTCGParser.SubLineDamageCountersContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLinePrizeOperations}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLinePrizeOperations(PokemonTCGParser.SubLinePrizeOperationsContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineSpecialCondition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineSpecialCondition(PokemonTCGParser.SubLineSpecialConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#specialCondition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSpecialCondition(PokemonTCGParser.SpecialConditionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineDamage}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineDamage(PokemonTCGParser.SubLineDamageContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineDamagePrevented}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineDamagePrevented(PokemonTCGParser.SubLineDamagePreventedContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#subLineDamageBreakdownHeader}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubLineDamageBreakdownHeader(PokemonTCGParser.SubLineDamageBreakdownHeaderContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#damageBreakdownItem}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDamageBreakdownItem(PokemonTCGParser.DamageBreakdownItemContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#cardBulletLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCardBulletLine(PokemonTCGParser.CardBulletLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#choiceSubLine}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitChoiceSubLine(PokemonTCGParser.ChoiceSubLineContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#cardList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCardList(PokemonTCGParser.CardListContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#checkupSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCheckupSection(PokemonTCGParser.CheckupSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#otherEndReason}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitOtherEndReason(PokemonTCGParser.OtherEndReasonContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#endSection}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEndSection(PokemonTCGParser.EndSectionContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#pokemonRef}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPokemonRef(PokemonTCGParser.PokemonRefContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#cardName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCardName(PokemonTCGParser.CardNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#pokemonCard}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPokemonCard(PokemonTCGParser.PokemonCardContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#trainerCard}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTrainerCard(PokemonTCGParser.TrainerCardContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#energyCard}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnergyCard(PokemonTCGParser.EnergyCardContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#playerName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPlayerName(PokemonTCGParser.PlayerNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#attackOrAbilityName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAttackOrAbilityName(PokemonTCGParser.AttackOrAbilityNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link PokemonTCGParser#energyType}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEnergyType(PokemonTCGParser.EnergyTypeContext ctx);
}