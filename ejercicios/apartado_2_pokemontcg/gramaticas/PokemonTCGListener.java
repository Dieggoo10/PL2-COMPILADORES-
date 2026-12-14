// Generated from PokemonTCG.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link PokemonTCGParser}.
 */
public interface PokemonTCGListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#gameLog}.
	 * @param ctx the parse tree
	 */
	void enterGameLog(PokemonTCGParser.GameLogContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#gameLog}.
	 * @param ctx the parse tree
	 */
	void exitGameLog(PokemonTCGParser.GameLogContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#setupSection}.
	 * @param ctx the parse tree
	 */
	void enterSetupSection(PokemonTCGParser.SetupSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#setupSection}.
	 * @param ctx the parse tree
	 */
	void exitSetupSection(PokemonTCGParser.SetupSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#setupLine}.
	 * @param ctx the parse tree
	 */
	void enterSetupLine(PokemonTCGParser.SetupLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#setupLine}.
	 * @param ctx the parse tree
	 */
	void exitSetupLine(PokemonTCGParser.SetupLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#coinFlipChoiceLine}.
	 * @param ctx the parse tree
	 */
	void enterCoinFlipChoiceLine(PokemonTCGParser.CoinFlipChoiceLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#coinFlipChoiceLine}.
	 * @param ctx the parse tree
	 */
	void exitCoinFlipChoiceLine(PokemonTCGParser.CoinFlipChoiceLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#coinFlipWinLine}.
	 * @param ctx the parse tree
	 */
	void enterCoinFlipWinLine(PokemonTCGParser.CoinFlipWinLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#coinFlipWinLine}.
	 * @param ctx the parse tree
	 */
	void exitCoinFlipWinLine(PokemonTCGParser.CoinFlipWinLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#coinFlipDecisionLine}.
	 * @param ctx the parse tree
	 */
	void enterCoinFlipDecisionLine(PokemonTCGParser.CoinFlipDecisionLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#coinFlipDecisionLine}.
	 * @param ctx the parse tree
	 */
	void exitCoinFlipDecisionLine(PokemonTCGParser.CoinFlipDecisionLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#drawInitialHandLine}.
	 * @param ctx the parse tree
	 */
	void enterDrawInitialHandLine(PokemonTCGParser.DrawInitialHandLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#drawInitialHandLine}.
	 * @param ctx the parse tree
	 */
	void exitDrawInitialHandLine(PokemonTCGParser.DrawInitialHandLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#mulliganLine}.
	 * @param ctx the parse tree
	 */
	void enterMulliganLine(PokemonTCGParser.MulliganLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#mulliganLine}.
	 * @param ctx the parse tree
	 */
	void exitMulliganLine(PokemonTCGParser.MulliganLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#mulliganRevealedHeader}.
	 * @param ctx the parse tree
	 */
	void enterMulliganRevealedHeader(PokemonTCGParser.MulliganRevealedHeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#mulliganRevealedHeader}.
	 * @param ctx the parse tree
	 */
	void exitMulliganRevealedHeader(PokemonTCGParser.MulliganRevealedHeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#mulliganDrawLine}.
	 * @param ctx the parse tree
	 */
	void enterMulliganDrawLine(PokemonTCGParser.MulliganDrawLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#mulliganDrawLine}.
	 * @param ctx the parse tree
	 */
	void exitMulliganDrawLine(PokemonTCGParser.MulliganDrawLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#playCardLine}.
	 * @param ctx the parse tree
	 */
	void enterPlayCardLine(PokemonTCGParser.PlayCardLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#playCardLine}.
	 * @param ctx the parse tree
	 */
	void exitPlayCardLine(PokemonTCGParser.PlayCardLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#turnSection}.
	 * @param ctx the parse tree
	 */
	void enterTurnSection(PokemonTCGParser.TurnSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#turnSection}.
	 * @param ctx the parse tree
	 */
	void exitTurnSection(PokemonTCGParser.TurnSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#turnHeader}.
	 * @param ctx the parse tree
	 */
	void enterTurnHeader(PokemonTCGParser.TurnHeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#turnHeader}.
	 * @param ctx the parse tree
	 */
	void exitTurnHeader(PokemonTCGParser.TurnHeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#turnAction}.
	 * @param ctx the parse tree
	 */
	void enterTurnAction(PokemonTCGParser.TurnActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#turnAction}.
	 * @param ctx the parse tree
	 */
	void exitTurnAction(PokemonTCGParser.TurnActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#drawAction}.
	 * @param ctx the parse tree
	 */
	void enterDrawAction(PokemonTCGParser.DrawActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#drawAction}.
	 * @param ctx the parse tree
	 */
	void exitDrawAction(PokemonTCGParser.DrawActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#playAction}.
	 * @param ctx the parse tree
	 */
	void enterPlayAction(PokemonTCGParser.PlayActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#playAction}.
	 * @param ctx the parse tree
	 */
	void exitPlayAction(PokemonTCGParser.PlayActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#attachEnergyAction}.
	 * @param ctx the parse tree
	 */
	void enterAttachEnergyAction(PokemonTCGParser.AttachEnergyActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#attachEnergyAction}.
	 * @param ctx the parse tree
	 */
	void exitAttachEnergyAction(PokemonTCGParser.AttachEnergyActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#evolveAction}.
	 * @param ctx the parse tree
	 */
	void enterEvolveAction(PokemonTCGParser.EvolveActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#evolveAction}.
	 * @param ctx the parse tree
	 */
	void exitEvolveAction(PokemonTCGParser.EvolveActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#retreatAction}.
	 * @param ctx the parse tree
	 */
	void enterRetreatAction(PokemonTCGParser.RetreatActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#retreatAction}.
	 * @param ctx the parse tree
	 */
	void exitRetreatAction(PokemonTCGParser.RetreatActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#switchAction}.
	 * @param ctx the parse tree
	 */
	void enterSwitchAction(PokemonTCGParser.SwitchActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#switchAction}.
	 * @param ctx the parse tree
	 */
	void exitSwitchAction(PokemonTCGParser.SwitchActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#attackAction}.
	 * @param ctx the parse tree
	 */
	void enterAttackAction(PokemonTCGParser.AttackActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#attackAction}.
	 * @param ctx the parse tree
	 */
	void exitAttackAction(PokemonTCGParser.AttackActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#extraDamageClause}.
	 * @param ctx the parse tree
	 */
	void enterExtraDamageClause(PokemonTCGParser.ExtraDamageClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#extraDamageClause}.
	 * @param ctx the parse tree
	 */
	void exitExtraDamageClause(PokemonTCGParser.ExtraDamageClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#abilityOrCardEffectAction}.
	 * @param ctx the parse tree
	 */
	void enterAbilityOrCardEffectAction(PokemonTCGParser.AbilityOrCardEffectActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#abilityOrCardEffectAction}.
	 * @param ctx the parse tree
	 */
	void exitAbilityOrCardEffectAction(PokemonTCGParser.AbilityOrCardEffectActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#timeoutAction}.
	 * @param ctx the parse tree
	 */
	void enterTimeoutAction(PokemonTCGParser.TimeoutActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#timeoutAction}.
	 * @param ctx the parse tree
	 */
	void exitTimeoutAction(PokemonTCGParser.TimeoutActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#prizeAction}.
	 * @param ctx the parse tree
	 */
	void enterPrizeAction(PokemonTCGParser.PrizeActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#prizeAction}.
	 * @param ctx the parse tree
	 */
	void exitPrizeAction(PokemonTCGParser.PrizeActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#koAction}.
	 * @param ctx the parse tree
	 */
	void enterKoAction(PokemonTCGParser.KoActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#koAction}.
	 * @param ctx the parse tree
	 */
	void exitKoAction(PokemonTCGParser.KoActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#cardAddedHandAction}.
	 * @param ctx the parse tree
	 */
	void enterCardAddedHandAction(PokemonTCGParser.CardAddedHandActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#cardAddedHandAction}.
	 * @param ctx the parse tree
	 */
	void exitCardAddedHandAction(PokemonTCGParser.CardAddedHandActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#activeSpotUpdateAction}.
	 * @param ctx the parse tree
	 */
	void enterActiveSpotUpdateAction(PokemonTCGParser.ActiveSpotUpdateActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#activeSpotUpdateAction}.
	 * @param ctx the parse tree
	 */
	void exitActiveSpotUpdateAction(PokemonTCGParser.ActiveSpotUpdateActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#discardAction}.
	 * @param ctx the parse tree
	 */
	void enterDiscardAction(PokemonTCGParser.DiscardActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#discardAction}.
	 * @param ctx the parse tree
	 */
	void exitDiscardAction(PokemonTCGParser.DiscardActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#damageCounterAction}.
	 * @param ctx the parse tree
	 */
	void enterDamageCounterAction(PokemonTCGParser.DamageCounterActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#damageCounterAction}.
	 * @param ctx the parse tree
	 */
	void exitDamageCounterAction(PokemonTCGParser.DamageCounterActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#healAction}.
	 * @param ctx the parse tree
	 */
	void enterHealAction(PokemonTCGParser.HealActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#healAction}.
	 * @param ctx the parse tree
	 */
	void exitHealAction(PokemonTCGParser.HealActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#activateAction}.
	 * @param ctx the parse tree
	 */
	void enterActivateAction(PokemonTCGParser.ActivateActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#activateAction}.
	 * @param ctx the parse tree
	 */
	void exitActivateAction(PokemonTCGParser.ActivateActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#effectUsedAction}.
	 * @param ctx the parse tree
	 */
	void enterEffectUsedAction(PokemonTCGParser.EffectUsedActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#effectUsedAction}.
	 * @param ctx the parse tree
	 */
	void exitEffectUsedAction(PokemonTCGParser.EffectUsedActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#endTurnAction}.
	 * @param ctx the parse tree
	 */
	void enterEndTurnAction(PokemonTCGParser.EndTurnActionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#endTurnAction}.
	 * @param ctx the parse tree
	 */
	void exitEndTurnAction(PokemonTCGParser.EndTurnActionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLine}.
	 * @param ctx the parse tree
	 */
	void enterSubLine(PokemonTCGParser.SubLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLine}.
	 * @param ctx the parse tree
	 */
	void exitSubLine(PokemonTCGParser.SubLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineDraw}.
	 * @param ctx the parse tree
	 */
	void enterSubLineDraw(PokemonTCGParser.SubLineDrawContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineDraw}.
	 * @param ctx the parse tree
	 */
	void exitSubLineDraw(PokemonTCGParser.SubLineDrawContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineShuffleDeck}.
	 * @param ctx the parse tree
	 */
	void enterSubLineShuffleDeck(PokemonTCGParser.SubLineShuffleDeckContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineShuffleDeck}.
	 * @param ctx the parse tree
	 */
	void exitSubLineShuffleDeck(PokemonTCGParser.SubLineShuffleDeckContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineShuffleHand}.
	 * @param ctx the parse tree
	 */
	void enterSubLineShuffleHand(PokemonTCGParser.SubLineShuffleHandContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineShuffleHand}.
	 * @param ctx the parse tree
	 */
	void exitSubLineShuffleHand(PokemonTCGParser.SubLineShuffleHandContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineDiscard}.
	 * @param ctx the parse tree
	 */
	void enterSubLineDiscard(PokemonTCGParser.SubLineDiscardContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineDiscard}.
	 * @param ctx the parse tree
	 */
	void exitSubLineDiscard(PokemonTCGParser.SubLineDiscardContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineAttach}.
	 * @param ctx the parse tree
	 */
	void enterSubLineAttach(PokemonTCGParser.SubLineAttachContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineAttach}.
	 * @param ctx the parse tree
	 */
	void exitSubLineAttach(PokemonTCGParser.SubLineAttachContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineEvolve}.
	 * @param ctx the parse tree
	 */
	void enterSubLineEvolve(PokemonTCGParser.SubLineEvolveContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineEvolve}.
	 * @param ctx the parse tree
	 */
	void exitSubLineEvolve(PokemonTCGParser.SubLineEvolveContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineSwitch}.
	 * @param ctx the parse tree
	 */
	void enterSubLineSwitch(PokemonTCGParser.SubLineSwitchContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineSwitch}.
	 * @param ctx the parse tree
	 */
	void exitSubLineSwitch(PokemonTCGParser.SubLineSwitchContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineMoveCard}.
	 * @param ctx the parse tree
	 */
	void enterSubLineMoveCard(PokemonTCGParser.SubLineMoveCardContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineMoveCard}.
	 * @param ctx the parse tree
	 */
	void exitSubLineMoveCard(PokemonTCGParser.SubLineMoveCardContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineDamageCounters}.
	 * @param ctx the parse tree
	 */
	void enterSubLineDamageCounters(PokemonTCGParser.SubLineDamageCountersContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineDamageCounters}.
	 * @param ctx the parse tree
	 */
	void exitSubLineDamageCounters(PokemonTCGParser.SubLineDamageCountersContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLinePrizeOperations}.
	 * @param ctx the parse tree
	 */
	void enterSubLinePrizeOperations(PokemonTCGParser.SubLinePrizeOperationsContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLinePrizeOperations}.
	 * @param ctx the parse tree
	 */
	void exitSubLinePrizeOperations(PokemonTCGParser.SubLinePrizeOperationsContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineSpecialCondition}.
	 * @param ctx the parse tree
	 */
	void enterSubLineSpecialCondition(PokemonTCGParser.SubLineSpecialConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineSpecialCondition}.
	 * @param ctx the parse tree
	 */
	void exitSubLineSpecialCondition(PokemonTCGParser.SubLineSpecialConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#specialCondition}.
	 * @param ctx the parse tree
	 */
	void enterSpecialCondition(PokemonTCGParser.SpecialConditionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#specialCondition}.
	 * @param ctx the parse tree
	 */
	void exitSpecialCondition(PokemonTCGParser.SpecialConditionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineDamage}.
	 * @param ctx the parse tree
	 */
	void enterSubLineDamage(PokemonTCGParser.SubLineDamageContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineDamage}.
	 * @param ctx the parse tree
	 */
	void exitSubLineDamage(PokemonTCGParser.SubLineDamageContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineDamagePrevented}.
	 * @param ctx the parse tree
	 */
	void enterSubLineDamagePrevented(PokemonTCGParser.SubLineDamagePreventedContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineDamagePrevented}.
	 * @param ctx the parse tree
	 */
	void exitSubLineDamagePrevented(PokemonTCGParser.SubLineDamagePreventedContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#subLineDamageBreakdownHeader}.
	 * @param ctx the parse tree
	 */
	void enterSubLineDamageBreakdownHeader(PokemonTCGParser.SubLineDamageBreakdownHeaderContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#subLineDamageBreakdownHeader}.
	 * @param ctx the parse tree
	 */
	void exitSubLineDamageBreakdownHeader(PokemonTCGParser.SubLineDamageBreakdownHeaderContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#damageBreakdownItem}.
	 * @param ctx the parse tree
	 */
	void enterDamageBreakdownItem(PokemonTCGParser.DamageBreakdownItemContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#damageBreakdownItem}.
	 * @param ctx the parse tree
	 */
	void exitDamageBreakdownItem(PokemonTCGParser.DamageBreakdownItemContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#cardBulletLine}.
	 * @param ctx the parse tree
	 */
	void enterCardBulletLine(PokemonTCGParser.CardBulletLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#cardBulletLine}.
	 * @param ctx the parse tree
	 */
	void exitCardBulletLine(PokemonTCGParser.CardBulletLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#choiceSubLine}.
	 * @param ctx the parse tree
	 */
	void enterChoiceSubLine(PokemonTCGParser.ChoiceSubLineContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#choiceSubLine}.
	 * @param ctx the parse tree
	 */
	void exitChoiceSubLine(PokemonTCGParser.ChoiceSubLineContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#cardList}.
	 * @param ctx the parse tree
	 */
	void enterCardList(PokemonTCGParser.CardListContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#cardList}.
	 * @param ctx the parse tree
	 */
	void exitCardList(PokemonTCGParser.CardListContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#checkupSection}.
	 * @param ctx the parse tree
	 */
	void enterCheckupSection(PokemonTCGParser.CheckupSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#checkupSection}.
	 * @param ctx the parse tree
	 */
	void exitCheckupSection(PokemonTCGParser.CheckupSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#otherEndReason}.
	 * @param ctx the parse tree
	 */
	void enterOtherEndReason(PokemonTCGParser.OtherEndReasonContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#otherEndReason}.
	 * @param ctx the parse tree
	 */
	void exitOtherEndReason(PokemonTCGParser.OtherEndReasonContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#endSection}.
	 * @param ctx the parse tree
	 */
	void enterEndSection(PokemonTCGParser.EndSectionContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#endSection}.
	 * @param ctx the parse tree
	 */
	void exitEndSection(PokemonTCGParser.EndSectionContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#pokemonRef}.
	 * @param ctx the parse tree
	 */
	void enterPokemonRef(PokemonTCGParser.PokemonRefContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#pokemonRef}.
	 * @param ctx the parse tree
	 */
	void exitPokemonRef(PokemonTCGParser.PokemonRefContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#cardName}.
	 * @param ctx the parse tree
	 */
	void enterCardName(PokemonTCGParser.CardNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#cardName}.
	 * @param ctx the parse tree
	 */
	void exitCardName(PokemonTCGParser.CardNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#pokemonCard}.
	 * @param ctx the parse tree
	 */
	void enterPokemonCard(PokemonTCGParser.PokemonCardContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#pokemonCard}.
	 * @param ctx the parse tree
	 */
	void exitPokemonCard(PokemonTCGParser.PokemonCardContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#trainerCard}.
	 * @param ctx the parse tree
	 */
	void enterTrainerCard(PokemonTCGParser.TrainerCardContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#trainerCard}.
	 * @param ctx the parse tree
	 */
	void exitTrainerCard(PokemonTCGParser.TrainerCardContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#energyCard}.
	 * @param ctx the parse tree
	 */
	void enterEnergyCard(PokemonTCGParser.EnergyCardContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#energyCard}.
	 * @param ctx the parse tree
	 */
	void exitEnergyCard(PokemonTCGParser.EnergyCardContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#playerName}.
	 * @param ctx the parse tree
	 */
	void enterPlayerName(PokemonTCGParser.PlayerNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#playerName}.
	 * @param ctx the parse tree
	 */
	void exitPlayerName(PokemonTCGParser.PlayerNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#attackOrAbilityName}.
	 * @param ctx the parse tree
	 */
	void enterAttackOrAbilityName(PokemonTCGParser.AttackOrAbilityNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#attackOrAbilityName}.
	 * @param ctx the parse tree
	 */
	void exitAttackOrAbilityName(PokemonTCGParser.AttackOrAbilityNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link PokemonTCGParser#energyType}.
	 * @param ctx the parse tree
	 */
	void enterEnergyType(PokemonTCGParser.EnergyTypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link PokemonTCGParser#energyType}.
	 * @param ctx the parse tree
	 */
	void exitEnergyType(PokemonTCGParser.EnergyTypeContext ctx);
}