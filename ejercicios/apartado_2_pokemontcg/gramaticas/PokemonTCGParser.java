// Generated from PokemonTCG.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class PokemonTCGParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		CARD_BASIC_ENERGY=1, CARD_SPECIAL_ENERGY=2, CARD_POKEMON_EX=3, CARD_POKEMON_BASIC=4, 
		CARD_POKEMON_EVO=5, CARD_SUPPORTER=6, CARD_ITEM=7, CARD_TOOL=8, CARD_STADIUM=9, 
		T_SWITCH=10, T_SCRAMBLE_SWITCH=11, T_PRIME_CATCHER=12, T_BOSS_ORDERS=13, 
		SETUP=14, TURN=15, POKEMON_CHECKUP=16, ALL_PRIZE_CARDS_TAKEN=17, OPPONENT_TOOK_ALL_PRIZES=18, 
		KNOCKED_OUT_ALL=19, OPPONENT_CONCEDED=20, YOU_CONCEDED=21, KNOCKED_OUT_NO_BENCH=22, 
		DECK_OUT=23, NO_BENCHED_POKEMON=24, WINS=25, DREW=26, CARD=27, CARDS=28, 
		PRIZE=29, DAMAGE=30, MULLIGAN=31, MULLIGANS=32, DRAWN=33, ENERGY=34, A=35, 
		CHOSE=36, WON=37, DECIDED=38, PLAYED=39, ATTACHED=40, EVOLVED=41, RETREATED=42, 
		USED=43, TOOK=44, ADDED=45, DISCARDED=46, SHUFFLED=47, MOVED=48, PUT=49, 
		PLACED=50, HEALED=51, ACTIVATED=52, ENDED=53, SWITCHED=54, FOR=55, THE=56, 
		TO=57, ON=58, WAS=59, WERE=60, IS=61, NOW=62, IN=63, FROM=64, THEIR=65, 
		INTO=66, OF=67, BECAUSE=68, MORE_WORD=69, LESS=70, WITH=71, BECOME=72, 
		AT=73, LEAST=74, AND=75, THEM=76, IT=77, HEADS=78, TAILS=79, OPENING=80, 
		COIN=81, FLIP=82, TOSS=83, GO=84, FIRST=85, SECOND=86, HAND=87, KNOCKED=88, 
		OUT=89, DECK=90, COUNTERS=91, COUNTER=92, BOTTOM=93, ACTIVE=94, BENCH=95, 
		STADIUM=96, SPOT=97, POKEMON=98, POISONED=99, BURNED=100, ASLEEP=101, 
		CONFUSED=102, PARALYZED=103, NO=104, LONGER=105, TERA=106, EFFECT=107, 
		PREVENTED=108, SPECIAL=109, CONDITION=110, REVEALED=111, BASE=112, TOTAL=113, 
		ITEM=114, ATTACK_LABEL=115, SUPPORTER_LABEL=116, WEAKNESS=117, RESISTANCE=118, 
		ACTIVE_SPOT=119, STADIUM_SPOT=120, DAMAGE_BREAKDOWN=121, POKEMON_TOOL=122, 
		WEAKNESS_TO=123, RESISTANCE_TO=124, CARDS_REVEALED_FROM_MULLIGAN=125, 
		DIDNT_TAKE_ACTION_IN_TIME=126, GRASS=127, FIGHTING=128, DARKNESS=129, 
		PSYCHIC=130, METAL=131, FIRE=132, WATER=133, LIGHTNING=134, DASH=135, 
		BULLET=136, DOT=137, COMMA=138, COLON=139, EXCLAMATION=140, LPAREN=141, 
		RPAREN=142, APOSTROPHE_S=143, INT=144, ATTACK_WORD=145, ID=146, NL=147, 
		WS=148, BOM=149;
	public static final int
		RULE_gameLog = 0, RULE_setupSection = 1, RULE_setupLine = 2, RULE_coinFlipChoiceLine = 3, 
		RULE_coinFlipWinLine = 4, RULE_coinFlipDecisionLine = 5, RULE_drawInitialHandLine = 6, 
		RULE_mulliganLine = 7, RULE_mulliganRevealedHeader = 8, RULE_mulliganDrawLine = 9, 
		RULE_playCardLine = 10, RULE_turnSection = 11, RULE_turnHeader = 12, RULE_turnAction = 13, 
		RULE_drawAction = 14, RULE_playAction = 15, RULE_attachEnergyAction = 16, 
		RULE_evolveAction = 17, RULE_retreatAction = 18, RULE_switchAction = 19, 
		RULE_attackAction = 20, RULE_extraDamageClause = 21, RULE_abilityOrCardEffectAction = 22, 
		RULE_timeoutAction = 23, RULE_prizeAction = 24, RULE_koAction = 25, RULE_cardAddedHandAction = 26, 
		RULE_activeSpotUpdateAction = 27, RULE_discardAction = 28, RULE_damageCounterAction = 29, 
		RULE_healAction = 30, RULE_activateAction = 31, RULE_effectUsedAction = 32, 
		RULE_endTurnAction = 33, RULE_subLine = 34, RULE_subLineDraw = 35, RULE_subLineShuffleDeck = 36, 
		RULE_subLineShuffleHand = 37, RULE_subLineDiscard = 38, RULE_subLineAttach = 39, 
		RULE_subLineEvolve = 40, RULE_subLineSwitch = 41, RULE_subLineMoveCard = 42, 
		RULE_subLineDamageCounters = 43, RULE_subLinePrizeOperations = 44, RULE_subLineSpecialCondition = 45, 
		RULE_specialCondition = 46, RULE_subLineDamage = 47, RULE_subLineDamagePrevented = 48, 
		RULE_subLineDamageBreakdownHeader = 49, RULE_damageBreakdownItem = 50, 
		RULE_cardBulletLine = 51, RULE_choiceSubLine = 52, RULE_cardList = 53, 
		RULE_checkupSection = 54, RULE_otherEndReason = 55, RULE_endSection = 56, 
		RULE_pokemonRef = 57, RULE_cardName = 58, RULE_pokemonCard = 59, RULE_trainerCard = 60, 
		RULE_energyCard = 61, RULE_playerName = 62, RULE_attackOrAbilityName = 63, 
		RULE_energyType = 64;
	private static String[] makeRuleNames() {
		return new String[] {
			"gameLog", "setupSection", "setupLine", "coinFlipChoiceLine", "coinFlipWinLine", 
			"coinFlipDecisionLine", "drawInitialHandLine", "mulliganLine", "mulliganRevealedHeader", 
			"mulliganDrawLine", "playCardLine", "turnSection", "turnHeader", "turnAction", 
			"drawAction", "playAction", "attachEnergyAction", "evolveAction", "retreatAction", 
			"switchAction", "attackAction", "extraDamageClause", "abilityOrCardEffectAction", 
			"timeoutAction", "prizeAction", "koAction", "cardAddedHandAction", "activeSpotUpdateAction", 
			"discardAction", "damageCounterAction", "healAction", "activateAction", 
			"effectUsedAction", "endTurnAction", "subLine", "subLineDraw", "subLineShuffleDeck", 
			"subLineShuffleHand", "subLineDiscard", "subLineAttach", "subLineEvolve", 
			"subLineSwitch", "subLineMoveCard", "subLineDamageCounters", "subLinePrizeOperations", 
			"subLineSpecialCondition", "specialCondition", "subLineDamage", "subLineDamagePrevented", 
			"subLineDamageBreakdownHeader", "damageBreakdownItem", "cardBulletLine", 
			"choiceSubLine", "cardList", "checkupSection", "otherEndReason", "endSection", 
			"pokemonRef", "cardName", "pokemonCard", "trainerCard", "energyCard", 
			"playerName", "attackOrAbilityName", "energyType"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, null, null, null, null, null, null, null, "'Switch'", 
			"'Scramble Switch'", "'Prime Catcher'", null, "'Setup'", null, null, 
			"'All Prize cards taken.'", "'Opponent took all of their Prize cards.'", 
			null, "'Opponent conceded.'", "'You conceded.'", null, "'Your deck ran out of cards.'", 
			null, "'wins'", null, null, null, null, null, null, null, null, null, 
			null, "'chose'", "'won'", "'decided'", "'played'", "'attached'", "'evolved'", 
			"'retreated'", "'used'", "'took'", "'added'", "'discarded'", "'shuffled'", 
			"'moved'", "'put'", "'placed'", "'healed'", "'activated'", "'ended'", 
			"'switched'", "'for'", null, "'to'", "'on'", "'was'", "'were'", "'is'", 
			"'now'", "'in'", "'from'", "'their'", "'into'", "'of'", "'because'", 
			"'more'", "'less'", "'with'", "'become'", "'at'", "'least'", "'and'", 
			"'them'", "'it'", "'heads'", "'tails'", "'opening'", "'coin'", "'flip'", 
			"'toss'", "'go'", "'first'", "'second'", "'hand'", "'Knocked'", "'Out'", 
			"'deck'", "'counters'", "'counter'", "'bottom'", "'Active'", "'Bench'", 
			"'Stadium'", "'Spot'", null, "'Poisoned'", "'Burned'", "'Asleep'", "'Confused'", 
			"'Paralyzed'", "'no'", "'longer'", "'Tera'", "'effect'", "'prevented'", 
			"'Special'", "'Condition'", "'revealed'", "'Base'", "'Total'", "'Item'", 
			"'Attack'", "'Supporter'", "'Weakness'", "'Resistance'", "'Active Spot'", 
			"'Stadium spot'", "'Damage breakdown'", null, "'Weakness to'", "'Resistance to'", 
			"'Cards revealed from Mulligan'", null, "'Grass'", "'Fighting'", "'Darkness'", 
			"'Psychic'", "'Metal'", "'Fire'", "'Water'", "'Lightning'", "'-'", null, 
			"'.'", "','", "':'", "'!'", "'('", "')'", null, null, null, null, null, 
			null, "'\\uFEFF'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "CARD_BASIC_ENERGY", "CARD_SPECIAL_ENERGY", "CARD_POKEMON_EX", 
			"CARD_POKEMON_BASIC", "CARD_POKEMON_EVO", "CARD_SUPPORTER", "CARD_ITEM", 
			"CARD_TOOL", "CARD_STADIUM", "T_SWITCH", "T_SCRAMBLE_SWITCH", "T_PRIME_CATCHER", 
			"T_BOSS_ORDERS", "SETUP", "TURN", "POKEMON_CHECKUP", "ALL_PRIZE_CARDS_TAKEN", 
			"OPPONENT_TOOK_ALL_PRIZES", "KNOCKED_OUT_ALL", "OPPONENT_CONCEDED", "YOU_CONCEDED", 
			"KNOCKED_OUT_NO_BENCH", "DECK_OUT", "NO_BENCHED_POKEMON", "WINS", "DREW", 
			"CARD", "CARDS", "PRIZE", "DAMAGE", "MULLIGAN", "MULLIGANS", "DRAWN", 
			"ENERGY", "A", "CHOSE", "WON", "DECIDED", "PLAYED", "ATTACHED", "EVOLVED", 
			"RETREATED", "USED", "TOOK", "ADDED", "DISCARDED", "SHUFFLED", "MOVED", 
			"PUT", "PLACED", "HEALED", "ACTIVATED", "ENDED", "SWITCHED", "FOR", "THE", 
			"TO", "ON", "WAS", "WERE", "IS", "NOW", "IN", "FROM", "THEIR", "INTO", 
			"OF", "BECAUSE", "MORE_WORD", "LESS", "WITH", "BECOME", "AT", "LEAST", 
			"AND", "THEM", "IT", "HEADS", "TAILS", "OPENING", "COIN", "FLIP", "TOSS", 
			"GO", "FIRST", "SECOND", "HAND", "KNOCKED", "OUT", "DECK", "COUNTERS", 
			"COUNTER", "BOTTOM", "ACTIVE", "BENCH", "STADIUM", "SPOT", "POKEMON", 
			"POISONED", "BURNED", "ASLEEP", "CONFUSED", "PARALYZED", "NO", "LONGER", 
			"TERA", "EFFECT", "PREVENTED", "SPECIAL", "CONDITION", "REVEALED", "BASE", 
			"TOTAL", "ITEM", "ATTACK_LABEL", "SUPPORTER_LABEL", "WEAKNESS", "RESISTANCE", 
			"ACTIVE_SPOT", "STADIUM_SPOT", "DAMAGE_BREAKDOWN", "POKEMON_TOOL", "WEAKNESS_TO", 
			"RESISTANCE_TO", "CARDS_REVEALED_FROM_MULLIGAN", "DIDNT_TAKE_ACTION_IN_TIME", 
			"GRASS", "FIGHTING", "DARKNESS", "PSYCHIC", "METAL", "FIRE", "WATER", 
			"LIGHTNING", "DASH", "BULLET", "DOT", "COMMA", "COLON", "EXCLAMATION", 
			"LPAREN", "RPAREN", "APOSTROPHE_S", "INT", "ATTACK_WORD", "ID", "NL", 
			"WS", "BOM"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "PokemonTCG.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public PokemonTCGParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class GameLogContext extends ParserRuleContext {
		public SetupSectionContext setupSection() {
			return getRuleContext(SetupSectionContext.class,0);
		}
		public TerminalNode EOF() { return getToken(PokemonTCGParser.EOF, 0); }
		public List<TurnSectionContext> turnSection() {
			return getRuleContexts(TurnSectionContext.class);
		}
		public TurnSectionContext turnSection(int i) {
			return getRuleContext(TurnSectionContext.class,i);
		}
		public EndSectionContext endSection() {
			return getRuleContext(EndSectionContext.class,0);
		}
		public GameLogContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_gameLog; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterGameLog(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitGameLog(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitGameLog(this);
			else return visitor.visitChildren(this);
		}
	}

	public final GameLogContext gameLog() throws RecognitionException {
		GameLogContext _localctx = new GameLogContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_gameLog);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(130);
			setupSection();
			setState(132); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(131);
					turnSection();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(134); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,0,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			setState(137);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & -33554434L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & -1L) != 0) || ((((_la - 128)) & ~0x3f) == 0 && ((1L << (_la - 128)) & 3670015L) != 0)) {
				{
				setState(136);
				endSection();
				}
			}

			setState(139);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetupSectionContext extends ParserRuleContext {
		public TerminalNode SETUP() { return getToken(PokemonTCGParser.SETUP, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public List<SetupLineContext> setupLine() {
			return getRuleContexts(SetupLineContext.class);
		}
		public SetupLineContext setupLine(int i) {
			return getRuleContext(SetupLineContext.class,i);
		}
		public SetupSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setupSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSetupSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSetupSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSetupSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SetupSectionContext setupSection() throws RecognitionException {
		SetupSectionContext _localctx = new SetupSectionContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_setupSection);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(141);
			match(SETUP);
			setState(142);
			match(NL);
			setState(144); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(143);
					setupLine();
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(146); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SetupLineContext extends ParserRuleContext {
		public CoinFlipChoiceLineContext coinFlipChoiceLine() {
			return getRuleContext(CoinFlipChoiceLineContext.class,0);
		}
		public CoinFlipWinLineContext coinFlipWinLine() {
			return getRuleContext(CoinFlipWinLineContext.class,0);
		}
		public CoinFlipDecisionLineContext coinFlipDecisionLine() {
			return getRuleContext(CoinFlipDecisionLineContext.class,0);
		}
		public DrawInitialHandLineContext drawInitialHandLine() {
			return getRuleContext(DrawInitialHandLineContext.class,0);
		}
		public MulliganLineContext mulliganLine() {
			return getRuleContext(MulliganLineContext.class,0);
		}
		public MulliganRevealedHeaderContext mulliganRevealedHeader() {
			return getRuleContext(MulliganRevealedHeaderContext.class,0);
		}
		public MulliganDrawLineContext mulliganDrawLine() {
			return getRuleContext(MulliganDrawLineContext.class,0);
		}
		public SubLineDrawContext subLineDraw() {
			return getRuleContext(SubLineDrawContext.class,0);
		}
		public CardBulletLineContext cardBulletLine() {
			return getRuleContext(CardBulletLineContext.class,0);
		}
		public PlayCardLineContext playCardLine() {
			return getRuleContext(PlayCardLineContext.class,0);
		}
		public SetupLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_setupLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSetupLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSetupLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSetupLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SetupLineContext setupLine() throws RecognitionException {
		SetupLineContext _localctx = new SetupLineContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_setupLine);
		try {
			setState(158);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(148);
				coinFlipChoiceLine();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(149);
				coinFlipWinLine();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(150);
				coinFlipDecisionLine();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(151);
				drawInitialHandLine();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(152);
				mulliganLine();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(153);
				mulliganRevealedHeader();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(154);
				mulliganDrawLine();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(155);
				subLineDraw();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(156);
				cardBulletLine();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(157);
				playCardLine();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CoinFlipChoiceLineContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode CHOSE() { return getToken(PokemonTCGParser.CHOSE, 0); }
		public TerminalNode FOR() { return getToken(PokemonTCGParser.FOR, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode OPENING() { return getToken(PokemonTCGParser.OPENING, 0); }
		public TerminalNode COIN() { return getToken(PokemonTCGParser.COIN, 0); }
		public TerminalNode FLIP() { return getToken(PokemonTCGParser.FLIP, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode HEADS() { return getToken(PokemonTCGParser.HEADS, 0); }
		public TerminalNode TAILS() { return getToken(PokemonTCGParser.TAILS, 0); }
		public CoinFlipChoiceLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_coinFlipChoiceLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCoinFlipChoiceLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCoinFlipChoiceLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCoinFlipChoiceLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CoinFlipChoiceLineContext coinFlipChoiceLine() throws RecognitionException {
		CoinFlipChoiceLineContext _localctx = new CoinFlipChoiceLineContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_coinFlipChoiceLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(160);
			playerName();
			setState(161);
			match(CHOSE);
			setState(162);
			_la = _input.LA(1);
			if ( !(_la==HEADS || _la==TAILS) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(163);
			match(FOR);
			setState(164);
			match(THE);
			setState(165);
			match(OPENING);
			setState(166);
			match(COIN);
			setState(167);
			match(FLIP);
			setState(168);
			match(DOT);
			setState(169);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CoinFlipWinLineContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode WON() { return getToken(PokemonTCGParser.WON, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode COIN() { return getToken(PokemonTCGParser.COIN, 0); }
		public TerminalNode TOSS() { return getToken(PokemonTCGParser.TOSS, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public CoinFlipWinLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_coinFlipWinLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCoinFlipWinLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCoinFlipWinLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCoinFlipWinLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CoinFlipWinLineContext coinFlipWinLine() throws RecognitionException {
		CoinFlipWinLineContext _localctx = new CoinFlipWinLineContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_coinFlipWinLine);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(171);
			playerName();
			setState(172);
			match(WON);
			setState(173);
			match(THE);
			setState(174);
			match(COIN);
			setState(175);
			match(TOSS);
			setState(176);
			match(DOT);
			setState(177);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CoinFlipDecisionLineContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode DECIDED() { return getToken(PokemonTCGParser.DECIDED, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode GO() { return getToken(PokemonTCGParser.GO, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode FIRST() { return getToken(PokemonTCGParser.FIRST, 0); }
		public TerminalNode SECOND() { return getToken(PokemonTCGParser.SECOND, 0); }
		public CoinFlipDecisionLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_coinFlipDecisionLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCoinFlipDecisionLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCoinFlipDecisionLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCoinFlipDecisionLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CoinFlipDecisionLineContext coinFlipDecisionLine() throws RecognitionException {
		CoinFlipDecisionLineContext _localctx = new CoinFlipDecisionLineContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_coinFlipDecisionLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(179);
			playerName();
			setState(180);
			match(DECIDED);
			setState(181);
			match(TO);
			setState(182);
			match(GO);
			setState(183);
			_la = _input.LA(1);
			if ( !(_la==FIRST || _la==SECOND) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(184);
			match(DOT);
			setState(185);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DrawInitialHandLineContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode DREW() { return getToken(PokemonTCGParser.DREW, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public TerminalNode FOR() { return getToken(PokemonTCGParser.FOR, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode OPENING() { return getToken(PokemonTCGParser.OPENING, 0); }
		public TerminalNode HAND() { return getToken(PokemonTCGParser.HAND, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public DrawInitialHandLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drawInitialHandLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterDrawInitialHandLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitDrawInitialHandLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitDrawInitialHandLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DrawInitialHandLineContext drawInitialHandLine() throws RecognitionException {
		DrawInitialHandLineContext _localctx = new DrawInitialHandLineContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_drawInitialHandLine);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(187);
			playerName();
			setState(188);
			match(DREW);
			setState(189);
			match(INT);
			setState(190);
			match(CARDS);
			setState(191);
			match(FOR);
			setState(192);
			match(THE);
			setState(193);
			match(OPENING);
			setState(194);
			match(HAND);
			setState(195);
			match(DOT);
			setState(196);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MulliganLineContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode TOOK() { return getToken(PokemonTCGParser.TOOK, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode A() { return getToken(PokemonTCGParser.A, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode MULLIGAN() { return getToken(PokemonTCGParser.MULLIGAN, 0); }
		public TerminalNode MULLIGANS() { return getToken(PokemonTCGParser.MULLIGANS, 0); }
		public MulliganLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mulliganLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterMulliganLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitMulliganLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitMulliganLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MulliganLineContext mulliganLine() throws RecognitionException {
		MulliganLineContext _localctx = new MulliganLineContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_mulliganLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(198);
			playerName();
			setState(199);
			match(TOOK);
			setState(200);
			_la = _input.LA(1);
			if ( !(_la==A || _la==INT) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(201);
			_la = _input.LA(1);
			if ( !(_la==MULLIGAN || _la==MULLIGANS) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(202);
			match(DOT);
			setState(203);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MulliganRevealedHeaderContext extends ParserRuleContext {
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public TerminalNode CARDS_REVEALED_FROM_MULLIGAN() { return getToken(PokemonTCGParser.CARDS_REVEALED_FROM_MULLIGAN, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public MulliganRevealedHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mulliganRevealedHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterMulliganRevealedHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitMulliganRevealedHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitMulliganRevealedHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MulliganRevealedHeaderContext mulliganRevealedHeader() throws RecognitionException {
		MulliganRevealedHeaderContext _localctx = new MulliganRevealedHeaderContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_mulliganRevealedHeader);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(205);
			match(DASH);
			setState(206);
			match(CARDS_REVEALED_FROM_MULLIGAN);
			setState(207);
			match(INT);
			setState(208);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MulliganDrawLineContext extends ParserRuleContext {
		public List<PlayerNameContext> playerName() {
			return getRuleContexts(PlayerNameContext.class);
		}
		public PlayerNameContext playerName(int i) {
			return getRuleContext(PlayerNameContext.class,i);
		}
		public TerminalNode DREW() { return getToken(PokemonTCGParser.DREW, 0); }
		public List<TerminalNode> INT() { return getTokens(PokemonTCGParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(PokemonTCGParser.INT, i);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode CARD() { return getToken(PokemonTCGParser.CARD, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public TerminalNode MORE_WORD() { return getToken(PokemonTCGParser.MORE_WORD, 0); }
		public TerminalNode BECAUSE() { return getToken(PokemonTCGParser.BECAUSE, 0); }
		public TerminalNode TOOK() { return getToken(PokemonTCGParser.TOOK, 0); }
		public TerminalNode AT() { return getToken(PokemonTCGParser.AT, 0); }
		public TerminalNode LEAST() { return getToken(PokemonTCGParser.LEAST, 0); }
		public TerminalNode MULLIGAN() { return getToken(PokemonTCGParser.MULLIGAN, 0); }
		public MulliganDrawLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_mulliganDrawLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterMulliganDrawLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitMulliganDrawLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitMulliganDrawLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MulliganDrawLineContext mulliganDrawLine() throws RecognitionException {
		MulliganDrawLineContext _localctx = new MulliganDrawLineContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_mulliganDrawLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(210);
			playerName();
			setState(211);
			match(DREW);
			setState(212);
			match(INT);
			setState(214);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MORE_WORD) {
				{
				setState(213);
				match(MORE_WORD);
				}
			}

			setState(216);
			_la = _input.LA(1);
			if ( !(_la==CARD || _la==CARDS) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(225);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==BECAUSE) {
				{
				setState(217);
				match(BECAUSE);
				setState(218);
				playerName();
				setState(219);
				match(TOOK);
				setState(220);
				match(AT);
				setState(221);
				match(LEAST);
				setState(222);
				match(INT);
				setState(223);
				match(MULLIGAN);
				}
			}

			setState(227);
			match(DOT);
			setState(228);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PlayCardLineContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode PLAYED() { return getToken(PokemonTCGParser.PLAYED, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public TerminalNode ACTIVE_SPOT() { return getToken(PokemonTCGParser.ACTIVE_SPOT, 0); }
		public TerminalNode STADIUM_SPOT() { return getToken(PokemonTCGParser.STADIUM_SPOT, 0); }
		public PlayCardLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_playCardLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterPlayCardLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitPlayCardLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitPlayCardLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PlayCardLineContext playCardLine() throws RecognitionException {
		PlayCardLineContext _localctx = new PlayCardLineContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_playCardLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(230);
			playerName();
			setState(231);
			match(PLAYED);
			setState(232);
			cardName();
			setState(236);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==TO) {
				{
				setState(233);
				match(TO);
				setState(234);
				match(THE);
				setState(235);
				_la = _input.LA(1);
				if ( !(((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 50331649L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
			}

			setState(238);
			match(DOT);
			setState(239);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TurnSectionContext extends ParserRuleContext {
		public TurnHeaderContext turnHeader() {
			return getRuleContext(TurnHeaderContext.class,0);
		}
		public List<TurnActionContext> turnAction() {
			return getRuleContexts(TurnActionContext.class);
		}
		public TurnActionContext turnAction(int i) {
			return getRuleContext(TurnActionContext.class,i);
		}
		public List<CheckupSectionContext> checkupSection() {
			return getRuleContexts(CheckupSectionContext.class);
		}
		public CheckupSectionContext checkupSection(int i) {
			return getRuleContext(CheckupSectionContext.class,i);
		}
		public TurnSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_turnSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterTurnSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitTurnSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitTurnSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TurnSectionContext turnSection() throws RecognitionException {
		TurnSectionContext _localctx = new TurnSectionContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_turnSection);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(241);
			turnHeader();
			setState(246);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(244);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case CARD_BASIC_ENERGY:
					case CARD_SPECIAL_ENERGY:
					case CARD_POKEMON_EX:
					case CARD_POKEMON_BASIC:
					case CARD_POKEMON_EVO:
					case CARD_SUPPORTER:
					case CARD_ITEM:
					case CARD_TOOL:
					case CARD_STADIUM:
					case T_SWITCH:
					case T_SCRAMBLE_SWITCH:
					case T_PRIME_CATCHER:
					case T_BOSS_ORDERS:
					case DAMAGE:
					case A:
					case BASE:
					case TOTAL:
					case DAMAGE_BREAKDOWN:
					case WEAKNESS_TO:
					case RESISTANCE_TO:
					case DASH:
					case BULLET:
					case LPAREN:
					case INT:
					case ID:
						{
						setState(242);
						turnAction();
						}
						break;
					case POKEMON_CHECKUP:
						{
						setState(243);
						checkupSection();
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					} 
				}
				setState(248);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,8,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TurnHeaderContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode APOSTROPHE_S() { return getToken(PokemonTCGParser.APOSTROPHE_S, 0); }
		public TerminalNode TURN() { return getToken(PokemonTCGParser.TURN, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TurnHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_turnHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterTurnHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitTurnHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitTurnHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TurnHeaderContext turnHeader() throws RecognitionException {
		TurnHeaderContext _localctx = new TurnHeaderContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_turnHeader);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(249);
			playerName();
			setState(250);
			match(APOSTROPHE_S);
			setState(251);
			match(TURN);
			setState(252);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TurnActionContext extends ParserRuleContext {
		public DrawActionContext drawAction() {
			return getRuleContext(DrawActionContext.class,0);
		}
		public PlayActionContext playAction() {
			return getRuleContext(PlayActionContext.class,0);
		}
		public AttachEnergyActionContext attachEnergyAction() {
			return getRuleContext(AttachEnergyActionContext.class,0);
		}
		public EvolveActionContext evolveAction() {
			return getRuleContext(EvolveActionContext.class,0);
		}
		public RetreatActionContext retreatAction() {
			return getRuleContext(RetreatActionContext.class,0);
		}
		public SwitchActionContext switchAction() {
			return getRuleContext(SwitchActionContext.class,0);
		}
		public AttackActionContext attackAction() {
			return getRuleContext(AttackActionContext.class,0);
		}
		public AbilityOrCardEffectActionContext abilityOrCardEffectAction() {
			return getRuleContext(AbilityOrCardEffectActionContext.class,0);
		}
		public TimeoutActionContext timeoutAction() {
			return getRuleContext(TimeoutActionContext.class,0);
		}
		public PrizeActionContext prizeAction() {
			return getRuleContext(PrizeActionContext.class,0);
		}
		public KoActionContext koAction() {
			return getRuleContext(KoActionContext.class,0);
		}
		public CardAddedHandActionContext cardAddedHandAction() {
			return getRuleContext(CardAddedHandActionContext.class,0);
		}
		public ActiveSpotUpdateActionContext activeSpotUpdateAction() {
			return getRuleContext(ActiveSpotUpdateActionContext.class,0);
		}
		public DiscardActionContext discardAction() {
			return getRuleContext(DiscardActionContext.class,0);
		}
		public DamageCounterActionContext damageCounterAction() {
			return getRuleContext(DamageCounterActionContext.class,0);
		}
		public HealActionContext healAction() {
			return getRuleContext(HealActionContext.class,0);
		}
		public ActivateActionContext activateAction() {
			return getRuleContext(ActivateActionContext.class,0);
		}
		public EffectUsedActionContext effectUsedAction() {
			return getRuleContext(EffectUsedActionContext.class,0);
		}
		public ChoiceSubLineContext choiceSubLine() {
			return getRuleContext(ChoiceSubLineContext.class,0);
		}
		public EndTurnActionContext endTurnAction() {
			return getRuleContext(EndTurnActionContext.class,0);
		}
		public SubLineContext subLine() {
			return getRuleContext(SubLineContext.class,0);
		}
		public TurnActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_turnAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterTurnAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitTurnAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitTurnAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TurnActionContext turnAction() throws RecognitionException {
		TurnActionContext _localctx = new TurnActionContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_turnAction);
		try {
			setState(275);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(254);
				drawAction();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(255);
				playAction();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(256);
				attachEnergyAction();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(257);
				evolveAction();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(258);
				retreatAction();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(259);
				switchAction();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(260);
				attackAction();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(261);
				abilityOrCardEffectAction();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(262);
				timeoutAction();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(263);
				prizeAction();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(264);
				koAction();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(265);
				cardAddedHandAction();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(266);
				activeSpotUpdateAction();
				}
				break;
			case 14:
				enterOuterAlt(_localctx, 14);
				{
				setState(267);
				discardAction();
				}
				break;
			case 15:
				enterOuterAlt(_localctx, 15);
				{
				setState(268);
				damageCounterAction();
				}
				break;
			case 16:
				enterOuterAlt(_localctx, 16);
				{
				setState(269);
				healAction();
				}
				break;
			case 17:
				enterOuterAlt(_localctx, 17);
				{
				setState(270);
				activateAction();
				}
				break;
			case 18:
				enterOuterAlt(_localctx, 18);
				{
				setState(271);
				effectUsedAction();
				}
				break;
			case 19:
				enterOuterAlt(_localctx, 19);
				{
				setState(272);
				choiceSubLine();
				}
				break;
			case 20:
				enterOuterAlt(_localctx, 20);
				{
				setState(273);
				endTurnAction();
				}
				break;
			case 21:
				enterOuterAlt(_localctx, 21);
				{
				setState(274);
				subLine();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DrawActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode DREW() { return getToken(PokemonTCGParser.DREW, 0); }
		public TerminalNode A() { return getToken(PokemonTCGParser.A, 0); }
		public TerminalNode CARD() { return getToken(PokemonTCGParser.CARD, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public DrawActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_drawAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterDrawAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitDrawAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitDrawAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DrawActionContext drawAction() throws RecognitionException {
		DrawActionContext _localctx = new DrawActionContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_drawAction);
		try {
			setState(297);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(277);
				playerName();
				setState(278);
				match(DREW);
				setState(279);
				match(A);
				setState(280);
				match(CARD);
				setState(281);
				match(DOT);
				setState(282);
				match(NL);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(284);
				playerName();
				setState(285);
				match(DREW);
				setState(286);
				match(INT);
				setState(287);
				match(CARDS);
				setState(288);
				match(DOT);
				setState(289);
				match(NL);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(291);
				playerName();
				setState(292);
				match(DREW);
				setState(293);
				cardName();
				setState(294);
				match(DOT);
				setState(295);
				match(NL);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PlayActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode PLAYED() { return getToken(PokemonTCGParser.PLAYED, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public TerminalNode ACTIVE_SPOT() { return getToken(PokemonTCGParser.ACTIVE_SPOT, 0); }
		public TerminalNode STADIUM_SPOT() { return getToken(PokemonTCGParser.STADIUM_SPOT, 0); }
		public PlayActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_playAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterPlayAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitPlayAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitPlayAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PlayActionContext playAction() throws RecognitionException {
		PlayActionContext _localctx = new PlayActionContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_playAction);
		int _la;
		try {
			setState(316);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(299);
				playerName();
				setState(300);
				match(PLAYED);
				setState(301);
				cardName();
				setState(305);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==TO) {
					{
					setState(302);
					match(TO);
					setState(303);
					match(THE);
					setState(304);
					_la = _input.LA(1);
					if ( !(((((_la - 95)) & ~0x3f) == 0 && ((1L << (_la - 95)) & 50331649L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
				}

				setState(307);
				match(DOT);
				setState(308);
				match(NL);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(310);
				playerName();
				setState(311);
				match(PLAYED);
				setState(312);
				cardName();
				setState(313);
				match(DOT);
				setState(314);
				match(NL);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttachEnergyActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode ATTACHED() { return getToken(PokemonTCGParser.ATTACHED, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode IN() { return getToken(PokemonTCGParser.IN, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode ACTIVE_SPOT() { return getToken(PokemonTCGParser.ACTIVE_SPOT, 0); }
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public AttachEnergyActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attachEnergyAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterAttachEnergyAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitAttachEnergyAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitAttachEnergyAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttachEnergyActionContext attachEnergyAction() throws RecognitionException {
		AttachEnergyActionContext _localctx = new AttachEnergyActionContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_attachEnergyAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(318);
			playerName();
			setState(319);
			match(ATTACHED);
			setState(320);
			cardName();
			setState(321);
			match(TO);
			setState(322);
			pokemonRef();
			setState(329);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IN:
				{
				setState(323);
				match(IN);
				setState(324);
				match(THE);
				setState(325);
				match(ACTIVE_SPOT);
				}
				break;
			case ON:
				{
				setState(326);
				match(ON);
				setState(327);
				match(THE);
				setState(328);
				match(BENCH);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(331);
			match(DOT);
			setState(332);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EvolveActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode EVOLVED() { return getToken(PokemonTCGParser.EVOLVED, 0); }
		public List<CardNameContext> cardName() {
			return getRuleContexts(CardNameContext.class);
		}
		public CardNameContext cardName(int i) {
			return getRuleContext(CardNameContext.class,i);
		}
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode IN() { return getToken(PokemonTCGParser.IN, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode ACTIVE_SPOT() { return getToken(PokemonTCGParser.ACTIVE_SPOT, 0); }
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public EvolveActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_evolveAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterEvolveAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitEvolveAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitEvolveAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EvolveActionContext evolveAction() throws RecognitionException {
		EvolveActionContext _localctx = new EvolveActionContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_evolveAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(334);
			playerName();
			setState(335);
			match(EVOLVED);
			setState(336);
			cardName();
			setState(337);
			match(TO);
			setState(338);
			cardName();
			setState(345);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IN:
				{
				setState(339);
				match(IN);
				setState(340);
				match(THE);
				setState(341);
				match(ACTIVE_SPOT);
				}
				break;
			case ON:
				{
				setState(342);
				match(ON);
				setState(343);
				match(THE);
				setState(344);
				match(BENCH);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(347);
			match(DOT);
			setState(348);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RetreatActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode RETREATED() { return getToken(PokemonTCGParser.RETREATED, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public RetreatActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_retreatAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterRetreatAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitRetreatAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitRetreatAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RetreatActionContext retreatAction() throws RecognitionException {
		RetreatActionContext _localctx = new RetreatActionContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_retreatAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(350);
			playerName();
			setState(351);
			match(RETREATED);
			setState(352);
			cardName();
			setState(353);
			match(TO);
			setState(354);
			match(THE);
			setState(355);
			match(BENCH);
			setState(356);
			match(DOT);
			setState(357);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode PLAYED() { return getToken(PokemonTCGParser.PLAYED, 0); }
		public TerminalNode T_SWITCH() { return getToken(PokemonTCGParser.T_SWITCH, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode T_SCRAMBLE_SWITCH() { return getToken(PokemonTCGParser.T_SCRAMBLE_SWITCH, 0); }
		public TerminalNode T_PRIME_CATCHER() { return getToken(PokemonTCGParser.T_PRIME_CATCHER, 0); }
		public TerminalNode T_BOSS_ORDERS() { return getToken(PokemonTCGParser.T_BOSS_ORDERS, 0); }
		public SwitchActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSwitchAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSwitchAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSwitchAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchActionContext switchAction() throws RecognitionException {
		SwitchActionContext _localctx = new SwitchActionContext(_ctx, getState());
		enterRule(_localctx, 38, RULE_switchAction);
		try {
			setState(383);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,15,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(359);
				playerName();
				setState(360);
				match(PLAYED);
				setState(361);
				match(T_SWITCH);
				setState(362);
				match(DOT);
				setState(363);
				match(NL);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(365);
				playerName();
				setState(366);
				match(PLAYED);
				setState(367);
				match(T_SCRAMBLE_SWITCH);
				setState(368);
				match(DOT);
				setState(369);
				match(NL);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(371);
				playerName();
				setState(372);
				match(PLAYED);
				setState(373);
				match(T_PRIME_CATCHER);
				setState(374);
				match(DOT);
				setState(375);
				match(NL);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(377);
				playerName();
				setState(378);
				match(PLAYED);
				setState(379);
				match(T_BOSS_ORDERS);
				setState(380);
				match(DOT);
				setState(381);
				match(NL);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttackActionContext extends ParserRuleContext {
		public List<PokemonRefContext> pokemonRef() {
			return getRuleContexts(PokemonRefContext.class);
		}
		public PokemonRefContext pokemonRef(int i) {
			return getRuleContext(PokemonRefContext.class,i);
		}
		public TerminalNode USED() { return getToken(PokemonTCGParser.USED, 0); }
		public AttackOrAbilityNameContext attackOrAbilityName() {
			return getRuleContext(AttackOrAbilityNameContext.class,0);
		}
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public TerminalNode FOR() { return getToken(PokemonTCGParser.FOR, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode DAMAGE() { return getToken(PokemonTCGParser.DAMAGE, 0); }
		public List<TerminalNode> DOT() { return getTokens(PokemonTCGParser.DOT); }
		public TerminalNode DOT(int i) {
			return getToken(PokemonTCGParser.DOT, i);
		}
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public List<ExtraDamageClauseContext> extraDamageClause() {
			return getRuleContexts(ExtraDamageClauseContext.class);
		}
		public ExtraDamageClauseContext extraDamageClause(int i) {
			return getRuleContext(ExtraDamageClauseContext.class,i);
		}
		public AttackActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attackAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterAttackAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitAttackAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitAttackAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttackActionContext attackAction() throws RecognitionException {
		AttackActionContext _localctx = new AttackActionContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_attackAction);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(385);
			pokemonRef();
			setState(386);
			match(USED);
			setState(387);
			attackOrAbilityName();
			setState(388);
			match(ON);
			setState(389);
			pokemonRef();
			setState(390);
			match(FOR);
			setState(391);
			match(INT);
			setState(392);
			match(DAMAGE);
			setState(397);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(393);
					match(DOT);
					setState(394);
					extraDamageClause();
					}
					} 
				}
				setState(399);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,16,_ctx);
			}
			setState(400);
			match(DOT);
			setState(401);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExtraDamageClauseContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode TOOK() { return getToken(PokemonTCGParser.TOOK, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode DAMAGE() { return getToken(PokemonTCGParser.DAMAGE, 0); }
		public TerminalNode BECAUSE() { return getToken(PokemonTCGParser.BECAUSE, 0); }
		public TerminalNode OF() { return getToken(PokemonTCGParser.OF, 0); }
		public EnergyTypeContext energyType() {
			return getRuleContext(EnergyTypeContext.class,0);
		}
		public TerminalNode MORE_WORD() { return getToken(PokemonTCGParser.MORE_WORD, 0); }
		public TerminalNode LESS() { return getToken(PokemonTCGParser.LESS, 0); }
		public TerminalNode WEAKNESS_TO() { return getToken(PokemonTCGParser.WEAKNESS_TO, 0); }
		public TerminalNode RESISTANCE_TO() { return getToken(PokemonTCGParser.RESISTANCE_TO, 0); }
		public TerminalNode WEAKNESS() { return getToken(PokemonTCGParser.WEAKNESS, 0); }
		public TerminalNode RESISTANCE() { return getToken(PokemonTCGParser.RESISTANCE, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public ExtraDamageClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_extraDamageClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterExtraDamageClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitExtraDamageClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitExtraDamageClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExtraDamageClauseContext extraDamageClause() throws RecognitionException {
		ExtraDamageClauseContext _localctx = new ExtraDamageClauseContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_extraDamageClause);
		int _la;
		try {
			setState(430);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,19,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(403);
				pokemonRef();
				setState(404);
				match(TOOK);
				setState(406);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(405);
					match(DASH);
					}
				}

				setState(408);
				match(INT);
				setState(409);
				_la = _input.LA(1);
				if ( !(_la==MORE_WORD || _la==LESS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(410);
				match(DAMAGE);
				setState(411);
				match(BECAUSE);
				setState(412);
				match(OF);
				setState(413);
				_la = _input.LA(1);
				if ( !(_la==WEAKNESS_TO || _la==RESISTANCE_TO) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(414);
				energyType();
				setState(415);
				_la = _input.LA(1);
				if ( !(_la==WEAKNESS || _la==RESISTANCE) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(417);
				pokemonRef();
				setState(418);
				match(TOOK);
				setState(420);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(419);
					match(DASH);
					}
				}

				setState(422);
				match(INT);
				setState(423);
				_la = _input.LA(1);
				if ( !(_la==MORE_WORD || _la==LESS) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(424);
				match(DAMAGE);
				setState(425);
				match(BECAUSE);
				setState(426);
				match(OF);
				setState(427);
				energyType();
				setState(428);
				_la = _input.LA(1);
				if ( !(_la==WEAKNESS || _la==RESISTANCE) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AbilityOrCardEffectActionContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode USED() { return getToken(PokemonTCGParser.USED, 0); }
		public AttackOrAbilityNameContext attackOrAbilityName() {
			return getRuleContext(AttackOrAbilityNameContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public AbilityOrCardEffectActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_abilityOrCardEffectAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterAbilityOrCardEffectAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitAbilityOrCardEffectAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitAbilityOrCardEffectAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AbilityOrCardEffectActionContext abilityOrCardEffectAction() throws RecognitionException {
		AbilityOrCardEffectActionContext _localctx = new AbilityOrCardEffectActionContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_abilityOrCardEffectAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(432);
			pokemonRef();
			setState(433);
			match(USED);
			setState(434);
			attackOrAbilityName();
			setState(435);
			match(DOT);
			setState(436);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TimeoutActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode DIDNT_TAKE_ACTION_IN_TIME() { return getToken(PokemonTCGParser.DIDNT_TAKE_ACTION_IN_TIME, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TimeoutActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_timeoutAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterTimeoutAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitTimeoutAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitTimeoutAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TimeoutActionContext timeoutAction() throws RecognitionException {
		TimeoutActionContext _localctx = new TimeoutActionContext(_ctx, getState());
		enterRule(_localctx, 46, RULE_timeoutAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(438);
			playerName();
			setState(439);
			match(DIDNT_TAKE_ACTION_IN_TIME);
			setState(440);
			match(DOT);
			setState(441);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrizeActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode TOOK() { return getToken(PokemonTCGParser.TOOK, 0); }
		public TerminalNode PRIZE() { return getToken(PokemonTCGParser.PRIZE, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode A() { return getToken(PokemonTCGParser.A, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode CARD() { return getToken(PokemonTCGParser.CARD, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public PrizeActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prizeAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterPrizeAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitPrizeAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitPrizeAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrizeActionContext prizeAction() throws RecognitionException {
		PrizeActionContext _localctx = new PrizeActionContext(_ctx, getState());
		enterRule(_localctx, 48, RULE_prizeAction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(443);
			playerName();
			setState(444);
			match(TOOK);
			setState(445);
			_la = _input.LA(1);
			if ( !(_la==A || _la==INT) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(446);
			match(PRIZE);
			setState(447);
			_la = _input.LA(1);
			if ( !(_la==CARD || _la==CARDS) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(448);
			match(DOT);
			setState(449);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class KoActionContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public TerminalNode KNOCKED() { return getToken(PokemonTCGParser.KNOCKED, 0); }
		public TerminalNode OUT() { return getToken(PokemonTCGParser.OUT, 0); }
		public TerminalNode EXCLAMATION() { return getToken(PokemonTCGParser.EXCLAMATION, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public KoActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_koAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterKoAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitKoAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitKoAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final KoActionContext koAction() throws RecognitionException {
		KoActionContext _localctx = new KoActionContext(_ctx, getState());
		enterRule(_localctx, 50, RULE_koAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(451);
			pokemonRef();
			setState(452);
			match(WAS);
			setState(453);
			match(KNOCKED);
			setState(454);
			match(OUT);
			setState(455);
			match(EXCLAMATION);
			setState(456);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CardAddedHandActionContext extends ParserRuleContext {
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public TerminalNode ADDED() { return getToken(PokemonTCGParser.ADDED, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode APOSTROPHE_S() { return getToken(PokemonTCGParser.APOSTROPHE_S, 0); }
		public TerminalNode HAND() { return getToken(PokemonTCGParser.HAND, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode A() { return getToken(PokemonTCGParser.A, 0); }
		public TerminalNode CARD() { return getToken(PokemonTCGParser.CARD, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public CardAddedHandActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cardAddedHandAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCardAddedHandAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCardAddedHandAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCardAddedHandAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CardAddedHandActionContext cardAddedHandAction() throws RecognitionException {
		CardAddedHandActionContext _localctx = new CardAddedHandActionContext(_ctx, getState());
		enterRule(_localctx, 52, RULE_cardAddedHandAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(461);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case A:
				{
				setState(458);
				match(A);
				setState(459);
				match(CARD);
				}
				break;
			case CARD_BASIC_ENERGY:
			case CARD_SPECIAL_ENERGY:
			case CARD_POKEMON_EX:
			case CARD_POKEMON_BASIC:
			case CARD_POKEMON_EVO:
			case CARD_SUPPORTER:
			case CARD_ITEM:
			case CARD_TOOL:
			case CARD_STADIUM:
			case T_SWITCH:
			case T_SCRAMBLE_SWITCH:
			case T_PRIME_CATCHER:
			case T_BOSS_ORDERS:
				{
				setState(460);
				cardName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(463);
			match(WAS);
			setState(464);
			match(ADDED);
			setState(465);
			match(TO);
			setState(466);
			playerName();
			setState(467);
			match(APOSTROPHE_S);
			setState(468);
			match(HAND);
			setState(469);
			match(DOT);
			setState(470);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActiveSpotUpdateActionContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode IS() { return getToken(PokemonTCGParser.IS, 0); }
		public TerminalNode NOW() { return getToken(PokemonTCGParser.NOW, 0); }
		public TerminalNode IN() { return getToken(PokemonTCGParser.IN, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode ACTIVE_SPOT() { return getToken(PokemonTCGParser.ACTIVE_SPOT, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public ActiveSpotUpdateActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_activeSpotUpdateAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterActiveSpotUpdateAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitActiveSpotUpdateAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitActiveSpotUpdateAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActiveSpotUpdateActionContext activeSpotUpdateAction() throws RecognitionException {
		ActiveSpotUpdateActionContext _localctx = new ActiveSpotUpdateActionContext(_ctx, getState());
		enterRule(_localctx, 54, RULE_activeSpotUpdateAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(472);
			pokemonRef();
			setState(473);
			match(IS);
			setState(474);
			match(NOW);
			setState(475);
			match(IN);
			setState(476);
			match(THE);
			setState(477);
			match(ACTIVE_SPOT);
			setState(478);
			match(DOT);
			setState(479);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DiscardActionContext extends ParserRuleContext {
		public TerminalNode DISCARDED() { return getToken(PokemonTCGParser.DISCARDED, 0); }
		public TerminalNode FROM() { return getToken(PokemonTCGParser.FROM, 0); }
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public TerminalNode WERE() { return getToken(PokemonTCGParser.WERE, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public DiscardActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_discardAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterDiscardAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitDiscardAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitDiscardAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DiscardActionContext discardAction() throws RecognitionException {
		DiscardActionContext _localctx = new DiscardActionContext(_ctx, getState());
		enterRule(_localctx, 56, RULE_discardAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(487);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				{
				setState(481);
				match(INT);
				setState(482);
				match(CARDS);
				setState(483);
				match(WERE);
				}
				break;
			case CARD_BASIC_ENERGY:
			case CARD_SPECIAL_ENERGY:
			case CARD_POKEMON_EX:
			case CARD_POKEMON_BASIC:
			case CARD_POKEMON_EVO:
			case CARD_SUPPORTER:
			case CARD_ITEM:
			case CARD_TOOL:
			case CARD_STADIUM:
			case T_SWITCH:
			case T_SCRAMBLE_SWITCH:
			case T_PRIME_CATCHER:
			case T_BOSS_ORDERS:
				{
				setState(484);
				cardName();
				setState(485);
				match(WAS);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(489);
			match(DISCARDED);
			setState(490);
			match(FROM);
			setState(491);
			pokemonRef();
			setState(492);
			match(DOT);
			setState(493);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DamageCounterActionContext extends ParserRuleContext {
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode FOR() { return getToken(PokemonTCGParser.FOR, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode SPECIAL() { return getToken(PokemonTCGParser.SPECIAL, 0); }
		public TerminalNode CONDITION() { return getToken(PokemonTCGParser.CONDITION, 0); }
		public SpecialConditionContext specialCondition() {
			return getRuleContext(SpecialConditionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode DAMAGE() { return getToken(PokemonTCGParser.DAMAGE, 0); }
		public TerminalNode COUNTER() { return getToken(PokemonTCGParser.COUNTER, 0); }
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public TerminalNode PLACED() { return getToken(PokemonTCGParser.PLACED, 0); }
		public TerminalNode COUNTERS() { return getToken(PokemonTCGParser.COUNTERS, 0); }
		public TerminalNode WERE() { return getToken(PokemonTCGParser.WERE, 0); }
		public DamageCounterActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_damageCounterAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterDamageCounterAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitDamageCounterAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitDamageCounterAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DamageCounterActionContext damageCounterAction() throws RecognitionException {
		DamageCounterActionContext _localctx = new DamageCounterActionContext(_ctx, getState());
		enterRule(_localctx, 58, RULE_damageCounterAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(505);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,22,_ctx) ) {
			case 1:
				{
				setState(495);
				match(INT);
				setState(496);
				match(DAMAGE);
				setState(497);
				match(COUNTER);
				setState(498);
				match(WAS);
				setState(499);
				match(PLACED);
				}
				break;
			case 2:
				{
				setState(500);
				match(INT);
				setState(501);
				match(DAMAGE);
				setState(502);
				match(COUNTERS);
				setState(503);
				match(WERE);
				setState(504);
				match(PLACED);
				}
				break;
			}
			setState(507);
			match(ON);
			setState(508);
			pokemonRef();
			setState(509);
			match(FOR);
			setState(510);
			match(THE);
			setState(511);
			match(SPECIAL);
			setState(512);
			match(CONDITION);
			setState(513);
			specialCondition();
			setState(514);
			match(DOT);
			setState(515);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class HealActionContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode HEALED() { return getToken(PokemonTCGParser.HEALED, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode DAMAGE() { return getToken(PokemonTCGParser.DAMAGE, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public HealActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_healAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterHealAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitHealAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitHealAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final HealActionContext healAction() throws RecognitionException {
		HealActionContext _localctx = new HealActionContext(_ctx, getState());
		enterRule(_localctx, 60, RULE_healAction);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(518);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(517);
				match(DASH);
				}
			}

			setState(520);
			pokemonRef();
			setState(521);
			match(HEALED);
			setState(522);
			match(INT);
			setState(523);
			match(DAMAGE);
			setState(524);
			match(DOT);
			setState(525);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActivateActionContext extends ParserRuleContext {
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public TerminalNode ACTIVATED() { return getToken(PokemonTCGParser.ACTIVATED, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public ActivateActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_activateAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterActivateAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitActivateAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitActivateAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActivateActionContext activateAction() throws RecognitionException {
		ActivateActionContext _localctx = new ActivateActionContext(_ctx, getState());
		enterRule(_localctx, 62, RULE_activateAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(527);
			cardName();
			setState(528);
			match(WAS);
			setState(529);
			match(ACTIVATED);
			setState(530);
			match(DOT);
			setState(531);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EffectUsedActionContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode APOSTROPHE_S() { return getToken(PokemonTCGParser.APOSTROPHE_S, 0); }
		public TerminalNode TERA() { return getToken(PokemonTCGParser.TERA, 0); }
		public TerminalNode EFFECT() { return getToken(PokemonTCGParser.EFFECT, 0); }
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public TerminalNode USED() { return getToken(PokemonTCGParser.USED, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public EffectUsedActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_effectUsedAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterEffectUsedAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitEffectUsedAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitEffectUsedAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EffectUsedActionContext effectUsedAction() throws RecognitionException {
		EffectUsedActionContext _localctx = new EffectUsedActionContext(_ctx, getState());
		enterRule(_localctx, 64, RULE_effectUsedAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(533);
			pokemonRef();
			setState(534);
			match(APOSTROPHE_S);
			setState(535);
			match(TERA);
			setState(536);
			match(EFFECT);
			setState(537);
			match(WAS);
			setState(538);
			match(USED);
			setState(539);
			match(DOT);
			setState(540);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndTurnActionContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode ENDED() { return getToken(PokemonTCGParser.ENDED, 0); }
		public TerminalNode THEIR() { return getToken(PokemonTCGParser.THEIR, 0); }
		public TerminalNode TURN() { return getToken(PokemonTCGParser.TURN, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public EndTurnActionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endTurnAction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterEndTurnAction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitEndTurnAction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitEndTurnAction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndTurnActionContext endTurnAction() throws RecognitionException {
		EndTurnActionContext _localctx = new EndTurnActionContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_endTurnAction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(542);
			playerName();
			setState(543);
			match(ENDED);
			setState(544);
			match(THEIR);
			setState(545);
			match(TURN);
			setState(546);
			match(DOT);
			setState(547);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineContext extends ParserRuleContext {
		public SubLineDrawContext subLineDraw() {
			return getRuleContext(SubLineDrawContext.class,0);
		}
		public SubLineShuffleDeckContext subLineShuffleDeck() {
			return getRuleContext(SubLineShuffleDeckContext.class,0);
		}
		public SubLineShuffleHandContext subLineShuffleHand() {
			return getRuleContext(SubLineShuffleHandContext.class,0);
		}
		public SubLineDiscardContext subLineDiscard() {
			return getRuleContext(SubLineDiscardContext.class,0);
		}
		public SubLineAttachContext subLineAttach() {
			return getRuleContext(SubLineAttachContext.class,0);
		}
		public SubLineEvolveContext subLineEvolve() {
			return getRuleContext(SubLineEvolveContext.class,0);
		}
		public SubLineSwitchContext subLineSwitch() {
			return getRuleContext(SubLineSwitchContext.class,0);
		}
		public SubLineMoveCardContext subLineMoveCard() {
			return getRuleContext(SubLineMoveCardContext.class,0);
		}
		public SubLineDamageCountersContext subLineDamageCounters() {
			return getRuleContext(SubLineDamageCountersContext.class,0);
		}
		public SubLinePrizeOperationsContext subLinePrizeOperations() {
			return getRuleContext(SubLinePrizeOperationsContext.class,0);
		}
		public SubLineDamageBreakdownHeaderContext subLineDamageBreakdownHeader() {
			return getRuleContext(SubLineDamageBreakdownHeaderContext.class,0);
		}
		public DamageBreakdownItemContext damageBreakdownItem() {
			return getRuleContext(DamageBreakdownItemContext.class,0);
		}
		public CardBulletLineContext cardBulletLine() {
			return getRuleContext(CardBulletLineContext.class,0);
		}
		public ChoiceSubLineContext choiceSubLine() {
			return getRuleContext(ChoiceSubLineContext.class,0);
		}
		public SubLineSpecialConditionContext subLineSpecialCondition() {
			return getRuleContext(SubLineSpecialConditionContext.class,0);
		}
		public SubLineDamageContext subLineDamage() {
			return getRuleContext(SubLineDamageContext.class,0);
		}
		public SubLineDamagePreventedContext subLineDamagePrevented() {
			return getRuleContext(SubLineDamagePreventedContext.class,0);
		}
		public SubLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineContext subLine() throws RecognitionException {
		SubLineContext _localctx = new SubLineContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_subLine);
		try {
			setState(566);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,24,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(549);
				subLineDraw();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(550);
				subLineShuffleDeck();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(551);
				subLineShuffleHand();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(552);
				subLineDiscard();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(553);
				subLineAttach();
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(554);
				subLineEvolve();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(555);
				subLineSwitch();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(556);
				subLineMoveCard();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(557);
				subLineDamageCounters();
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(558);
				subLinePrizeOperations();
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(559);
				subLineDamageBreakdownHeader();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(560);
				damageBreakdownItem();
				}
				break;
			case 13:
				enterOuterAlt(_localctx, 13);
				{
				setState(561);
				cardBulletLine();
				}
				break;
			case 14:
				enterOuterAlt(_localctx, 14);
				{
				setState(562);
				choiceSubLine();
				}
				break;
			case 15:
				enterOuterAlt(_localctx, 15);
				{
				setState(563);
				subLineSpecialCondition();
				}
				break;
			case 16:
				enterOuterAlt(_localctx, 16);
				{
				setState(564);
				subLineDamage();
				}
				break;
			case 17:
				enterOuterAlt(_localctx, 17);
				{
				setState(565);
				subLineDamagePrevented();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineDrawContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode DRAWN() { return getToken(PokemonTCGParser.DRAWN, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode DREW() { return getToken(PokemonTCGParser.DREW, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public TerminalNode A() { return getToken(PokemonTCGParser.A, 0); }
		public TerminalNode CARD() { return getToken(PokemonTCGParser.CARD, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode AND() { return getToken(PokemonTCGParser.AND, 0); }
		public TerminalNode PLAYED() { return getToken(PokemonTCGParser.PLAYED, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public TerminalNode IT() { return getToken(PokemonTCGParser.IT, 0); }
		public TerminalNode THEM() { return getToken(PokemonTCGParser.THEM, 0); }
		public SubLineDrawContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineDraw; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineDraw(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineDraw(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineDraw(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineDrawContext subLineDraw() throws RecognitionException {
		SubLineDrawContext _localctx = new SubLineDrawContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_subLineDraw);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(569);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(568);
				match(DASH);
				}
			}

			setState(594);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				{
				setState(571);
				match(INT);
				setState(572);
				match(DRAWN);
				setState(573);
				match(CARDS);
				setState(574);
				match(DOT);
				}
				break;
			case ID:
				{
				setState(575);
				playerName();
				setState(576);
				match(DREW);
				setState(582);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case A:
					{
					setState(577);
					match(A);
					setState(578);
					match(CARD);
					}
					break;
				case INT:
					{
					setState(579);
					match(INT);
					setState(580);
					match(CARDS);
					}
					break;
				case CARD_BASIC_ENERGY:
				case CARD_SPECIAL_ENERGY:
				case CARD_POKEMON_EX:
				case CARD_POKEMON_BASIC:
				case CARD_POKEMON_EVO:
				case CARD_SUPPORTER:
				case CARD_ITEM:
				case CARD_TOOL:
				case CARD_STADIUM:
				case T_SWITCH:
				case T_SCRAMBLE_SWITCH:
				case T_PRIME_CATCHER:
				case T_BOSS_ORDERS:
					{
					setState(581);
					cardName();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(590);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==AND) {
					{
					setState(584);
					match(AND);
					setState(585);
					match(PLAYED);
					setState(586);
					_la = _input.LA(1);
					if ( !(_la==THEM || _la==IT) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(587);
					match(TO);
					setState(588);
					match(THE);
					setState(589);
					match(BENCH);
					}
				}

				setState(592);
				match(DOT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(596);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineShuffleDeckContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode SHUFFLED() { return getToken(PokemonTCGParser.SHUFFLED, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode THEIR() { return getToken(PokemonTCGParser.THEIR, 0); }
		public TerminalNode DECK() { return getToken(PokemonTCGParser.DECK, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode INTO() { return getToken(PokemonTCGParser.INTO, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineShuffleDeckContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineShuffleDeck; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineShuffleDeck(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineShuffleDeck(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineShuffleDeck(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineShuffleDeckContext subLineShuffleDeck() throws RecognitionException {
		SubLineShuffleDeckContext _localctx = new SubLineShuffleDeckContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_subLineShuffleDeck);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(599);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(598);
				match(DASH);
				}
			}

			setState(601);
			playerName();
			setState(602);
			match(SHUFFLED);
			setState(610);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case THEIR:
				{
				setState(603);
				match(THEIR);
				setState(604);
				match(DECK);
				}
				break;
			case CARD_BASIC_ENERGY:
			case CARD_SPECIAL_ENERGY:
			case CARD_POKEMON_EX:
			case CARD_POKEMON_BASIC:
			case CARD_POKEMON_EVO:
			case CARD_SUPPORTER:
			case CARD_ITEM:
			case CARD_TOOL:
			case CARD_STADIUM:
			case T_SWITCH:
			case T_SCRAMBLE_SWITCH:
			case T_PRIME_CATCHER:
			case T_BOSS_ORDERS:
				{
				setState(605);
				cardName();
				setState(606);
				match(INTO);
				setState(607);
				match(THEIR);
				setState(608);
				match(DECK);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(612);
			match(DOT);
			setState(613);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineShuffleHandContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode SHUFFLED() { return getToken(PokemonTCGParser.SHUFFLED, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public TerminalNode INTO() { return getToken(PokemonTCGParser.INTO, 0); }
		public TerminalNode THEIR() { return getToken(PokemonTCGParser.THEIR, 0); }
		public TerminalNode DECK() { return getToken(PokemonTCGParser.DECK, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public TerminalNode A() { return getToken(PokemonTCGParser.A, 0); }
		public TerminalNode CARD() { return getToken(PokemonTCGParser.CARD, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public SubLineShuffleHandContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineShuffleHand; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineShuffleHand(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineShuffleHand(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineShuffleHand(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineShuffleHandContext subLineShuffleHand() throws RecognitionException {
		SubLineShuffleHandContext _localctx = new SubLineShuffleHandContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_subLineShuffleHand);
		int _la;
		try {
			setState(644);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,34,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(616);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(615);
					match(DASH);
					}
				}

				setState(618);
				playerName();
				setState(619);
				match(SHUFFLED);
				setState(620);
				match(INT);
				setState(621);
				match(CARDS);
				setState(622);
				match(INTO);
				setState(623);
				match(THEIR);
				setState(624);
				match(DECK);
				setState(625);
				match(DOT);
				setState(626);
				match(NL);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(629);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(628);
					match(DASH);
					}
				}

				setState(631);
				playerName();
				setState(632);
				match(SHUFFLED);
				setState(636);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case A:
					{
					setState(633);
					match(A);
					setState(634);
					match(CARD);
					}
					break;
				case CARD_BASIC_ENERGY:
				case CARD_SPECIAL_ENERGY:
				case CARD_POKEMON_EX:
				case CARD_POKEMON_BASIC:
				case CARD_POKEMON_EVO:
				case CARD_SUPPORTER:
				case CARD_ITEM:
				case CARD_TOOL:
				case CARD_STADIUM:
				case T_SWITCH:
				case T_SCRAMBLE_SWITCH:
				case T_PRIME_CATCHER:
				case T_BOSS_ORDERS:
					{
					setState(635);
					cardName();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(638);
				match(INTO);
				setState(639);
				match(THEIR);
				setState(640);
				match(DECK);
				setState(641);
				match(DOT);
				setState(642);
				match(NL);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineDiscardContext extends ParserRuleContext {
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode DISCARDED() { return getToken(PokemonTCGParser.DISCARDED, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode FROM() { return getToken(PokemonTCGParser.FROM, 0); }
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode WERE() { return getToken(PokemonTCGParser.WERE, 0); }
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public SubLineDiscardContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineDiscard; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineDiscard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineDiscard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineDiscard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineDiscardContext subLineDiscard() throws RecognitionException {
		SubLineDiscardContext _localctx = new SubLineDiscardContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_subLineDiscard);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(647);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(646);
				match(DASH);
				}
			}

			setState(671);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				{
				setState(649);
				playerName();
				setState(650);
				match(DISCARDED);
				setState(654);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case INT:
					{
					setState(651);
					match(INT);
					setState(652);
					match(CARDS);
					}
					break;
				case CARD_BASIC_ENERGY:
				case CARD_SPECIAL_ENERGY:
				case CARD_POKEMON_EX:
				case CARD_POKEMON_BASIC:
				case CARD_POKEMON_EVO:
				case CARD_SUPPORTER:
				case CARD_ITEM:
				case CARD_TOOL:
				case CARD_STADIUM:
				case T_SWITCH:
				case T_SCRAMBLE_SWITCH:
				case T_PRIME_CATCHER:
				case T_BOSS_ORDERS:
					{
					setState(653);
					cardName();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(656);
				match(DOT);
				}
				break;
			case CARD_BASIC_ENERGY:
			case CARD_SPECIAL_ENERGY:
			case CARD_POKEMON_EX:
			case CARD_POKEMON_BASIC:
			case CARD_POKEMON_EVO:
			case CARD_SUPPORTER:
			case CARD_ITEM:
			case CARD_TOOL:
			case CARD_STADIUM:
			case T_SWITCH:
			case T_SCRAMBLE_SWITCH:
			case T_PRIME_CATCHER:
			case T_BOSS_ORDERS:
			case INT:
				{
				setState(664);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case INT:
					{
					setState(658);
					match(INT);
					setState(659);
					match(CARDS);
					setState(660);
					match(WERE);
					}
					break;
				case CARD_BASIC_ENERGY:
				case CARD_SPECIAL_ENERGY:
				case CARD_POKEMON_EX:
				case CARD_POKEMON_BASIC:
				case CARD_POKEMON_EVO:
				case CARD_SUPPORTER:
				case CARD_ITEM:
				case CARD_TOOL:
				case CARD_STADIUM:
				case T_SWITCH:
				case T_SCRAMBLE_SWITCH:
				case T_PRIME_CATCHER:
				case T_BOSS_ORDERS:
					{
					setState(661);
					cardName();
					setState(662);
					match(WAS);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(666);
				match(DISCARDED);
				setState(667);
				match(FROM);
				setState(668);
				pokemonRef();
				setState(669);
				match(DOT);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(673);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineAttachContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode ATTACHED() { return getToken(PokemonTCGParser.ATTACHED, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode IN() { return getToken(PokemonTCGParser.IN, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode ACTIVE_SPOT() { return getToken(PokemonTCGParser.ACTIVE_SPOT, 0); }
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineAttachContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineAttach; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineAttach(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineAttach(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineAttach(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineAttachContext subLineAttach() throws RecognitionException {
		SubLineAttachContext _localctx = new SubLineAttachContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_subLineAttach);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(676);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(675);
				match(DASH);
				}
			}

			setState(678);
			playerName();
			setState(679);
			match(ATTACHED);
			setState(680);
			cardName();
			setState(681);
			match(TO);
			setState(682);
			pokemonRef();
			setState(689);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IN:
				{
				setState(683);
				match(IN);
				setState(684);
				match(THE);
				setState(685);
				match(ACTIVE_SPOT);
				}
				break;
			case ON:
				{
				setState(686);
				match(ON);
				setState(687);
				match(THE);
				setState(688);
				match(BENCH);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(691);
			match(DOT);
			setState(692);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineEvolveContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode EVOLVED() { return getToken(PokemonTCGParser.EVOLVED, 0); }
		public List<CardNameContext> cardName() {
			return getRuleContexts(CardNameContext.class);
		}
		public CardNameContext cardName(int i) {
			return getRuleContext(CardNameContext.class,i);
		}
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode IN() { return getToken(PokemonTCGParser.IN, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode ACTIVE_SPOT() { return getToken(PokemonTCGParser.ACTIVE_SPOT, 0); }
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public TerminalNode BENCH() { return getToken(PokemonTCGParser.BENCH, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineEvolveContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineEvolve; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineEvolve(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineEvolve(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineEvolve(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineEvolveContext subLineEvolve() throws RecognitionException {
		SubLineEvolveContext _localctx = new SubLineEvolveContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_subLineEvolve);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(695);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(694);
				match(DASH);
				}
			}

			setState(697);
			playerName();
			setState(698);
			match(EVOLVED);
			setState(699);
			cardName();
			setState(700);
			match(TO);
			setState(701);
			cardName();
			setState(708);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IN:
				{
				setState(702);
				match(IN);
				setState(703);
				match(THE);
				setState(704);
				match(ACTIVE_SPOT);
				}
				break;
			case ON:
				{
				setState(705);
				match(ON);
				setState(706);
				match(THE);
				setState(707);
				match(BENCH);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(710);
			match(DOT);
			setState(711);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineSwitchContext extends ParserRuleContext {
		public List<PokemonRefContext> pokemonRef() {
			return getRuleContexts(PokemonRefContext.class);
		}
		public PokemonRefContext pokemonRef(int i) {
			return getRuleContext(PokemonRefContext.class,i);
		}
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public TerminalNode SWITCHED() { return getToken(PokemonTCGParser.SWITCHED, 0); }
		public TerminalNode WITH() { return getToken(PokemonTCGParser.WITH, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode BECOME() { return getToken(PokemonTCGParser.BECOME, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode ACTIVE() { return getToken(PokemonTCGParser.ACTIVE, 0); }
		public TerminalNode POKEMON() { return getToken(PokemonTCGParser.POKEMON, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineSwitchContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineSwitch; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineSwitch(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineSwitch(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineSwitch(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineSwitchContext subLineSwitch() throws RecognitionException {
		SubLineSwitchContext _localctx = new SubLineSwitchContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_subLineSwitch);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(714);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(713);
				match(DASH);
				}
			}

			setState(716);
			pokemonRef();
			setState(717);
			match(WAS);
			setState(718);
			match(SWITCHED);
			setState(719);
			match(WITH);
			setState(720);
			pokemonRef();
			setState(721);
			match(TO);
			setState(722);
			match(BECOME);
			setState(723);
			match(THE);
			setState(724);
			match(ACTIVE);
			setState(725);
			match(POKEMON);
			setState(726);
			match(DOT);
			setState(727);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineMoveCardContext extends ParserRuleContext {
		public List<PlayerNameContext> playerName() {
			return getRuleContexts(PlayerNameContext.class);
		}
		public PlayerNameContext playerName(int i) {
			return getRuleContext(PlayerNameContext.class,i);
		}
		public TerminalNode MOVED() { return getToken(PokemonTCGParser.MOVED, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public List<TerminalNode> CARDS() { return getTokens(PokemonTCGParser.CARDS); }
		public TerminalNode CARDS(int i) {
			return getToken(PokemonTCGParser.CARDS, i);
		}
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode THEIR() { return getToken(PokemonTCGParser.THEIR, 0); }
		public TerminalNode HAND() { return getToken(PokemonTCGParser.HAND, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode PRIZE() { return getToken(PokemonTCGParser.PRIZE, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public TerminalNode APOSTROPHE_S() { return getToken(PokemonTCGParser.APOSTROPHE_S, 0); }
		public SubLineMoveCardContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineMoveCard; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineMoveCard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineMoveCard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineMoveCard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineMoveCardContext subLineMoveCard() throws RecognitionException {
		SubLineMoveCardContext _localctx = new SubLineMoveCardContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_subLineMoveCard);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(730);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(729);
				match(DASH);
				}
			}

			setState(732);
			playerName();
			setState(733);
			match(MOVED);
			setState(737);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(734);
				playerName();
				setState(735);
				match(APOSTROPHE_S);
				}
			}

			setState(742);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case INT:
				{
				setState(739);
				match(INT);
				setState(740);
				match(CARDS);
				}
				break;
			case CARD_BASIC_ENERGY:
			case CARD_SPECIAL_ENERGY:
			case CARD_POKEMON_EX:
			case CARD_POKEMON_BASIC:
			case CARD_POKEMON_EVO:
			case CARD_SUPPORTER:
			case CARD_ITEM:
			case CARD_TOOL:
			case CARD_STADIUM:
			case T_SWITCH:
			case T_SCRAMBLE_SWITCH:
			case T_PRIME_CATCHER:
			case T_BOSS_ORDERS:
				{
				setState(741);
				cardName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(744);
			match(TO);
			setState(750);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case THEIR:
				{
				setState(745);
				match(THEIR);
				setState(746);
				match(HAND);
				}
				break;
			case THE:
				{
				setState(747);
				match(THE);
				setState(748);
				match(PRIZE);
				setState(749);
				match(CARDS);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(752);
			match(DOT);
			setState(753);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineDamageCountersContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode PUT() { return getToken(PokemonTCGParser.PUT, 0); }
		public TerminalNode DAMAGE() { return getToken(PokemonTCGParser.DAMAGE, 0); }
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode A() { return getToken(PokemonTCGParser.A, 0); }
		public TerminalNode COUNTERS() { return getToken(PokemonTCGParser.COUNTERS, 0); }
		public TerminalNode COUNTER() { return getToken(PokemonTCGParser.COUNTER, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineDamageCountersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineDamageCounters; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineDamageCounters(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineDamageCounters(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineDamageCounters(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineDamageCountersContext subLineDamageCounters() throws RecognitionException {
		SubLineDamageCountersContext _localctx = new SubLineDamageCountersContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_subLineDamageCounters);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(756);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(755);
				match(DASH);
				}
			}

			setState(758);
			playerName();
			setState(759);
			match(PUT);
			setState(760);
			_la = _input.LA(1);
			if ( !(_la==A || _la==INT) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(761);
			match(DAMAGE);
			setState(762);
			_la = _input.LA(1);
			if ( !(_la==COUNTERS || _la==COUNTER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(763);
			match(ON);
			setState(764);
			pokemonRef();
			setState(765);
			match(DOT);
			setState(766);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLinePrizeOperationsContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode SHUFFLED() { return getToken(PokemonTCGParser.SHUFFLED, 0); }
		public TerminalNode THEIR() { return getToken(PokemonTCGParser.THEIR, 0); }
		public TerminalNode PRIZE() { return getToken(PokemonTCGParser.PRIZE, 0); }
		public TerminalNode CARDS() { return getToken(PokemonTCGParser.CARDS, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public TerminalNode PUT() { return getToken(PokemonTCGParser.PUT, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode ON() { return getToken(PokemonTCGParser.ON, 0); }
		public TerminalNode THE() { return getToken(PokemonTCGParser.THE, 0); }
		public TerminalNode BOTTOM() { return getToken(PokemonTCGParser.BOTTOM, 0); }
		public TerminalNode OF() { return getToken(PokemonTCGParser.OF, 0); }
		public TerminalNode DECK() { return getToken(PokemonTCGParser.DECK, 0); }
		public SubLinePrizeOperationsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLinePrizeOperations; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLinePrizeOperations(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLinePrizeOperations(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLinePrizeOperations(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLinePrizeOperationsContext subLinePrizeOperations() throws RecognitionException {
		SubLinePrizeOperationsContext _localctx = new SubLinePrizeOperationsContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_subLinePrizeOperations);
		int _la;
		try {
			setState(795);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,51,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(769);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(768);
					match(DASH);
					}
				}

				setState(771);
				playerName();
				setState(772);
				match(SHUFFLED);
				setState(773);
				match(THEIR);
				setState(774);
				match(PRIZE);
				setState(775);
				match(CARDS);
				setState(776);
				match(DOT);
				setState(777);
				match(NL);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(780);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(779);
					match(DASH);
					}
				}

				setState(782);
				playerName();
				setState(783);
				match(PUT);
				setState(784);
				match(INT);
				setState(785);
				match(CARDS);
				setState(786);
				match(ON);
				setState(787);
				match(THE);
				setState(788);
				match(BOTTOM);
				setState(789);
				match(OF);
				setState(790);
				match(THEIR);
				setState(791);
				match(DECK);
				setState(792);
				match(DOT);
				setState(793);
				match(NL);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineSpecialConditionContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode IS() { return getToken(PokemonTCGParser.IS, 0); }
		public SpecialConditionContext specialCondition() {
			return getRuleContext(SpecialConditionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode NOW() { return getToken(PokemonTCGParser.NOW, 0); }
		public TerminalNode NO() { return getToken(PokemonTCGParser.NO, 0); }
		public TerminalNode LONGER() { return getToken(PokemonTCGParser.LONGER, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineSpecialConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineSpecialCondition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineSpecialCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineSpecialCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineSpecialCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineSpecialConditionContext subLineSpecialCondition() throws RecognitionException {
		SubLineSpecialConditionContext _localctx = new SubLineSpecialConditionContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_subLineSpecialCondition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(798);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(797);
				match(DASH);
				}
			}

			setState(800);
			pokemonRef();
			setState(801);
			match(IS);
			setState(805);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOW:
				{
				setState(802);
				match(NOW);
				}
				break;
			case NO:
				{
				setState(803);
				match(NO);
				setState(804);
				match(LONGER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(807);
			specialCondition();
			setState(808);
			match(DOT);
			setState(809);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SpecialConditionContext extends ParserRuleContext {
		public TerminalNode POISONED() { return getToken(PokemonTCGParser.POISONED, 0); }
		public TerminalNode BURNED() { return getToken(PokemonTCGParser.BURNED, 0); }
		public TerminalNode ASLEEP() { return getToken(PokemonTCGParser.ASLEEP, 0); }
		public TerminalNode CONFUSED() { return getToken(PokemonTCGParser.CONFUSED, 0); }
		public TerminalNode PARALYZED() { return getToken(PokemonTCGParser.PARALYZED, 0); }
		public SpecialConditionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_specialCondition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSpecialCondition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSpecialCondition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSpecialCondition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SpecialConditionContext specialCondition() throws RecognitionException {
		SpecialConditionContext _localctx = new SpecialConditionContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_specialCondition);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(811);
			_la = _input.LA(1);
			if ( !(((((_la - 99)) & ~0x3f) == 0 && ((1L << (_la - 99)) & 31L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineDamageContext extends ParserRuleContext {
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode TOOK() { return getToken(PokemonTCGParser.TOOK, 0); }
		public TerminalNode INT() { return getToken(PokemonTCGParser.INT, 0); }
		public TerminalNode DAMAGE() { return getToken(PokemonTCGParser.DAMAGE, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineDamageContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineDamage; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineDamage(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineDamage(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineDamage(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineDamageContext subLineDamage() throws RecognitionException {
		SubLineDamageContext _localctx = new SubLineDamageContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_subLineDamage);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(814);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(813);
				match(DASH);
				}
			}

			setState(816);
			pokemonRef();
			setState(817);
			match(TOOK);
			setState(818);
			match(INT);
			setState(819);
			match(DAMAGE);
			setState(820);
			match(DOT);
			setState(821);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineDamagePreventedContext extends ParserRuleContext {
		public TerminalNode DAMAGE() { return getToken(PokemonTCGParser.DAMAGE, 0); }
		public TerminalNode TO() { return getToken(PokemonTCGParser.TO, 0); }
		public PokemonRefContext pokemonRef() {
			return getRuleContext(PokemonRefContext.class,0);
		}
		public TerminalNode WAS() { return getToken(PokemonTCGParser.WAS, 0); }
		public TerminalNode PREVENTED() { return getToken(PokemonTCGParser.PREVENTED, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineDamagePreventedContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineDamagePrevented; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineDamagePrevented(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineDamagePrevented(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineDamagePrevented(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineDamagePreventedContext subLineDamagePrevented() throws RecognitionException {
		SubLineDamagePreventedContext _localctx = new SubLineDamagePreventedContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_subLineDamagePrevented);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(824);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(823);
				match(DASH);
				}
			}

			setState(826);
			match(DAMAGE);
			setState(827);
			match(TO);
			setState(828);
			pokemonRef();
			setState(829);
			match(WAS);
			setState(830);
			match(PREVENTED);
			setState(831);
			match(DOT);
			setState(832);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubLineDamageBreakdownHeaderContext extends ParserRuleContext {
		public TerminalNode DAMAGE_BREAKDOWN() { return getToken(PokemonTCGParser.DAMAGE_BREAKDOWN, 0); }
		public TerminalNode COLON() { return getToken(PokemonTCGParser.COLON, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public SubLineDamageBreakdownHeaderContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subLineDamageBreakdownHeader; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterSubLineDamageBreakdownHeader(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitSubLineDamageBreakdownHeader(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitSubLineDamageBreakdownHeader(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubLineDamageBreakdownHeaderContext subLineDamageBreakdownHeader() throws RecognitionException {
		SubLineDamageBreakdownHeaderContext _localctx = new SubLineDamageBreakdownHeaderContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_subLineDamageBreakdownHeader);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(835);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(834);
				match(DASH);
				}
			}

			setState(837);
			match(DAMAGE_BREAKDOWN);
			setState(838);
			match(COLON);
			setState(839);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DamageBreakdownItemContext extends ParserRuleContext {
		public TerminalNode BASE() { return getToken(PokemonTCGParser.BASE, 0); }
		public List<TerminalNode> DAMAGE() { return getTokens(PokemonTCGParser.DAMAGE); }
		public TerminalNode DAMAGE(int i) {
			return getToken(PokemonTCGParser.DAMAGE, i);
		}
		public TerminalNode COLON() { return getToken(PokemonTCGParser.COLON, 0); }
		public List<TerminalNode> INT() { return getTokens(PokemonTCGParser.INT); }
		public TerminalNode INT(int i) {
			return getToken(PokemonTCGParser.INT, i);
		}
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode BULLET() { return getToken(PokemonTCGParser.BULLET, 0); }
		public TerminalNode LPAREN() { return getToken(PokemonTCGParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(PokemonTCGParser.RPAREN, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public TerminalNode ITEM() { return getToken(PokemonTCGParser.ITEM, 0); }
		public TerminalNode POKEMON_TOOL() { return getToken(PokemonTCGParser.POKEMON_TOOL, 0); }
		public TerminalNode WEAKNESS_TO() { return getToken(PokemonTCGParser.WEAKNESS_TO, 0); }
		public EnergyTypeContext energyType() {
			return getRuleContext(EnergyTypeContext.class,0);
		}
		public TerminalNode RESISTANCE_TO() { return getToken(PokemonTCGParser.RESISTANCE_TO, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public TerminalNode ATTACHED() { return getToken(PokemonTCGParser.ATTACHED, 0); }
		public TerminalNode ENERGY() { return getToken(PokemonTCGParser.ENERGY, 0); }
		public TerminalNode TOTAL() { return getToken(PokemonTCGParser.TOTAL, 0); }
		public TerminalNode COUNTER() { return getToken(PokemonTCGParser.COUNTER, 0); }
		public TerminalNode COUNTERS() { return getToken(PokemonTCGParser.COUNTERS, 0); }
		public TerminalNode STADIUM() { return getToken(PokemonTCGParser.STADIUM, 0); }
		public TerminalNode ATTACK_LABEL() { return getToken(PokemonTCGParser.ATTACK_LABEL, 0); }
		public AttackOrAbilityNameContext attackOrAbilityName() {
			return getRuleContext(AttackOrAbilityNameContext.class,0);
		}
		public TerminalNode SUPPORTER_LABEL() { return getToken(PokemonTCGParser.SUPPORTER_LABEL, 0); }
		public DamageBreakdownItemContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_damageBreakdownItem; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterDamageBreakdownItem(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitDamageBreakdownItem(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitDamageBreakdownItem(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DamageBreakdownItemContext damageBreakdownItem() throws RecognitionException {
		DamageBreakdownItemContext _localctx = new DamageBreakdownItemContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_damageBreakdownItem);
		int _la;
		try {
			setState(967);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,72,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(842);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(841);
					match(BULLET);
					}
				}

				setState(844);
				match(BASE);
				setState(845);
				match(DAMAGE);
				setState(846);
				match(COLON);
				setState(847);
				match(INT);
				setState(848);
				match(DAMAGE);
				setState(849);
				match(NL);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(851);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(850);
					match(BULLET);
					}
				}

				setState(853);
				match(DAMAGE);
				setState(854);
				match(COLON);
				setState(855);
				match(INT);
				setState(856);
				match(DAMAGE);
				setState(857);
				match(NL);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(859);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(858);
					match(BULLET);
					}
				}

				setState(861);
				match(LPAREN);
				setState(862);
				_la = _input.LA(1);
				if ( !(_la==ITEM || _la==POKEMON_TOOL) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(863);
				match(RPAREN);
				setState(864);
				cardName();
				setState(865);
				match(COLON);
				setState(866);
				match(INT);
				setState(867);
				match(DAMAGE);
				setState(868);
				match(NL);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(871);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(870);
					match(BULLET);
					}
				}

				setState(873);
				match(WEAKNESS_TO);
				setState(874);
				energyType();
				setState(875);
				match(COLON);
				setState(876);
				match(INT);
				setState(877);
				match(DAMAGE);
				setState(878);
				match(NL);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(881);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(880);
					match(BULLET);
					}
				}

				setState(883);
				match(RESISTANCE_TO);
				setState(884);
				energyType();
				setState(885);
				match(COLON);
				setState(887);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(886);
					match(DASH);
					}
				}

				setState(889);
				match(INT);
				setState(890);
				match(DAMAGE);
				setState(891);
				match(NL);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(894);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(893);
					match(BULLET);
					}
				}

				setState(896);
				match(INT);
				setState(897);
				match(ATTACHED);
				setState(898);
				match(ENERGY);
				setState(899);
				match(COLON);
				setState(900);
				match(INT);
				setState(901);
				match(DAMAGE);
				setState(902);
				match(NL);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(904);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(903);
					match(BULLET);
					}
				}

				setState(906);
				match(TOTAL);
				setState(907);
				match(DAMAGE);
				setState(908);
				match(COLON);
				setState(909);
				match(INT);
				setState(910);
				match(DAMAGE);
				setState(911);
				match(NL);
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(913);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(912);
					match(BULLET);
					}
				}

				setState(915);
				match(INT);
				setState(916);
				match(DAMAGE);
				setState(917);
				_la = _input.LA(1);
				if ( !(_la==COUNTERS || _la==COUNTER) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(918);
				match(COLON);
				setState(919);
				match(INT);
				setState(920);
				match(DAMAGE);
				setState(921);
				match(NL);
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(923);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(922);
					match(BULLET);
					}
				}

				setState(925);
				match(LPAREN);
				setState(926);
				_la = _input.LA(1);
				if ( !(((((_la - 96)) & ~0x3f) == 0 && ((1L << (_la - 96)) & 67371009L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(927);
				match(RPAREN);
				setState(928);
				cardName();
				setState(929);
				match(COLON);
				setState(931);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(930);
					match(DASH);
					}
				}

				setState(933);
				match(INT);
				setState(934);
				match(DAMAGE);
				setState(935);
				match(NL);
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(938);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(937);
					match(BULLET);
					}
				}

				setState(940);
				match(LPAREN);
				setState(941);
				match(ATTACK_LABEL);
				setState(942);
				match(RPAREN);
				setState(943);
				attackOrAbilityName();
				setState(944);
				match(COLON);
				setState(946);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(945);
					match(DASH);
					}
				}

				setState(948);
				match(INT);
				setState(949);
				match(DAMAGE);
				setState(950);
				match(NL);
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(953);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==BULLET) {
					{
					setState(952);
					match(BULLET);
					}
				}

				setState(955);
				match(LPAREN);
				setState(956);
				_la = _input.LA(1);
				if ( !(((((_la - 96)) & ~0x3f) == 0 && ((1L << (_la - 96)) & 68419585L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(957);
				match(RPAREN);
				setState(958);
				cardName();
				setState(959);
				match(COLON);
				setState(961);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==DASH) {
					{
					setState(960);
					match(DASH);
					}
				}

				setState(963);
				match(INT);
				setState(964);
				match(DAMAGE);
				setState(965);
				match(NL);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CardBulletLineContext extends ParserRuleContext {
		public CardListContext cardList() {
			return getRuleContext(CardListContext.class,0);
		}
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode BULLET() { return getToken(PokemonTCGParser.BULLET, 0); }
		public CardBulletLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cardBulletLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCardBulletLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCardBulletLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCardBulletLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CardBulletLineContext cardBulletLine() throws RecognitionException {
		CardBulletLineContext _localctx = new CardBulletLineContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_cardBulletLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(970);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==BULLET) {
				{
				setState(969);
				match(BULLET);
				}
			}

			setState(972);
			cardList();
			setState(973);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ChoiceSubLineContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode CHOSE() { return getToken(PokemonTCGParser.CHOSE, 0); }
		public AttackOrAbilityNameContext attackOrAbilityName() {
			return getRuleContext(AttackOrAbilityNameContext.class,0);
		}
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public TerminalNode DASH() { return getToken(PokemonTCGParser.DASH, 0); }
		public ChoiceSubLineContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_choiceSubLine; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterChoiceSubLine(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitChoiceSubLine(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitChoiceSubLine(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ChoiceSubLineContext choiceSubLine() throws RecognitionException {
		ChoiceSubLineContext _localctx = new ChoiceSubLineContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_choiceSubLine);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(976);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DASH) {
				{
				setState(975);
				match(DASH);
				}
			}

			setState(978);
			playerName();
			setState(979);
			match(CHOSE);
			setState(980);
			attackOrAbilityName();
			setState(981);
			match(NL);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CardListContext extends ParserRuleContext {
		public List<CardNameContext> cardName() {
			return getRuleContexts(CardNameContext.class);
		}
		public CardNameContext cardName(int i) {
			return getRuleContext(CardNameContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(PokemonTCGParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(PokemonTCGParser.COMMA, i);
		}
		public CardListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cardList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCardList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCardList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCardList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CardListContext cardList() throws RecognitionException {
		CardListContext _localctx = new CardListContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_cardList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(983);
			cardName();
			setState(988);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(984);
				match(COMMA);
				setState(985);
				cardName();
				}
				}
				setState(990);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CheckupSectionContext extends ParserRuleContext {
		public TerminalNode POKEMON_CHECKUP() { return getToken(PokemonTCGParser.POKEMON_CHECKUP, 0); }
		public TerminalNode NL() { return getToken(PokemonTCGParser.NL, 0); }
		public List<DamageCounterActionContext> damageCounterAction() {
			return getRuleContexts(DamageCounterActionContext.class);
		}
		public DamageCounterActionContext damageCounterAction(int i) {
			return getRuleContext(DamageCounterActionContext.class,i);
		}
		public List<SubLineContext> subLine() {
			return getRuleContexts(SubLineContext.class);
		}
		public SubLineContext subLine(int i) {
			return getRuleContext(SubLineContext.class,i);
		}
		public CheckupSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_checkupSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCheckupSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCheckupSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCheckupSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CheckupSectionContext checkupSection() throws RecognitionException {
		CheckupSectionContext _localctx = new CheckupSectionContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_checkupSection);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(991);
			match(POKEMON_CHECKUP);
			setState(992);
			match(NL);
			setState(997);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,77,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(995);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,76,_ctx) ) {
					case 1:
						{
						setState(993);
						damageCounterAction();
						}
						break;
					case 2:
						{
						setState(994);
						subLine();
						}
						break;
					}
					} 
				}
				setState(999);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,77,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class OtherEndReasonContext extends ParserRuleContext {
		public List<TerminalNode> NL() { return getTokens(PokemonTCGParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PokemonTCGParser.NL, i);
		}
		public List<TerminalNode> WINS() { return getTokens(PokemonTCGParser.WINS); }
		public TerminalNode WINS(int i) {
			return getToken(PokemonTCGParser.WINS, i);
		}
		public OtherEndReasonContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_otherEndReason; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterOtherEndReason(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitOtherEndReason(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitOtherEndReason(this);
			else return visitor.visitChildren(this);
		}
	}

	public final OtherEndReasonContext otherEndReason() throws RecognitionException {
		OtherEndReasonContext _localctx = new OtherEndReasonContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_otherEndReason);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(1001); 
			_errHandler.sync(this);
			_alt = 1+1;
			do {
				switch (_alt) {
				case 1+1:
					{
					{
					setState(1000);
					_la = _input.LA(1);
					if ( _la <= 0 || (_la==WINS || _la==NL) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(1003); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,78,_ctx);
			} while ( _alt!=1 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EndSectionContext extends ParserRuleContext {
		public TerminalNode ALL_PRIZE_CARDS_TAKEN() { return getToken(PokemonTCGParser.ALL_PRIZE_CARDS_TAKEN, 0); }
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode WINS() { return getToken(PokemonTCGParser.WINS, 0); }
		public TerminalNode DOT() { return getToken(PokemonTCGParser.DOT, 0); }
		public List<TerminalNode> NL() { return getTokens(PokemonTCGParser.NL); }
		public TerminalNode NL(int i) {
			return getToken(PokemonTCGParser.NL, i);
		}
		public TerminalNode OPPONENT_TOOK_ALL_PRIZES() { return getToken(PokemonTCGParser.OPPONENT_TOOK_ALL_PRIZES, 0); }
		public TerminalNode KNOCKED_OUT_ALL() { return getToken(PokemonTCGParser.KNOCKED_OUT_ALL, 0); }
		public TerminalNode OPPONENT_CONCEDED() { return getToken(PokemonTCGParser.OPPONENT_CONCEDED, 0); }
		public TerminalNode YOU_CONCEDED() { return getToken(PokemonTCGParser.YOU_CONCEDED, 0); }
		public TerminalNode KNOCKED_OUT_NO_BENCH() { return getToken(PokemonTCGParser.KNOCKED_OUT_NO_BENCH, 0); }
		public TerminalNode NO_BENCHED_POKEMON() { return getToken(PokemonTCGParser.NO_BENCHED_POKEMON, 0); }
		public TerminalNode DECK_OUT() { return getToken(PokemonTCGParser.DECK_OUT, 0); }
		public OtherEndReasonContext otherEndReason() {
			return getRuleContext(OtherEndReasonContext.class,0);
		}
		public EndSectionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_endSection; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterEndSection(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitEndSection(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitEndSection(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EndSectionContext endSection() throws RecognitionException {
		EndSectionContext _localctx = new EndSectionContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_endSection);
		int _la;
		try {
			setState(1095);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,88,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1005);
				match(ALL_PRIZE_CARDS_TAKEN);
				setState(1006);
				playerName();
				setState(1007);
				match(WINS);
				setState(1008);
				match(DOT);
				setState(1012);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1009);
					match(NL);
					}
					}
					setState(1014);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1015);
				match(OPPONENT_TOOK_ALL_PRIZES);
				setState(1016);
				playerName();
				setState(1017);
				match(WINS);
				setState(1018);
				match(DOT);
				setState(1022);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1019);
					match(NL);
					}
					}
					setState(1024);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(1025);
				match(KNOCKED_OUT_ALL);
				setState(1026);
				playerName();
				setState(1027);
				match(WINS);
				setState(1028);
				match(DOT);
				setState(1032);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1029);
					match(NL);
					}
					}
					setState(1034);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(1035);
				match(OPPONENT_CONCEDED);
				setState(1036);
				playerName();
				setState(1037);
				match(WINS);
				setState(1038);
				match(DOT);
				setState(1042);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1039);
					match(NL);
					}
					}
					setState(1044);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(1045);
				match(YOU_CONCEDED);
				setState(1046);
				playerName();
				setState(1047);
				match(WINS);
				setState(1048);
				match(DOT);
				setState(1052);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1049);
					match(NL);
					}
					}
					setState(1054);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(1055);
				match(KNOCKED_OUT_NO_BENCH);
				setState(1056);
				playerName();
				setState(1057);
				match(WINS);
				setState(1058);
				match(DOT);
				setState(1062);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1059);
					match(NL);
					}
					}
					setState(1064);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(1065);
				match(NO_BENCHED_POKEMON);
				setState(1066);
				playerName();
				setState(1067);
				match(WINS);
				setState(1068);
				match(DOT);
				setState(1072);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1069);
					match(NL);
					}
					}
					setState(1074);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(1075);
				match(DECK_OUT);
				setState(1076);
				playerName();
				setState(1077);
				match(WINS);
				setState(1078);
				match(DOT);
				setState(1082);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1079);
					match(NL);
					}
					}
					setState(1084);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(1085);
				otherEndReason();
				setState(1086);
				playerName();
				setState(1087);
				match(WINS);
				setState(1088);
				match(DOT);
				setState(1092);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==NL) {
					{
					{
					setState(1089);
					match(NL);
					}
					}
					setState(1094);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PokemonRefContext extends ParserRuleContext {
		public PlayerNameContext playerName() {
			return getRuleContext(PlayerNameContext.class,0);
		}
		public TerminalNode APOSTROPHE_S() { return getToken(PokemonTCGParser.APOSTROPHE_S, 0); }
		public CardNameContext cardName() {
			return getRuleContext(CardNameContext.class,0);
		}
		public PokemonRefContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pokemonRef; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterPokemonRef(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitPokemonRef(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitPokemonRef(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PokemonRefContext pokemonRef() throws RecognitionException {
		PokemonRefContext _localctx = new PokemonRefContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_pokemonRef);
		try {
			setState(1102);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ID:
				enterOuterAlt(_localctx, 1);
				{
				setState(1097);
				playerName();
				setState(1098);
				match(APOSTROPHE_S);
				setState(1099);
				cardName();
				}
				break;
			case CARD_BASIC_ENERGY:
			case CARD_SPECIAL_ENERGY:
			case CARD_POKEMON_EX:
			case CARD_POKEMON_BASIC:
			case CARD_POKEMON_EVO:
			case CARD_SUPPORTER:
			case CARD_ITEM:
			case CARD_TOOL:
			case CARD_STADIUM:
			case T_SWITCH:
			case T_SCRAMBLE_SWITCH:
			case T_PRIME_CATCHER:
			case T_BOSS_ORDERS:
				enterOuterAlt(_localctx, 2);
				{
				setState(1101);
				cardName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CardNameContext extends ParserRuleContext {
		public PokemonCardContext pokemonCard() {
			return getRuleContext(PokemonCardContext.class,0);
		}
		public TrainerCardContext trainerCard() {
			return getRuleContext(TrainerCardContext.class,0);
		}
		public EnergyCardContext energyCard() {
			return getRuleContext(EnergyCardContext.class,0);
		}
		public CardNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_cardName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterCardName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitCardName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitCardName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CardNameContext cardName() throws RecognitionException {
		CardNameContext _localctx = new CardNameContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_cardName);
		try {
			setState(1107);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CARD_POKEMON_EX:
			case CARD_POKEMON_BASIC:
			case CARD_POKEMON_EVO:
				enterOuterAlt(_localctx, 1);
				{
				setState(1104);
				pokemonCard();
				}
				break;
			case CARD_SUPPORTER:
			case CARD_ITEM:
			case CARD_TOOL:
			case CARD_STADIUM:
			case T_SWITCH:
			case T_SCRAMBLE_SWITCH:
			case T_PRIME_CATCHER:
			case T_BOSS_ORDERS:
				enterOuterAlt(_localctx, 2);
				{
				setState(1105);
				trainerCard();
				}
				break;
			case CARD_BASIC_ENERGY:
			case CARD_SPECIAL_ENERGY:
				enterOuterAlt(_localctx, 3);
				{
				setState(1106);
				energyCard();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PokemonCardContext extends ParserRuleContext {
		public TerminalNode CARD_POKEMON_BASIC() { return getToken(PokemonTCGParser.CARD_POKEMON_BASIC, 0); }
		public TerminalNode CARD_POKEMON_EVO() { return getToken(PokemonTCGParser.CARD_POKEMON_EVO, 0); }
		public TerminalNode CARD_POKEMON_EX() { return getToken(PokemonTCGParser.CARD_POKEMON_EX, 0); }
		public PokemonCardContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_pokemonCard; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterPokemonCard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitPokemonCard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitPokemonCard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PokemonCardContext pokemonCard() throws RecognitionException {
		PokemonCardContext _localctx = new PokemonCardContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_pokemonCard);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1109);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 56L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TrainerCardContext extends ParserRuleContext {
		public TerminalNode CARD_SUPPORTER() { return getToken(PokemonTCGParser.CARD_SUPPORTER, 0); }
		public TerminalNode CARD_ITEM() { return getToken(PokemonTCGParser.CARD_ITEM, 0); }
		public TerminalNode CARD_TOOL() { return getToken(PokemonTCGParser.CARD_TOOL, 0); }
		public TerminalNode CARD_STADIUM() { return getToken(PokemonTCGParser.CARD_STADIUM, 0); }
		public TerminalNode T_SWITCH() { return getToken(PokemonTCGParser.T_SWITCH, 0); }
		public TerminalNode T_SCRAMBLE_SWITCH() { return getToken(PokemonTCGParser.T_SCRAMBLE_SWITCH, 0); }
		public TerminalNode T_PRIME_CATCHER() { return getToken(PokemonTCGParser.T_PRIME_CATCHER, 0); }
		public TerminalNode T_BOSS_ORDERS() { return getToken(PokemonTCGParser.T_BOSS_ORDERS, 0); }
		public TrainerCardContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_trainerCard; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterTrainerCard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitTrainerCard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitTrainerCard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TrainerCardContext trainerCard() throws RecognitionException {
		TrainerCardContext _localctx = new TrainerCardContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_trainerCard);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1111);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 16320L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnergyCardContext extends ParserRuleContext {
		public TerminalNode CARD_BASIC_ENERGY() { return getToken(PokemonTCGParser.CARD_BASIC_ENERGY, 0); }
		public TerminalNode CARD_SPECIAL_ENERGY() { return getToken(PokemonTCGParser.CARD_SPECIAL_ENERGY, 0); }
		public EnergyCardContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_energyCard; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterEnergyCard(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitEnergyCard(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitEnergyCard(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnergyCardContext energyCard() throws RecognitionException {
		EnergyCardContext _localctx = new EnergyCardContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_energyCard);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1113);
			_la = _input.LA(1);
			if ( !(_la==CARD_BASIC_ENERGY || _la==CARD_SPECIAL_ENERGY) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PlayerNameContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(PokemonTCGParser.ID, 0); }
		public PlayerNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_playerName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterPlayerName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitPlayerName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitPlayerName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PlayerNameContext playerName() throws RecognitionException {
		PlayerNameContext _localctx = new PlayerNameContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_playerName);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1115);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AttackOrAbilityNameContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(PokemonTCGParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(PokemonTCGParser.ID, i);
		}
		public List<TerminalNode> ATTACK_WORD() { return getTokens(PokemonTCGParser.ATTACK_WORD); }
		public TerminalNode ATTACK_WORD(int i) {
			return getToken(PokemonTCGParser.ATTACK_WORD, i);
		}
		public List<TerminalNode> METAL() { return getTokens(PokemonTCGParser.METAL); }
		public TerminalNode METAL(int i) {
			return getToken(PokemonTCGParser.METAL, i);
		}
		public List<TerminalNode> THE() { return getTokens(PokemonTCGParser.THE); }
		public TerminalNode THE(int i) {
			return getToken(PokemonTCGParser.THE, i);
		}
		public List<TerminalNode> OF() { return getTokens(PokemonTCGParser.OF); }
		public TerminalNode OF(int i) {
			return getToken(PokemonTCGParser.OF, i);
		}
		public List<TerminalNode> IN() { return getTokens(PokemonTCGParser.IN); }
		public TerminalNode IN(int i) {
			return getToken(PokemonTCGParser.IN, i);
		}
		public List<TerminalNode> ATTACK_LABEL() { return getTokens(PokemonTCGParser.ATTACK_LABEL); }
		public TerminalNode ATTACK_LABEL(int i) {
			return getToken(PokemonTCGParser.ATTACK_LABEL, i);
		}
		public AttackOrAbilityNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_attackOrAbilityName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterAttackOrAbilityName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitAttackOrAbilityName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitAttackOrAbilityName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AttackOrAbilityNameContext attackOrAbilityName() throws RecognitionException {
		AttackOrAbilityNameContext _localctx = new AttackOrAbilityNameContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_attackOrAbilityName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1118); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(1117);
				_la = _input.LA(1);
				if ( !(((((_la - 56)) & ~0x3f) == 0 && ((1L << (_la - 56)) & 576460752303425665L) != 0) || ((((_la - 131)) & ~0x3f) == 0 && ((1L << (_la - 131)) & 49153L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				}
				setState(1120); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( ((((_la - 56)) & ~0x3f) == 0 && ((1L << (_la - 56)) & 576460752303425665L) != 0) || ((((_la - 131)) & ~0x3f) == 0 && ((1L << (_la - 131)) & 49153L) != 0) );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EnergyTypeContext extends ParserRuleContext {
		public TerminalNode GRASS() { return getToken(PokemonTCGParser.GRASS, 0); }
		public TerminalNode FIGHTING() { return getToken(PokemonTCGParser.FIGHTING, 0); }
		public TerminalNode DARKNESS() { return getToken(PokemonTCGParser.DARKNESS, 0); }
		public TerminalNode PSYCHIC() { return getToken(PokemonTCGParser.PSYCHIC, 0); }
		public TerminalNode METAL() { return getToken(PokemonTCGParser.METAL, 0); }
		public TerminalNode FIRE() { return getToken(PokemonTCGParser.FIRE, 0); }
		public TerminalNode WATER() { return getToken(PokemonTCGParser.WATER, 0); }
		public TerminalNode LIGHTNING() { return getToken(PokemonTCGParser.LIGHTNING, 0); }
		public EnergyTypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_energyType; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).enterEnergyType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof PokemonTCGListener ) ((PokemonTCGListener)listener).exitEnergyType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof PokemonTCGVisitor ) return ((PokemonTCGVisitor<? extends T>)visitor).visitEnergyType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EnergyTypeContext energyType() throws RecognitionException {
		EnergyTypeContext _localctx = new EnergyTypeContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_energyType);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1122);
			_la = _input.LA(1);
			if ( !(((((_la - 127)) & ~0x3f) == 0 && ((1L << (_la - 127)) & 255L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0095\u0465\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007"+
		"\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007"+
		"\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007"+
		"\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007"+
		"\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007"+
		",\u0002-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u0007"+
		"1\u00022\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u0007"+
		"6\u00027\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007"+
		";\u0002<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007"+
		"@\u0001\u0000\u0001\u0000\u0004\u0000\u0085\b\u0000\u000b\u0000\f\u0000"+
		"\u0086\u0001\u0000\u0003\u0000\u008a\b\u0000\u0001\u0000\u0001\u0000\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0004\u0001\u0091\b\u0001\u000b\u0001\f"+
		"\u0001\u0092\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002"+
		"\u009f\b\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u00d7\b\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003"+
		"\t\u00e2\b\t\u0001\t\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0003\n\u00ed\b\n\u0001\n\u0001\n\u0001\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0005\u000b\u00f5\b\u000b\n\u000b\f\u000b\u00f8\t\u000b"+
		"\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003"+
		"\r\u0114\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e"+
		"\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u012a\b\u000e\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f"+
		"\u0132\b\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f"+
		"\u0001\u000f\u0001\u000f\u0001\u000f\u0001\u000f\u0003\u000f\u013d\b\u000f"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0003\u0010"+
		"\u014a\b\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0003\u0011\u015a\b\u0011\u0001\u0011"+
		"\u0001\u0011\u0001\u0011\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012"+
		"\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0012\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013"+
		"\u0180\b\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014"+
		"\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0005\u0014"+
		"\u018c\b\u0014\n\u0014\f\u0014\u018f\t\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u0197\b\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003"+
		"\u0015\u01a5\b\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u01af\b\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001"+
		"\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0018\u0001"+
		"\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001"+
		"\u0018\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0003\u001a\u01ce"+
		"\b\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0001\u001a\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001"+
		"\u001b\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0003\u001c\u01e8\b\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0003\u001d\u01fa\b\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0001"+
		"\u001d\u0001\u001e\u0003\u001e\u0207\b\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001e\u0001\u001f\u0001"+
		"\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001 \u0001 \u0001"+
		" \u0001 \u0001 \u0001 \u0001 \u0001 \u0001 \u0001!\u0001!\u0001!\u0001"+
		"!\u0001!\u0001!\u0001!\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\""+
		"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001\"\u0001"+
		"\"\u0001\"\u0001\"\u0003\"\u0237\b\"\u0001#\u0003#\u023a\b#\u0001#\u0001"+
		"#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0003"+
		"#\u0247\b#\u0001#\u0001#\u0001#\u0001#\u0001#\u0001#\u0003#\u024f\b#\u0001"+
		"#\u0001#\u0003#\u0253\b#\u0001#\u0001#\u0001$\u0003$\u0258\b$\u0001$\u0001"+
		"$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0003$\u0263\b$\u0001"+
		"$\u0001$\u0001$\u0001%\u0003%\u0269\b%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0001%\u0001%\u0001%\u0003%\u0276\b%\u0001%\u0001"+
		"%\u0001%\u0001%\u0001%\u0003%\u027d\b%\u0001%\u0001%\u0001%\u0001%\u0001"+
		"%\u0001%\u0003%\u0285\b%\u0001&\u0003&\u0288\b&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0003&\u028f\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0003&\u0299\b&\u0001&\u0001&\u0001&\u0001&\u0001&\u0003&\u02a0"+
		"\b&\u0001&\u0001&\u0001\'\u0003\'\u02a5\b\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u02b2"+
		"\b\'\u0001\'\u0001\'\u0001\'\u0001(\u0003(\u02b8\b(\u0001(\u0001(\u0001"+
		"(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0001(\u0003(\u02c5"+
		"\b(\u0001(\u0001(\u0001(\u0001)\u0003)\u02cb\b)\u0001)\u0001)\u0001)\u0001"+
		")\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001)\u0001"+
		"*\u0003*\u02db\b*\u0001*\u0001*\u0001*\u0001*\u0001*\u0003*\u02e2\b*\u0001"+
		"*\u0001*\u0001*\u0003*\u02e7\b*\u0001*\u0001*\u0001*\u0001*\u0001*\u0001"+
		"*\u0003*\u02ef\b*\u0001*\u0001*\u0001*\u0001+\u0003+\u02f5\b+\u0001+\u0001"+
		"+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001+\u0001,\u0003"+
		",\u0302\b,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0003,\u030d\b,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001,\u0001,\u0001,\u0003,\u031c\b,\u0001-\u0003-\u031f"+
		"\b-\u0001-\u0001-\u0001-\u0001-\u0001-\u0003-\u0326\b-\u0001-\u0001-\u0001"+
		"-\u0001-\u0001.\u0001.\u0001/\u0003/\u032f\b/\u0001/\u0001/\u0001/\u0001"+
		"/\u0001/\u0001/\u0001/\u00010\u00030\u0339\b0\u00010\u00010\u00010\u0001"+
		"0\u00010\u00010\u00010\u00010\u00011\u00031\u0344\b1\u00011\u00011\u0001"+
		"1\u00011\u00012\u00032\u034b\b2\u00012\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00032\u0354\b2\u00012\u00012\u00012\u00012\u00012\u00012\u0003"+
		"2\u035c\b2\u00012\u00012\u00012\u00012\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00032\u0368\b2\u00012\u00012\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00032\u0372\b2\u00012\u00012\u00012\u00012\u00032\u0378\b2\u0001"+
		"2\u00012\u00012\u00012\u00012\u00032\u037f\b2\u00012\u00012\u00012\u0001"+
		"2\u00012\u00012\u00012\u00012\u00032\u0389\b2\u00012\u00012\u00012\u0001"+
		"2\u00012\u00012\u00012\u00032\u0392\b2\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00012\u00012\u00032\u039c\b2\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00032\u03a4\b2\u00012\u00012\u00012\u00012\u00012\u00032\u03ab"+
		"\b2\u00012\u00012\u00012\u00012\u00012\u00012\u00032\u03b3\b2\u00012\u0001"+
		"2\u00012\u00012\u00012\u00032\u03ba\b2\u00012\u00012\u00012\u00012\u0001"+
		"2\u00012\u00032\u03c2\b2\u00012\u00012\u00012\u00012\u00032\u03c8\b2\u0001"+
		"3\u00033\u03cb\b3\u00013\u00013\u00013\u00014\u00034\u03d1\b4\u00014\u0001"+
		"4\u00014\u00014\u00014\u00015\u00015\u00015\u00055\u03db\b5\n5\f5\u03de"+
		"\t5\u00016\u00016\u00016\u00016\u00056\u03e4\b6\n6\f6\u03e7\t6\u00017"+
		"\u00047\u03ea\b7\u000b7\f7\u03eb\u00018\u00018\u00018\u00018\u00018\u0005"+
		"8\u03f3\b8\n8\f8\u03f6\t8\u00018\u00018\u00018\u00018\u00018\u00058\u03fd"+
		"\b8\n8\f8\u0400\t8\u00018\u00018\u00018\u00018\u00018\u00058\u0407\b8"+
		"\n8\f8\u040a\t8\u00018\u00018\u00018\u00018\u00018\u00058\u0411\b8\n8"+
		"\f8\u0414\t8\u00018\u00018\u00018\u00018\u00018\u00058\u041b\b8\n8\f8"+
		"\u041e\t8\u00018\u00018\u00018\u00018\u00018\u00058\u0425\b8\n8\f8\u0428"+
		"\t8\u00018\u00018\u00018\u00018\u00018\u00058\u042f\b8\n8\f8\u0432\t8"+
		"\u00018\u00018\u00018\u00018\u00018\u00058\u0439\b8\n8\f8\u043c\t8\u0001"+
		"8\u00018\u00018\u00018\u00018\u00058\u0443\b8\n8\f8\u0446\t8\u00038\u0448"+
		"\b8\u00019\u00019\u00019\u00019\u00019\u00039\u044f\b9\u0001:\u0001:\u0001"+
		":\u0003:\u0454\b:\u0001;\u0001;\u0001<\u0001<\u0001=\u0001=\u0001>\u0001"+
		">\u0001?\u0004?\u045f\b?\u000b?\f?\u0460\u0001@\u0001@\u0001@\u0001\u03eb"+
		"\u0000A\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018"+
		"\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprtvxz|~\u0080"+
		"\u0000\u0015\u0001\u0000NO\u0001\u0000UV\u0002\u0000##\u0090\u0090\u0001"+
		"\u0000\u001f \u0001\u0000\u001b\u001c\u0002\u0000__wx\u0001\u0000EF\u0001"+
		"\u0000{|\u0001\u0000uv\u0001\u0000LM\u0001\u0000[\\\u0001\u0000cg\u0002"+
		"\u0000rrzz\u0003\u0000``rrzz\u0004\u0000``rrttzz\u0002\u0000\u0019\u0019"+
		"\u0093\u0093\u0001\u0000\u0003\u0005\u0001\u0000\u0006\r\u0001\u0000\u0001"+
		"\u0002\u0006\u000088??CCss\u0083\u0083\u0091\u0092\u0001\u0000\u007f\u0086"+
		"\u04be\u0000\u0082\u0001\u0000\u0000\u0000\u0002\u008d\u0001\u0000\u0000"+
		"\u0000\u0004\u009e\u0001\u0000\u0000\u0000\u0006\u00a0\u0001\u0000\u0000"+
		"\u0000\b\u00ab\u0001\u0000\u0000\u0000\n\u00b3\u0001\u0000\u0000\u0000"+
		"\f\u00bb\u0001\u0000\u0000\u0000\u000e\u00c6\u0001\u0000\u0000\u0000\u0010"+
		"\u00cd\u0001\u0000\u0000\u0000\u0012\u00d2\u0001\u0000\u0000\u0000\u0014"+
		"\u00e6\u0001\u0000\u0000\u0000\u0016\u00f1\u0001\u0000\u0000\u0000\u0018"+
		"\u00f9\u0001\u0000\u0000\u0000\u001a\u0113\u0001\u0000\u0000\u0000\u001c"+
		"\u0129\u0001\u0000\u0000\u0000\u001e\u013c\u0001\u0000\u0000\u0000 \u013e"+
		"\u0001\u0000\u0000\u0000\"\u014e\u0001\u0000\u0000\u0000$\u015e\u0001"+
		"\u0000\u0000\u0000&\u017f\u0001\u0000\u0000\u0000(\u0181\u0001\u0000\u0000"+
		"\u0000*\u01ae\u0001\u0000\u0000\u0000,\u01b0\u0001\u0000\u0000\u0000."+
		"\u01b6\u0001\u0000\u0000\u00000\u01bb\u0001\u0000\u0000\u00002\u01c3\u0001"+
		"\u0000\u0000\u00004\u01cd\u0001\u0000\u0000\u00006\u01d8\u0001\u0000\u0000"+
		"\u00008\u01e7\u0001\u0000\u0000\u0000:\u01f9\u0001\u0000\u0000\u0000<"+
		"\u0206\u0001\u0000\u0000\u0000>\u020f\u0001\u0000\u0000\u0000@\u0215\u0001"+
		"\u0000\u0000\u0000B\u021e\u0001\u0000\u0000\u0000D\u0236\u0001\u0000\u0000"+
		"\u0000F\u0239\u0001\u0000\u0000\u0000H\u0257\u0001\u0000\u0000\u0000J"+
		"\u0284\u0001\u0000\u0000\u0000L\u0287\u0001\u0000\u0000\u0000N\u02a4\u0001"+
		"\u0000\u0000\u0000P\u02b7\u0001\u0000\u0000\u0000R\u02ca\u0001\u0000\u0000"+
		"\u0000T\u02da\u0001\u0000\u0000\u0000V\u02f4\u0001\u0000\u0000\u0000X"+
		"\u031b\u0001\u0000\u0000\u0000Z\u031e\u0001\u0000\u0000\u0000\\\u032b"+
		"\u0001\u0000\u0000\u0000^\u032e\u0001\u0000\u0000\u0000`\u0338\u0001\u0000"+
		"\u0000\u0000b\u0343\u0001\u0000\u0000\u0000d\u03c7\u0001\u0000\u0000\u0000"+
		"f\u03ca\u0001\u0000\u0000\u0000h\u03d0\u0001\u0000\u0000\u0000j\u03d7"+
		"\u0001\u0000\u0000\u0000l\u03df\u0001\u0000\u0000\u0000n\u03e9\u0001\u0000"+
		"\u0000\u0000p\u0447\u0001\u0000\u0000\u0000r\u044e\u0001\u0000\u0000\u0000"+
		"t\u0453\u0001\u0000\u0000\u0000v\u0455\u0001\u0000\u0000\u0000x\u0457"+
		"\u0001\u0000\u0000\u0000z\u0459\u0001\u0000\u0000\u0000|\u045b\u0001\u0000"+
		"\u0000\u0000~\u045e\u0001\u0000\u0000\u0000\u0080\u0462\u0001\u0000\u0000"+
		"\u0000\u0082\u0084\u0003\u0002\u0001\u0000\u0083\u0085\u0003\u0016\u000b"+
		"\u0000\u0084\u0083\u0001\u0000\u0000\u0000\u0085\u0086\u0001\u0000\u0000"+
		"\u0000\u0086\u0084\u0001\u0000\u0000\u0000\u0086\u0087\u0001\u0000\u0000"+
		"\u0000\u0087\u0089\u0001\u0000\u0000\u0000\u0088\u008a\u0003p8\u0000\u0089"+
		"\u0088\u0001\u0000\u0000\u0000\u0089\u008a\u0001\u0000\u0000\u0000\u008a"+
		"\u008b\u0001\u0000\u0000\u0000\u008b\u008c\u0005\u0000\u0000\u0001\u008c"+
		"\u0001\u0001\u0000\u0000\u0000\u008d\u008e\u0005\u000e\u0000\u0000\u008e"+
		"\u0090\u0005\u0093\u0000\u0000\u008f\u0091\u0003\u0004\u0002\u0000\u0090"+
		"\u008f\u0001\u0000\u0000\u0000\u0091\u0092\u0001\u0000\u0000\u0000\u0092"+
		"\u0090\u0001\u0000\u0000\u0000\u0092\u0093\u0001\u0000\u0000\u0000\u0093"+
		"\u0003\u0001\u0000\u0000\u0000\u0094\u009f\u0003\u0006\u0003\u0000\u0095"+
		"\u009f\u0003\b\u0004\u0000\u0096\u009f\u0003\n\u0005\u0000\u0097\u009f"+
		"\u0003\f\u0006\u0000\u0098\u009f\u0003\u000e\u0007\u0000\u0099\u009f\u0003"+
		"\u0010\b\u0000\u009a\u009f\u0003\u0012\t\u0000\u009b\u009f\u0003F#\u0000"+
		"\u009c\u009f\u0003f3\u0000\u009d\u009f\u0003\u0014\n\u0000\u009e\u0094"+
		"\u0001\u0000\u0000\u0000\u009e\u0095\u0001\u0000\u0000\u0000\u009e\u0096"+
		"\u0001\u0000\u0000\u0000\u009e\u0097\u0001\u0000\u0000\u0000\u009e\u0098"+
		"\u0001\u0000\u0000\u0000\u009e\u0099\u0001\u0000\u0000\u0000\u009e\u009a"+
		"\u0001\u0000\u0000\u0000\u009e\u009b\u0001\u0000\u0000\u0000\u009e\u009c"+
		"\u0001\u0000\u0000\u0000\u009e\u009d\u0001\u0000\u0000\u0000\u009f\u0005"+
		"\u0001\u0000\u0000\u0000\u00a0\u00a1\u0003|>\u0000\u00a1\u00a2\u0005$"+
		"\u0000\u0000\u00a2\u00a3\u0007\u0000\u0000\u0000\u00a3\u00a4\u00057\u0000"+
		"\u0000\u00a4\u00a5\u00058\u0000\u0000\u00a5\u00a6\u0005P\u0000\u0000\u00a6"+
		"\u00a7\u0005Q\u0000\u0000\u00a7\u00a8\u0005R\u0000\u0000\u00a8\u00a9\u0005"+
		"\u0089\u0000\u0000\u00a9\u00aa\u0005\u0093\u0000\u0000\u00aa\u0007\u0001"+
		"\u0000\u0000\u0000\u00ab\u00ac\u0003|>\u0000\u00ac\u00ad\u0005%\u0000"+
		"\u0000\u00ad\u00ae\u00058\u0000\u0000\u00ae\u00af\u0005Q\u0000\u0000\u00af"+
		"\u00b0\u0005S\u0000\u0000\u00b0\u00b1\u0005\u0089\u0000\u0000\u00b1\u00b2"+
		"\u0005\u0093\u0000\u0000\u00b2\t\u0001\u0000\u0000\u0000\u00b3\u00b4\u0003"+
		"|>\u0000\u00b4\u00b5\u0005&\u0000\u0000\u00b5\u00b6\u00059\u0000\u0000"+
		"\u00b6\u00b7\u0005T\u0000\u0000\u00b7\u00b8\u0007\u0001\u0000\u0000\u00b8"+
		"\u00b9\u0005\u0089\u0000\u0000\u00b9\u00ba\u0005\u0093\u0000\u0000\u00ba"+
		"\u000b\u0001\u0000\u0000\u0000\u00bb\u00bc\u0003|>\u0000\u00bc\u00bd\u0005"+
		"\u001a\u0000\u0000\u00bd\u00be\u0005\u0090\u0000\u0000\u00be\u00bf\u0005"+
		"\u001c\u0000\u0000\u00bf\u00c0\u00057\u0000\u0000\u00c0\u00c1\u00058\u0000"+
		"\u0000\u00c1\u00c2\u0005P\u0000\u0000\u00c2\u00c3\u0005W\u0000\u0000\u00c3"+
		"\u00c4\u0005\u0089\u0000\u0000\u00c4\u00c5\u0005\u0093\u0000\u0000\u00c5"+
		"\r\u0001\u0000\u0000\u0000\u00c6\u00c7\u0003|>\u0000\u00c7\u00c8\u0005"+
		",\u0000\u0000\u00c8\u00c9\u0007\u0002\u0000\u0000\u00c9\u00ca\u0007\u0003"+
		"\u0000\u0000\u00ca\u00cb\u0005\u0089\u0000\u0000\u00cb\u00cc\u0005\u0093"+
		"\u0000\u0000\u00cc\u000f\u0001\u0000\u0000\u0000\u00cd\u00ce\u0005\u0087"+
		"\u0000\u0000\u00ce\u00cf\u0005}\u0000\u0000\u00cf\u00d0\u0005\u0090\u0000"+
		"\u0000\u00d0\u00d1\u0005\u0093\u0000\u0000\u00d1\u0011\u0001\u0000\u0000"+
		"\u0000\u00d2\u00d3\u0003|>\u0000\u00d3\u00d4\u0005\u001a\u0000\u0000\u00d4"+
		"\u00d6\u0005\u0090\u0000\u0000\u00d5\u00d7\u0005E\u0000\u0000\u00d6\u00d5"+
		"\u0001\u0000\u0000\u0000\u00d6\u00d7\u0001\u0000\u0000\u0000\u00d7\u00d8"+
		"\u0001\u0000\u0000\u0000\u00d8\u00e1\u0007\u0004\u0000\u0000\u00d9\u00da"+
		"\u0005D\u0000\u0000\u00da\u00db\u0003|>\u0000\u00db\u00dc\u0005,\u0000"+
		"\u0000\u00dc\u00dd\u0005I\u0000\u0000\u00dd\u00de\u0005J\u0000\u0000\u00de"+
		"\u00df\u0005\u0090\u0000\u0000\u00df\u00e0\u0005\u001f\u0000\u0000\u00e0"+
		"\u00e2\u0001\u0000\u0000\u0000\u00e1\u00d9\u0001\u0000\u0000\u0000\u00e1"+
		"\u00e2\u0001\u0000\u0000\u0000\u00e2\u00e3\u0001\u0000\u0000\u0000\u00e3"+
		"\u00e4\u0005\u0089\u0000\u0000\u00e4\u00e5\u0005\u0093\u0000\u0000\u00e5"+
		"\u0013\u0001\u0000\u0000\u0000\u00e6\u00e7\u0003|>\u0000\u00e7\u00e8\u0005"+
		"\'\u0000\u0000\u00e8\u00ec\u0003t:\u0000\u00e9\u00ea\u00059\u0000\u0000"+
		"\u00ea\u00eb\u00058\u0000\u0000\u00eb\u00ed\u0007\u0005\u0000\u0000\u00ec"+
		"\u00e9\u0001\u0000\u0000\u0000\u00ec\u00ed\u0001\u0000\u0000\u0000\u00ed"+
		"\u00ee\u0001\u0000\u0000\u0000\u00ee\u00ef\u0005\u0089\u0000\u0000\u00ef"+
		"\u00f0\u0005\u0093\u0000\u0000\u00f0\u0015\u0001\u0000\u0000\u0000\u00f1"+
		"\u00f6\u0003\u0018\f\u0000\u00f2\u00f5\u0003\u001a\r\u0000\u00f3\u00f5"+
		"\u0003l6\u0000\u00f4\u00f2\u0001\u0000\u0000\u0000\u00f4\u00f3\u0001\u0000"+
		"\u0000\u0000\u00f5\u00f8\u0001\u0000\u0000\u0000\u00f6\u00f4\u0001\u0000"+
		"\u0000\u0000\u00f6\u00f7\u0001\u0000\u0000\u0000\u00f7\u0017\u0001\u0000"+
		"\u0000\u0000\u00f8\u00f6\u0001\u0000\u0000\u0000\u00f9\u00fa\u0003|>\u0000"+
		"\u00fa\u00fb\u0005\u008f\u0000\u0000\u00fb\u00fc\u0005\u000f\u0000\u0000"+
		"\u00fc\u00fd\u0005\u0093\u0000\u0000\u00fd\u0019\u0001\u0000\u0000\u0000"+
		"\u00fe\u0114\u0003\u001c\u000e\u0000\u00ff\u0114\u0003\u001e\u000f\u0000"+
		"\u0100\u0114\u0003 \u0010\u0000\u0101\u0114\u0003\"\u0011\u0000\u0102"+
		"\u0114\u0003$\u0012\u0000\u0103\u0114\u0003&\u0013\u0000\u0104\u0114\u0003"+
		"(\u0014\u0000\u0105\u0114\u0003,\u0016\u0000\u0106\u0114\u0003.\u0017"+
		"\u0000\u0107\u0114\u00030\u0018\u0000\u0108\u0114\u00032\u0019\u0000\u0109"+
		"\u0114\u00034\u001a\u0000\u010a\u0114\u00036\u001b\u0000\u010b\u0114\u0003"+
		"8\u001c\u0000\u010c\u0114\u0003:\u001d\u0000\u010d\u0114\u0003<\u001e"+
		"\u0000\u010e\u0114\u0003>\u001f\u0000\u010f\u0114\u0003@ \u0000\u0110"+
		"\u0114\u0003h4\u0000\u0111\u0114\u0003B!\u0000\u0112\u0114\u0003D\"\u0000"+
		"\u0113\u00fe\u0001\u0000\u0000\u0000\u0113\u00ff\u0001\u0000\u0000\u0000"+
		"\u0113\u0100\u0001\u0000\u0000\u0000\u0113\u0101\u0001\u0000\u0000\u0000"+
		"\u0113\u0102\u0001\u0000\u0000\u0000\u0113\u0103\u0001\u0000\u0000\u0000"+
		"\u0113\u0104\u0001\u0000\u0000\u0000\u0113\u0105\u0001\u0000\u0000\u0000"+
		"\u0113\u0106\u0001\u0000\u0000\u0000\u0113\u0107\u0001\u0000\u0000\u0000"+
		"\u0113\u0108\u0001\u0000\u0000\u0000\u0113\u0109\u0001\u0000\u0000\u0000"+
		"\u0113\u010a\u0001\u0000\u0000\u0000\u0113\u010b\u0001\u0000\u0000\u0000"+
		"\u0113\u010c\u0001\u0000\u0000\u0000\u0113\u010d\u0001\u0000\u0000\u0000"+
		"\u0113\u010e\u0001\u0000\u0000\u0000\u0113\u010f\u0001\u0000\u0000\u0000"+
		"\u0113\u0110\u0001\u0000\u0000\u0000\u0113\u0111\u0001\u0000\u0000\u0000"+
		"\u0113\u0112\u0001\u0000\u0000\u0000\u0114\u001b\u0001\u0000\u0000\u0000"+
		"\u0115\u0116\u0003|>\u0000\u0116\u0117\u0005\u001a\u0000\u0000\u0117\u0118"+
		"\u0005#\u0000\u0000\u0118\u0119\u0005\u001b\u0000\u0000\u0119\u011a\u0005"+
		"\u0089\u0000\u0000\u011a\u011b\u0005\u0093\u0000\u0000\u011b\u012a\u0001"+
		"\u0000\u0000\u0000\u011c\u011d\u0003|>\u0000\u011d\u011e\u0005\u001a\u0000"+
		"\u0000\u011e\u011f\u0005\u0090\u0000\u0000\u011f\u0120\u0005\u001c\u0000"+
		"\u0000\u0120\u0121\u0005\u0089\u0000\u0000\u0121\u0122\u0005\u0093\u0000"+
		"\u0000\u0122\u012a\u0001\u0000\u0000\u0000\u0123\u0124\u0003|>\u0000\u0124"+
		"\u0125\u0005\u001a\u0000\u0000\u0125\u0126\u0003t:\u0000\u0126\u0127\u0005"+
		"\u0089\u0000\u0000\u0127\u0128\u0005\u0093\u0000\u0000\u0128\u012a\u0001"+
		"\u0000\u0000\u0000\u0129\u0115\u0001\u0000\u0000\u0000\u0129\u011c\u0001"+
		"\u0000\u0000\u0000\u0129\u0123\u0001\u0000\u0000\u0000\u012a\u001d\u0001"+
		"\u0000\u0000\u0000\u012b\u012c\u0003|>\u0000\u012c\u012d\u0005\'\u0000"+
		"\u0000\u012d\u0131\u0003t:\u0000\u012e\u012f\u00059\u0000\u0000\u012f"+
		"\u0130\u00058\u0000\u0000\u0130\u0132\u0007\u0005\u0000\u0000\u0131\u012e"+
		"\u0001\u0000\u0000\u0000\u0131\u0132\u0001\u0000\u0000\u0000\u0132\u0133"+
		"\u0001\u0000\u0000\u0000\u0133\u0134\u0005\u0089\u0000\u0000\u0134\u0135"+
		"\u0005\u0093\u0000\u0000\u0135\u013d\u0001\u0000\u0000\u0000\u0136\u0137"+
		"\u0003|>\u0000\u0137\u0138\u0005\'\u0000\u0000\u0138\u0139\u0003t:\u0000"+
		"\u0139\u013a\u0005\u0089\u0000\u0000\u013a\u013b\u0005\u0093\u0000\u0000"+
		"\u013b\u013d\u0001\u0000\u0000\u0000\u013c\u012b\u0001\u0000\u0000\u0000"+
		"\u013c\u0136\u0001\u0000\u0000\u0000\u013d\u001f\u0001\u0000\u0000\u0000"+
		"\u013e\u013f\u0003|>\u0000\u013f\u0140\u0005(\u0000\u0000\u0140\u0141"+
		"\u0003t:\u0000\u0141\u0142\u00059\u0000\u0000\u0142\u0149\u0003r9\u0000"+
		"\u0143\u0144\u0005?\u0000\u0000\u0144\u0145\u00058\u0000\u0000\u0145\u014a"+
		"\u0005w\u0000\u0000\u0146\u0147\u0005:\u0000\u0000\u0147\u0148\u00058"+
		"\u0000\u0000\u0148\u014a\u0005_\u0000\u0000\u0149\u0143\u0001\u0000\u0000"+
		"\u0000\u0149\u0146\u0001\u0000\u0000\u0000\u014a\u014b\u0001\u0000\u0000"+
		"\u0000\u014b\u014c\u0005\u0089\u0000\u0000\u014c\u014d\u0005\u0093\u0000"+
		"\u0000\u014d!\u0001\u0000\u0000\u0000\u014e\u014f\u0003|>\u0000\u014f"+
		"\u0150\u0005)\u0000\u0000\u0150\u0151\u0003t:\u0000\u0151\u0152\u0005"+
		"9\u0000\u0000\u0152\u0159\u0003t:\u0000\u0153\u0154\u0005?\u0000\u0000"+
		"\u0154\u0155\u00058\u0000\u0000\u0155\u015a\u0005w\u0000\u0000\u0156\u0157"+
		"\u0005:\u0000\u0000\u0157\u0158\u00058\u0000\u0000\u0158\u015a\u0005_"+
		"\u0000\u0000\u0159\u0153\u0001\u0000\u0000\u0000\u0159\u0156\u0001\u0000"+
		"\u0000\u0000\u015a\u015b\u0001\u0000\u0000\u0000\u015b\u015c\u0005\u0089"+
		"\u0000\u0000\u015c\u015d\u0005\u0093\u0000\u0000\u015d#\u0001\u0000\u0000"+
		"\u0000\u015e\u015f\u0003|>\u0000\u015f\u0160\u0005*\u0000\u0000\u0160"+
		"\u0161\u0003t:\u0000\u0161\u0162\u00059\u0000\u0000\u0162\u0163\u0005"+
		"8\u0000\u0000\u0163\u0164\u0005_\u0000\u0000\u0164\u0165\u0005\u0089\u0000"+
		"\u0000\u0165\u0166\u0005\u0093\u0000\u0000\u0166%\u0001\u0000\u0000\u0000"+
		"\u0167\u0168\u0003|>\u0000\u0168\u0169\u0005\'\u0000\u0000\u0169\u016a"+
		"\u0005\n\u0000\u0000\u016a\u016b\u0005\u0089\u0000\u0000\u016b\u016c\u0005"+
		"\u0093\u0000\u0000\u016c\u0180\u0001\u0000\u0000\u0000\u016d\u016e\u0003"+
		"|>\u0000\u016e\u016f\u0005\'\u0000\u0000\u016f\u0170\u0005\u000b\u0000"+
		"\u0000\u0170\u0171\u0005\u0089\u0000\u0000\u0171\u0172\u0005\u0093\u0000"+
		"\u0000\u0172\u0180\u0001\u0000\u0000\u0000\u0173\u0174\u0003|>\u0000\u0174"+
		"\u0175\u0005\'\u0000\u0000\u0175\u0176\u0005\f\u0000\u0000\u0176\u0177"+
		"\u0005\u0089\u0000\u0000\u0177\u0178\u0005\u0093\u0000\u0000\u0178\u0180"+
		"\u0001\u0000\u0000\u0000\u0179\u017a\u0003|>\u0000\u017a\u017b\u0005\'"+
		"\u0000\u0000\u017b\u017c\u0005\r\u0000\u0000\u017c\u017d\u0005\u0089\u0000"+
		"\u0000\u017d\u017e\u0005\u0093\u0000\u0000\u017e\u0180\u0001\u0000\u0000"+
		"\u0000\u017f\u0167\u0001\u0000\u0000\u0000\u017f\u016d\u0001\u0000\u0000"+
		"\u0000\u017f\u0173\u0001\u0000\u0000\u0000\u017f\u0179\u0001\u0000\u0000"+
		"\u0000\u0180\'\u0001\u0000\u0000\u0000\u0181\u0182\u0003r9\u0000\u0182"+
		"\u0183\u0005+\u0000\u0000\u0183\u0184\u0003~?\u0000\u0184\u0185\u0005"+
		":\u0000\u0000\u0185\u0186\u0003r9\u0000\u0186\u0187\u00057\u0000\u0000"+
		"\u0187\u0188\u0005\u0090\u0000\u0000\u0188\u018d\u0005\u001e\u0000\u0000"+
		"\u0189\u018a\u0005\u0089\u0000\u0000\u018a\u018c\u0003*\u0015\u0000\u018b"+
		"\u0189\u0001\u0000\u0000\u0000\u018c\u018f\u0001\u0000\u0000\u0000\u018d"+
		"\u018b\u0001\u0000\u0000\u0000\u018d\u018e\u0001\u0000\u0000\u0000\u018e"+
		"\u0190\u0001\u0000\u0000\u0000\u018f\u018d\u0001\u0000\u0000\u0000\u0190"+
		"\u0191\u0005\u0089\u0000\u0000\u0191\u0192\u0005\u0093\u0000\u0000\u0192"+
		")\u0001\u0000\u0000\u0000\u0193\u0194\u0003r9\u0000\u0194\u0196\u0005"+
		",\u0000\u0000\u0195\u0197\u0005\u0087\u0000\u0000\u0196\u0195\u0001\u0000"+
		"\u0000\u0000\u0196\u0197\u0001\u0000\u0000\u0000\u0197\u0198\u0001\u0000"+
		"\u0000\u0000\u0198\u0199\u0005\u0090\u0000\u0000\u0199\u019a\u0007\u0006"+
		"\u0000\u0000\u019a\u019b\u0005\u001e\u0000\u0000\u019b\u019c\u0005D\u0000"+
		"\u0000\u019c\u019d\u0005C\u0000\u0000\u019d\u019e\u0007\u0007\u0000\u0000"+
		"\u019e\u019f\u0003\u0080@\u0000\u019f\u01a0\u0007\b\u0000\u0000\u01a0"+
		"\u01af\u0001\u0000\u0000\u0000\u01a1\u01a2\u0003r9\u0000\u01a2\u01a4\u0005"+
		",\u0000\u0000\u01a3\u01a5\u0005\u0087\u0000\u0000\u01a4\u01a3\u0001\u0000"+
		"\u0000\u0000\u01a4\u01a5\u0001\u0000\u0000\u0000\u01a5\u01a6\u0001\u0000"+
		"\u0000\u0000\u01a6\u01a7\u0005\u0090\u0000\u0000\u01a7\u01a8\u0007\u0006"+
		"\u0000\u0000\u01a8\u01a9\u0005\u001e\u0000\u0000\u01a9\u01aa\u0005D\u0000"+
		"\u0000\u01aa\u01ab\u0005C\u0000\u0000\u01ab\u01ac\u0003\u0080@\u0000\u01ac"+
		"\u01ad\u0007\b\u0000\u0000\u01ad\u01af\u0001\u0000\u0000\u0000\u01ae\u0193"+
		"\u0001\u0000\u0000\u0000\u01ae\u01a1\u0001\u0000\u0000\u0000\u01af+\u0001"+
		"\u0000\u0000\u0000\u01b0\u01b1\u0003r9\u0000\u01b1\u01b2\u0005+\u0000"+
		"\u0000\u01b2\u01b3\u0003~?\u0000\u01b3\u01b4\u0005\u0089\u0000\u0000\u01b4"+
		"\u01b5\u0005\u0093\u0000\u0000\u01b5-\u0001\u0000\u0000\u0000\u01b6\u01b7"+
		"\u0003|>\u0000\u01b7\u01b8\u0005~\u0000\u0000\u01b8\u01b9\u0005\u0089"+
		"\u0000\u0000\u01b9\u01ba\u0005\u0093\u0000\u0000\u01ba/\u0001\u0000\u0000"+
		"\u0000\u01bb\u01bc\u0003|>\u0000\u01bc\u01bd\u0005,\u0000\u0000\u01bd"+
		"\u01be\u0007\u0002\u0000\u0000\u01be\u01bf\u0005\u001d\u0000\u0000\u01bf"+
		"\u01c0\u0007\u0004\u0000\u0000\u01c0\u01c1\u0005\u0089\u0000\u0000\u01c1"+
		"\u01c2\u0005\u0093\u0000\u0000\u01c21\u0001\u0000\u0000\u0000\u01c3\u01c4"+
		"\u0003r9\u0000\u01c4\u01c5\u0005;\u0000\u0000\u01c5\u01c6\u0005X\u0000"+
		"\u0000\u01c6\u01c7\u0005Y\u0000\u0000\u01c7\u01c8\u0005\u008c\u0000\u0000"+
		"\u01c8\u01c9\u0005\u0093\u0000\u0000\u01c93\u0001\u0000\u0000\u0000\u01ca"+
		"\u01cb\u0005#\u0000\u0000\u01cb\u01ce\u0005\u001b\u0000\u0000\u01cc\u01ce"+
		"\u0003t:\u0000\u01cd\u01ca\u0001\u0000\u0000\u0000\u01cd\u01cc\u0001\u0000"+
		"\u0000\u0000\u01ce\u01cf\u0001\u0000\u0000\u0000\u01cf\u01d0\u0005;\u0000"+
		"\u0000\u01d0\u01d1\u0005-\u0000\u0000\u01d1\u01d2\u00059\u0000\u0000\u01d2"+
		"\u01d3\u0003|>\u0000\u01d3\u01d4\u0005\u008f\u0000\u0000\u01d4\u01d5\u0005"+
		"W\u0000\u0000\u01d5\u01d6\u0005\u0089\u0000\u0000\u01d6\u01d7\u0005\u0093"+
		"\u0000\u0000\u01d75\u0001\u0000\u0000\u0000\u01d8\u01d9\u0003r9\u0000"+
		"\u01d9\u01da\u0005=\u0000\u0000\u01da\u01db\u0005>\u0000\u0000\u01db\u01dc"+
		"\u0005?\u0000\u0000\u01dc\u01dd\u00058\u0000\u0000\u01dd\u01de\u0005w"+
		"\u0000\u0000\u01de\u01df\u0005\u0089\u0000\u0000\u01df\u01e0\u0005\u0093"+
		"\u0000\u0000\u01e07\u0001\u0000\u0000\u0000\u01e1\u01e2\u0005\u0090\u0000"+
		"\u0000\u01e2\u01e3\u0005\u001c\u0000\u0000\u01e3\u01e8\u0005<\u0000\u0000"+
		"\u01e4\u01e5\u0003t:\u0000\u01e5\u01e6\u0005;\u0000\u0000\u01e6\u01e8"+
		"\u0001\u0000\u0000\u0000\u01e7\u01e1\u0001\u0000\u0000\u0000\u01e7\u01e4"+
		"\u0001\u0000\u0000\u0000\u01e8\u01e9\u0001\u0000\u0000\u0000\u01e9\u01ea"+
		"\u0005.\u0000\u0000\u01ea\u01eb\u0005@\u0000\u0000\u01eb\u01ec\u0003r"+
		"9\u0000\u01ec\u01ed\u0005\u0089\u0000\u0000\u01ed\u01ee\u0005\u0093\u0000"+
		"\u0000\u01ee9\u0001\u0000\u0000\u0000\u01ef\u01f0\u0005\u0090\u0000\u0000"+
		"\u01f0\u01f1\u0005\u001e\u0000\u0000\u01f1\u01f2\u0005\\\u0000\u0000\u01f2"+
		"\u01f3\u0005;\u0000\u0000\u01f3\u01fa\u00052\u0000\u0000\u01f4\u01f5\u0005"+
		"\u0090\u0000\u0000\u01f5\u01f6\u0005\u001e\u0000\u0000\u01f6\u01f7\u0005"+
		"[\u0000\u0000\u01f7\u01f8\u0005<\u0000\u0000\u01f8\u01fa\u00052\u0000"+
		"\u0000\u01f9\u01ef\u0001\u0000\u0000\u0000\u01f9\u01f4\u0001\u0000\u0000"+
		"\u0000\u01fa\u01fb\u0001\u0000\u0000\u0000\u01fb\u01fc\u0005:\u0000\u0000"+
		"\u01fc\u01fd\u0003r9\u0000\u01fd\u01fe\u00057\u0000\u0000\u01fe\u01ff"+
		"\u00058\u0000\u0000\u01ff\u0200\u0005m\u0000\u0000\u0200\u0201\u0005n"+
		"\u0000\u0000\u0201\u0202\u0003\\.\u0000\u0202\u0203\u0005\u0089\u0000"+
		"\u0000\u0203\u0204\u0005\u0093\u0000\u0000\u0204;\u0001\u0000\u0000\u0000"+
		"\u0205\u0207\u0005\u0087\u0000\u0000\u0206\u0205\u0001\u0000\u0000\u0000"+
		"\u0206\u0207\u0001\u0000\u0000\u0000\u0207\u0208\u0001\u0000\u0000\u0000"+
		"\u0208\u0209\u0003r9\u0000\u0209\u020a\u00053\u0000\u0000\u020a\u020b"+
		"\u0005\u0090\u0000\u0000\u020b\u020c\u0005\u001e\u0000\u0000\u020c\u020d"+
		"\u0005\u0089\u0000\u0000\u020d\u020e\u0005\u0093\u0000\u0000\u020e=\u0001"+
		"\u0000\u0000\u0000\u020f\u0210\u0003t:\u0000\u0210\u0211\u0005;\u0000"+
		"\u0000\u0211\u0212\u00054\u0000\u0000\u0212\u0213\u0005\u0089\u0000\u0000"+
		"\u0213\u0214\u0005\u0093\u0000\u0000\u0214?\u0001\u0000\u0000\u0000\u0215"+
		"\u0216\u0003r9\u0000\u0216\u0217\u0005\u008f\u0000\u0000\u0217\u0218\u0005"+
		"j\u0000\u0000\u0218\u0219\u0005k\u0000\u0000\u0219\u021a\u0005;\u0000"+
		"\u0000\u021a\u021b\u0005+\u0000\u0000\u021b\u021c\u0005\u0089\u0000\u0000"+
		"\u021c\u021d\u0005\u0093\u0000\u0000\u021dA\u0001\u0000\u0000\u0000\u021e"+
		"\u021f\u0003|>\u0000\u021f\u0220\u00055\u0000\u0000\u0220\u0221\u0005"+
		"A\u0000\u0000\u0221\u0222\u0005\u000f\u0000\u0000\u0222\u0223\u0005\u0089"+
		"\u0000\u0000\u0223\u0224\u0005\u0093\u0000\u0000\u0224C\u0001\u0000\u0000"+
		"\u0000\u0225\u0237\u0003F#\u0000\u0226\u0237\u0003H$\u0000\u0227\u0237"+
		"\u0003J%\u0000\u0228\u0237\u0003L&\u0000\u0229\u0237\u0003N\'\u0000\u022a"+
		"\u0237\u0003P(\u0000\u022b\u0237\u0003R)\u0000\u022c\u0237\u0003T*\u0000"+
		"\u022d\u0237\u0003V+\u0000\u022e\u0237\u0003X,\u0000\u022f\u0237\u0003"+
		"b1\u0000\u0230\u0237\u0003d2\u0000\u0231\u0237\u0003f3\u0000\u0232\u0237"+
		"\u0003h4\u0000\u0233\u0237\u0003Z-\u0000\u0234\u0237\u0003^/\u0000\u0235"+
		"\u0237\u0003`0\u0000\u0236\u0225\u0001\u0000\u0000\u0000\u0236\u0226\u0001"+
		"\u0000\u0000\u0000\u0236\u0227\u0001\u0000\u0000\u0000\u0236\u0228\u0001"+
		"\u0000\u0000\u0000\u0236\u0229\u0001\u0000\u0000\u0000\u0236\u022a\u0001"+
		"\u0000\u0000\u0000\u0236\u022b\u0001\u0000\u0000\u0000\u0236\u022c\u0001"+
		"\u0000\u0000\u0000\u0236\u022d\u0001\u0000\u0000\u0000\u0236\u022e\u0001"+
		"\u0000\u0000\u0000\u0236\u022f\u0001\u0000\u0000\u0000\u0236\u0230\u0001"+
		"\u0000\u0000\u0000\u0236\u0231\u0001\u0000\u0000\u0000\u0236\u0232\u0001"+
		"\u0000\u0000\u0000\u0236\u0233\u0001\u0000\u0000\u0000\u0236\u0234\u0001"+
		"\u0000\u0000\u0000\u0236\u0235\u0001\u0000\u0000\u0000\u0237E\u0001\u0000"+
		"\u0000\u0000\u0238\u023a\u0005\u0087\u0000\u0000\u0239\u0238\u0001\u0000"+
		"\u0000\u0000\u0239\u023a\u0001\u0000\u0000\u0000\u023a\u0252\u0001\u0000"+
		"\u0000\u0000\u023b\u023c\u0005\u0090\u0000\u0000\u023c\u023d\u0005!\u0000"+
		"\u0000\u023d\u023e\u0005\u001c\u0000\u0000\u023e\u0253\u0005\u0089\u0000"+
		"\u0000\u023f\u0240\u0003|>\u0000\u0240\u0246\u0005\u001a\u0000\u0000\u0241"+
		"\u0242\u0005#\u0000\u0000\u0242\u0247\u0005\u001b\u0000\u0000\u0243\u0244"+
		"\u0005\u0090\u0000\u0000\u0244\u0247\u0005\u001c\u0000\u0000\u0245\u0247"+
		"\u0003t:\u0000\u0246\u0241\u0001\u0000\u0000\u0000\u0246\u0243\u0001\u0000"+
		"\u0000\u0000\u0246\u0245\u0001\u0000\u0000\u0000\u0247\u024e\u0001\u0000"+
		"\u0000\u0000\u0248\u0249\u0005K\u0000\u0000\u0249\u024a\u0005\'\u0000"+
		"\u0000\u024a\u024b\u0007\t\u0000\u0000\u024b\u024c\u00059\u0000\u0000"+
		"\u024c\u024d\u00058\u0000\u0000\u024d\u024f\u0005_\u0000\u0000\u024e\u0248"+
		"\u0001\u0000\u0000\u0000\u024e\u024f\u0001\u0000\u0000\u0000\u024f\u0250"+
		"\u0001\u0000\u0000\u0000\u0250\u0251\u0005\u0089\u0000\u0000\u0251\u0253"+
		"\u0001\u0000\u0000\u0000\u0252\u023b\u0001\u0000\u0000\u0000\u0252\u023f"+
		"\u0001\u0000\u0000\u0000\u0253\u0254\u0001\u0000\u0000\u0000\u0254\u0255"+
		"\u0005\u0093\u0000\u0000\u0255G\u0001\u0000\u0000\u0000\u0256\u0258\u0005"+
		"\u0087\u0000\u0000\u0257\u0256\u0001\u0000\u0000\u0000\u0257\u0258\u0001"+
		"\u0000\u0000\u0000\u0258\u0259\u0001\u0000\u0000\u0000\u0259\u025a\u0003"+
		"|>\u0000\u025a\u0262\u0005/\u0000\u0000\u025b\u025c\u0005A\u0000\u0000"+
		"\u025c\u0263\u0005Z\u0000\u0000\u025d\u025e\u0003t:\u0000\u025e\u025f"+
		"\u0005B\u0000\u0000\u025f\u0260\u0005A\u0000\u0000\u0260\u0261\u0005Z"+
		"\u0000\u0000\u0261\u0263\u0001\u0000\u0000\u0000\u0262\u025b\u0001\u0000"+
		"\u0000\u0000\u0262\u025d\u0001\u0000\u0000\u0000\u0263\u0264\u0001\u0000"+
		"\u0000\u0000\u0264\u0265\u0005\u0089\u0000\u0000\u0265\u0266\u0005\u0093"+
		"\u0000\u0000\u0266I\u0001\u0000\u0000\u0000\u0267\u0269\u0005\u0087\u0000"+
		"\u0000\u0268\u0267\u0001\u0000\u0000\u0000\u0268\u0269\u0001\u0000\u0000"+
		"\u0000\u0269\u026a\u0001\u0000\u0000\u0000\u026a\u026b\u0003|>\u0000\u026b"+
		"\u026c\u0005/\u0000\u0000\u026c\u026d\u0005\u0090\u0000\u0000\u026d\u026e"+
		"\u0005\u001c\u0000\u0000\u026e\u026f\u0005B\u0000\u0000\u026f\u0270\u0005"+
		"A\u0000\u0000\u0270\u0271\u0005Z\u0000\u0000\u0271\u0272\u0005\u0089\u0000"+
		"\u0000\u0272\u0273\u0005\u0093\u0000\u0000\u0273\u0285\u0001\u0000\u0000"+
		"\u0000\u0274\u0276\u0005\u0087\u0000\u0000\u0275\u0274\u0001\u0000\u0000"+
		"\u0000\u0275\u0276\u0001\u0000\u0000\u0000\u0276\u0277\u0001\u0000\u0000"+
		"\u0000\u0277\u0278\u0003|>\u0000\u0278\u027c\u0005/\u0000\u0000\u0279"+
		"\u027a\u0005#\u0000\u0000\u027a\u027d\u0005\u001b\u0000\u0000\u027b\u027d"+
		"\u0003t:\u0000\u027c\u0279\u0001\u0000\u0000\u0000\u027c\u027b\u0001\u0000"+
		"\u0000\u0000\u027d\u027e\u0001\u0000\u0000\u0000\u027e\u027f\u0005B\u0000"+
		"\u0000\u027f\u0280\u0005A\u0000\u0000\u0280\u0281\u0005Z\u0000\u0000\u0281"+
		"\u0282\u0005\u0089\u0000\u0000\u0282\u0283\u0005\u0093\u0000\u0000\u0283"+
		"\u0285\u0001\u0000\u0000\u0000\u0284\u0268\u0001\u0000\u0000\u0000\u0284"+
		"\u0275\u0001\u0000\u0000\u0000\u0285K\u0001\u0000\u0000\u0000\u0286\u0288"+
		"\u0005\u0087\u0000\u0000\u0287\u0286\u0001\u0000\u0000\u0000\u0287\u0288"+
		"\u0001\u0000\u0000\u0000\u0288\u029f\u0001\u0000\u0000\u0000\u0289\u028a"+
		"\u0003|>\u0000\u028a\u028e\u0005.\u0000\u0000\u028b\u028c\u0005\u0090"+
		"\u0000\u0000\u028c\u028f\u0005\u001c\u0000\u0000\u028d\u028f\u0003t:\u0000"+
		"\u028e\u028b\u0001\u0000\u0000\u0000\u028e\u028d\u0001\u0000\u0000\u0000"+
		"\u028f\u0290\u0001\u0000\u0000\u0000\u0290\u0291\u0005\u0089\u0000\u0000"+
		"\u0291\u02a0\u0001\u0000\u0000\u0000\u0292\u0293\u0005\u0090\u0000\u0000"+
		"\u0293\u0294\u0005\u001c\u0000\u0000\u0294\u0299\u0005<\u0000\u0000\u0295"+
		"\u0296\u0003t:\u0000\u0296\u0297\u0005;\u0000\u0000\u0297\u0299\u0001"+
		"\u0000\u0000\u0000\u0298\u0292\u0001\u0000\u0000\u0000\u0298\u0295\u0001"+
		"\u0000\u0000\u0000\u0299\u029a\u0001\u0000\u0000\u0000\u029a\u029b\u0005"+
		".\u0000\u0000\u029b\u029c\u0005@\u0000\u0000\u029c\u029d\u0003r9\u0000"+
		"\u029d\u029e\u0005\u0089\u0000\u0000\u029e\u02a0\u0001\u0000\u0000\u0000"+
		"\u029f\u0289\u0001\u0000\u0000\u0000\u029f\u0298\u0001\u0000\u0000\u0000"+
		"\u02a0\u02a1\u0001\u0000\u0000\u0000\u02a1\u02a2\u0005\u0093\u0000\u0000"+
		"\u02a2M\u0001\u0000\u0000\u0000\u02a3\u02a5\u0005\u0087\u0000\u0000\u02a4"+
		"\u02a3\u0001\u0000\u0000\u0000\u02a4\u02a5\u0001\u0000\u0000\u0000\u02a5"+
		"\u02a6\u0001\u0000\u0000\u0000\u02a6\u02a7\u0003|>\u0000\u02a7\u02a8\u0005"+
		"(\u0000\u0000\u02a8\u02a9\u0003t:\u0000\u02a9\u02aa\u00059\u0000\u0000"+
		"\u02aa\u02b1\u0003r9\u0000\u02ab\u02ac\u0005?\u0000\u0000\u02ac\u02ad"+
		"\u00058\u0000\u0000\u02ad\u02b2\u0005w\u0000\u0000\u02ae\u02af\u0005:"+
		"\u0000\u0000\u02af\u02b0\u00058\u0000\u0000\u02b0\u02b2\u0005_\u0000\u0000"+
		"\u02b1\u02ab\u0001\u0000\u0000\u0000\u02b1\u02ae\u0001\u0000\u0000\u0000"+
		"\u02b2\u02b3\u0001\u0000\u0000\u0000\u02b3\u02b4\u0005\u0089\u0000\u0000"+
		"\u02b4\u02b5\u0005\u0093\u0000\u0000\u02b5O\u0001\u0000\u0000\u0000\u02b6"+
		"\u02b8\u0005\u0087\u0000\u0000\u02b7\u02b6\u0001\u0000\u0000\u0000\u02b7"+
		"\u02b8\u0001\u0000\u0000\u0000\u02b8\u02b9\u0001\u0000\u0000\u0000\u02b9"+
		"\u02ba\u0003|>\u0000\u02ba\u02bb\u0005)\u0000\u0000\u02bb\u02bc\u0003"+
		"t:\u0000\u02bc\u02bd\u00059\u0000\u0000\u02bd\u02c4\u0003t:\u0000\u02be"+
		"\u02bf\u0005?\u0000\u0000\u02bf\u02c0\u00058\u0000\u0000\u02c0\u02c5\u0005"+
		"w\u0000\u0000\u02c1\u02c2\u0005:\u0000\u0000\u02c2\u02c3\u00058\u0000"+
		"\u0000\u02c3\u02c5\u0005_\u0000\u0000\u02c4\u02be\u0001\u0000\u0000\u0000"+
		"\u02c4\u02c1\u0001\u0000\u0000\u0000\u02c5\u02c6\u0001\u0000\u0000\u0000"+
		"\u02c6\u02c7\u0005\u0089\u0000\u0000\u02c7\u02c8\u0005\u0093\u0000\u0000"+
		"\u02c8Q\u0001\u0000\u0000\u0000\u02c9\u02cb\u0005\u0087\u0000\u0000\u02ca"+
		"\u02c9\u0001\u0000\u0000\u0000\u02ca\u02cb\u0001\u0000\u0000\u0000\u02cb"+
		"\u02cc\u0001\u0000\u0000\u0000\u02cc\u02cd\u0003r9\u0000\u02cd\u02ce\u0005"+
		";\u0000\u0000\u02ce\u02cf\u00056\u0000\u0000\u02cf\u02d0\u0005G\u0000"+
		"\u0000\u02d0\u02d1\u0003r9\u0000\u02d1\u02d2\u00059\u0000\u0000\u02d2"+
		"\u02d3\u0005H\u0000\u0000\u02d3\u02d4\u00058\u0000\u0000\u02d4\u02d5\u0005"+
		"^\u0000\u0000\u02d5\u02d6\u0005b\u0000\u0000\u02d6\u02d7\u0005\u0089\u0000"+
		"\u0000\u02d7\u02d8\u0005\u0093\u0000\u0000\u02d8S\u0001\u0000\u0000\u0000"+
		"\u02d9\u02db\u0005\u0087\u0000\u0000\u02da\u02d9\u0001\u0000\u0000\u0000"+
		"\u02da\u02db\u0001\u0000\u0000\u0000\u02db\u02dc\u0001\u0000\u0000\u0000"+
		"\u02dc\u02dd\u0003|>\u0000\u02dd\u02e1\u00050\u0000\u0000\u02de\u02df"+
		"\u0003|>\u0000\u02df\u02e0\u0005\u008f\u0000\u0000\u02e0\u02e2\u0001\u0000"+
		"\u0000\u0000\u02e1\u02de\u0001\u0000\u0000\u0000\u02e1\u02e2\u0001\u0000"+
		"\u0000\u0000\u02e2\u02e6\u0001\u0000\u0000\u0000\u02e3\u02e4\u0005\u0090"+
		"\u0000\u0000\u02e4\u02e7\u0005\u001c\u0000\u0000\u02e5\u02e7\u0003t:\u0000"+
		"\u02e6\u02e3\u0001\u0000\u0000\u0000\u02e6\u02e5\u0001\u0000\u0000\u0000"+
		"\u02e7\u02e8\u0001\u0000\u0000\u0000\u02e8\u02ee\u00059\u0000\u0000\u02e9"+
		"\u02ea\u0005A\u0000\u0000\u02ea\u02ef\u0005W\u0000\u0000\u02eb\u02ec\u0005"+
		"8\u0000\u0000\u02ec\u02ed\u0005\u001d\u0000\u0000\u02ed\u02ef\u0005\u001c"+
		"\u0000\u0000\u02ee\u02e9\u0001\u0000\u0000\u0000\u02ee\u02eb\u0001\u0000"+
		"\u0000\u0000\u02ef\u02f0\u0001\u0000\u0000\u0000\u02f0\u02f1\u0005\u0089"+
		"\u0000\u0000\u02f1\u02f2\u0005\u0093\u0000\u0000\u02f2U\u0001\u0000\u0000"+
		"\u0000\u02f3\u02f5\u0005\u0087\u0000\u0000\u02f4\u02f3\u0001\u0000\u0000"+
		"\u0000\u02f4\u02f5\u0001\u0000\u0000\u0000\u02f5\u02f6\u0001\u0000\u0000"+
		"\u0000\u02f6\u02f7\u0003|>\u0000\u02f7\u02f8\u00051\u0000\u0000\u02f8"+
		"\u02f9\u0007\u0002\u0000\u0000\u02f9\u02fa\u0005\u001e\u0000\u0000\u02fa"+
		"\u02fb\u0007\n\u0000\u0000\u02fb\u02fc\u0005:\u0000\u0000\u02fc\u02fd"+
		"\u0003r9\u0000\u02fd\u02fe\u0005\u0089\u0000\u0000\u02fe\u02ff\u0005\u0093"+
		"\u0000\u0000\u02ffW\u0001\u0000\u0000\u0000\u0300\u0302\u0005\u0087\u0000"+
		"\u0000\u0301\u0300\u0001\u0000\u0000\u0000\u0301\u0302\u0001\u0000\u0000"+
		"\u0000\u0302\u0303\u0001\u0000\u0000\u0000\u0303\u0304\u0003|>\u0000\u0304"+
		"\u0305\u0005/\u0000\u0000\u0305\u0306\u0005A\u0000\u0000\u0306\u0307\u0005"+
		"\u001d\u0000\u0000\u0307\u0308\u0005\u001c\u0000\u0000\u0308\u0309\u0005"+
		"\u0089\u0000\u0000\u0309\u030a\u0005\u0093\u0000\u0000\u030a\u031c\u0001"+
		"\u0000\u0000\u0000\u030b\u030d\u0005\u0087\u0000\u0000\u030c\u030b\u0001"+
		"\u0000\u0000\u0000\u030c\u030d\u0001\u0000\u0000\u0000\u030d\u030e\u0001"+
		"\u0000\u0000\u0000\u030e\u030f\u0003|>\u0000\u030f\u0310\u00051\u0000"+
		"\u0000\u0310\u0311\u0005\u0090\u0000\u0000\u0311\u0312\u0005\u001c\u0000"+
		"\u0000\u0312\u0313\u0005:\u0000\u0000\u0313\u0314\u00058\u0000\u0000\u0314"+
		"\u0315\u0005]\u0000\u0000\u0315\u0316\u0005C\u0000\u0000\u0316\u0317\u0005"+
		"A\u0000\u0000\u0317\u0318\u0005Z\u0000\u0000\u0318\u0319\u0005\u0089\u0000"+
		"\u0000\u0319\u031a\u0005\u0093\u0000\u0000\u031a\u031c\u0001\u0000\u0000"+
		"\u0000\u031b\u0301\u0001\u0000\u0000\u0000\u031b\u030c\u0001\u0000\u0000"+
		"\u0000\u031cY\u0001\u0000\u0000\u0000\u031d\u031f\u0005\u0087\u0000\u0000"+
		"\u031e\u031d\u0001\u0000\u0000\u0000\u031e\u031f\u0001\u0000\u0000\u0000"+
		"\u031f\u0320\u0001\u0000\u0000\u0000\u0320\u0321\u0003r9\u0000\u0321\u0325"+
		"\u0005=\u0000\u0000\u0322\u0326\u0005>\u0000\u0000\u0323\u0324\u0005h"+
		"\u0000\u0000\u0324\u0326\u0005i\u0000\u0000\u0325\u0322\u0001\u0000\u0000"+
		"\u0000\u0325\u0323\u0001\u0000\u0000\u0000\u0326\u0327\u0001\u0000\u0000"+
		"\u0000\u0327\u0328\u0003\\.\u0000\u0328\u0329\u0005\u0089\u0000\u0000"+
		"\u0329\u032a\u0005\u0093\u0000\u0000\u032a[\u0001\u0000\u0000\u0000\u032b"+
		"\u032c\u0007\u000b\u0000\u0000\u032c]\u0001\u0000\u0000\u0000\u032d\u032f"+
		"\u0005\u0087\u0000\u0000\u032e\u032d\u0001\u0000\u0000\u0000\u032e\u032f"+
		"\u0001\u0000\u0000\u0000\u032f\u0330\u0001\u0000\u0000\u0000\u0330\u0331"+
		"\u0003r9\u0000\u0331\u0332\u0005,\u0000\u0000\u0332\u0333\u0005\u0090"+
		"\u0000\u0000\u0333\u0334\u0005\u001e\u0000\u0000\u0334\u0335\u0005\u0089"+
		"\u0000\u0000\u0335\u0336\u0005\u0093\u0000\u0000\u0336_\u0001\u0000\u0000"+
		"\u0000\u0337\u0339\u0005\u0087\u0000\u0000\u0338\u0337\u0001\u0000\u0000"+
		"\u0000\u0338\u0339\u0001\u0000\u0000\u0000\u0339\u033a\u0001\u0000\u0000"+
		"\u0000\u033a\u033b\u0005\u001e\u0000\u0000\u033b\u033c\u00059\u0000\u0000"+
		"\u033c\u033d\u0003r9\u0000\u033d\u033e\u0005;\u0000\u0000\u033e\u033f"+
		"\u0005l\u0000\u0000\u033f\u0340\u0005\u0089\u0000\u0000\u0340\u0341\u0005"+
		"\u0093\u0000\u0000\u0341a\u0001\u0000\u0000\u0000\u0342\u0344\u0005\u0087"+
		"\u0000\u0000\u0343\u0342\u0001\u0000\u0000\u0000\u0343\u0344\u0001\u0000"+
		"\u0000\u0000\u0344\u0345\u0001\u0000\u0000\u0000\u0345\u0346\u0005y\u0000"+
		"\u0000\u0346\u0347\u0005\u008b\u0000\u0000\u0347\u0348\u0005\u0093\u0000"+
		"\u0000\u0348c\u0001\u0000\u0000\u0000\u0349\u034b\u0005\u0088\u0000\u0000"+
		"\u034a\u0349\u0001\u0000\u0000\u0000\u034a\u034b\u0001\u0000\u0000\u0000"+
		"\u034b\u034c\u0001\u0000\u0000\u0000\u034c\u034d\u0005p\u0000\u0000\u034d"+
		"\u034e\u0005\u001e\u0000\u0000\u034e\u034f\u0005\u008b\u0000\u0000\u034f"+
		"\u0350\u0005\u0090\u0000\u0000\u0350\u0351\u0005\u001e\u0000\u0000\u0351"+
		"\u03c8\u0005\u0093\u0000\u0000\u0352\u0354\u0005\u0088\u0000\u0000\u0353"+
		"\u0352\u0001\u0000\u0000\u0000\u0353\u0354\u0001\u0000\u0000\u0000\u0354"+
		"\u0355\u0001\u0000\u0000\u0000\u0355\u0356\u0005\u001e\u0000\u0000\u0356"+
		"\u0357\u0005\u008b\u0000\u0000\u0357\u0358\u0005\u0090\u0000\u0000\u0358"+
		"\u0359\u0005\u001e\u0000\u0000\u0359\u03c8\u0005\u0093\u0000\u0000\u035a"+
		"\u035c\u0005\u0088\u0000\u0000\u035b\u035a\u0001\u0000\u0000\u0000\u035b"+
		"\u035c\u0001\u0000\u0000\u0000\u035c\u035d\u0001\u0000\u0000\u0000\u035d"+
		"\u035e\u0005\u008d\u0000\u0000\u035e\u035f\u0007\f\u0000\u0000\u035f\u0360"+
		"\u0005\u008e\u0000\u0000\u0360\u0361\u0003t:\u0000\u0361\u0362\u0005\u008b"+
		"\u0000\u0000\u0362\u0363\u0005\u0090\u0000\u0000\u0363\u0364\u0005\u001e"+
		"\u0000\u0000\u0364\u0365\u0005\u0093\u0000\u0000\u0365\u03c8\u0001\u0000"+
		"\u0000\u0000\u0366\u0368\u0005\u0088\u0000\u0000\u0367\u0366\u0001\u0000"+
		"\u0000\u0000\u0367\u0368\u0001\u0000\u0000\u0000\u0368\u0369\u0001\u0000"+
		"\u0000\u0000\u0369\u036a\u0005{\u0000\u0000\u036a\u036b\u0003\u0080@\u0000"+
		"\u036b\u036c\u0005\u008b\u0000\u0000\u036c\u036d\u0005\u0090\u0000\u0000"+
		"\u036d\u036e\u0005\u001e\u0000\u0000\u036e\u036f\u0005\u0093\u0000\u0000"+
		"\u036f\u03c8\u0001\u0000\u0000\u0000\u0370\u0372\u0005\u0088\u0000\u0000"+
		"\u0371\u0370\u0001\u0000\u0000\u0000\u0371\u0372\u0001\u0000\u0000\u0000"+
		"\u0372\u0373\u0001\u0000\u0000\u0000\u0373\u0374\u0005|\u0000\u0000\u0374"+
		"\u0375\u0003\u0080@\u0000\u0375\u0377\u0005\u008b\u0000\u0000\u0376\u0378"+
		"\u0005\u0087\u0000\u0000\u0377\u0376\u0001\u0000\u0000\u0000\u0377\u0378"+
		"\u0001\u0000\u0000\u0000\u0378\u0379\u0001\u0000\u0000\u0000\u0379\u037a"+
		"\u0005\u0090\u0000\u0000\u037a\u037b\u0005\u001e\u0000\u0000\u037b\u037c"+
		"\u0005\u0093\u0000\u0000\u037c\u03c8\u0001\u0000\u0000\u0000\u037d\u037f"+
		"\u0005\u0088\u0000\u0000\u037e\u037d\u0001\u0000\u0000\u0000\u037e\u037f"+
		"\u0001\u0000\u0000\u0000\u037f\u0380\u0001\u0000\u0000\u0000\u0380\u0381"+
		"\u0005\u0090\u0000\u0000\u0381\u0382\u0005(\u0000\u0000\u0382\u0383\u0005"+
		"\"\u0000\u0000\u0383\u0384\u0005\u008b\u0000\u0000\u0384\u0385\u0005\u0090"+
		"\u0000\u0000\u0385\u0386\u0005\u001e\u0000\u0000\u0386\u03c8\u0005\u0093"+
		"\u0000\u0000\u0387\u0389\u0005\u0088\u0000\u0000\u0388\u0387\u0001\u0000"+
		"\u0000\u0000\u0388\u0389\u0001\u0000\u0000\u0000\u0389\u038a\u0001\u0000"+
		"\u0000\u0000\u038a\u038b\u0005q\u0000\u0000\u038b\u038c\u0005\u001e\u0000"+
		"\u0000\u038c\u038d\u0005\u008b\u0000\u0000\u038d\u038e\u0005\u0090\u0000"+
		"\u0000\u038e\u038f\u0005\u001e\u0000\u0000\u038f\u03c8\u0005\u0093\u0000"+
		"\u0000\u0390\u0392\u0005\u0088\u0000\u0000\u0391\u0390\u0001\u0000\u0000"+
		"\u0000\u0391\u0392\u0001\u0000\u0000\u0000\u0392\u0393\u0001\u0000\u0000"+
		"\u0000\u0393\u0394\u0005\u0090\u0000\u0000\u0394\u0395\u0005\u001e\u0000"+
		"\u0000\u0395\u0396\u0007\n\u0000\u0000\u0396\u0397\u0005\u008b\u0000\u0000"+
		"\u0397\u0398\u0005\u0090\u0000\u0000\u0398\u0399\u0005\u001e\u0000\u0000"+
		"\u0399\u03c8\u0005\u0093\u0000\u0000\u039a\u039c\u0005\u0088\u0000\u0000"+
		"\u039b\u039a\u0001\u0000\u0000\u0000\u039b\u039c\u0001\u0000\u0000\u0000"+
		"\u039c\u039d\u0001\u0000\u0000\u0000\u039d\u039e\u0005\u008d\u0000\u0000"+
		"\u039e\u039f\u0007\r\u0000\u0000\u039f\u03a0\u0005\u008e\u0000\u0000\u03a0"+
		"\u03a1\u0003t:\u0000\u03a1\u03a3\u0005\u008b\u0000\u0000\u03a2\u03a4\u0005"+
		"\u0087\u0000\u0000\u03a3\u03a2\u0001\u0000\u0000\u0000\u03a3\u03a4\u0001"+
		"\u0000\u0000\u0000\u03a4\u03a5\u0001\u0000\u0000\u0000\u03a5\u03a6\u0005"+
		"\u0090\u0000\u0000\u03a6\u03a7\u0005\u001e\u0000\u0000\u03a7\u03a8\u0005"+
		"\u0093\u0000\u0000\u03a8\u03c8\u0001\u0000\u0000\u0000\u03a9\u03ab\u0005"+
		"\u0088\u0000\u0000\u03aa\u03a9\u0001\u0000\u0000\u0000\u03aa\u03ab\u0001"+
		"\u0000\u0000\u0000\u03ab\u03ac\u0001\u0000\u0000\u0000\u03ac\u03ad\u0005"+
		"\u008d\u0000\u0000\u03ad\u03ae\u0005s\u0000\u0000\u03ae\u03af\u0005\u008e"+
		"\u0000\u0000\u03af\u03b0\u0003~?\u0000\u03b0\u03b2\u0005\u008b\u0000\u0000"+
		"\u03b1\u03b3\u0005\u0087\u0000\u0000\u03b2\u03b1\u0001\u0000\u0000\u0000"+
		"\u03b2\u03b3\u0001\u0000\u0000\u0000\u03b3\u03b4\u0001\u0000\u0000\u0000"+
		"\u03b4\u03b5\u0005\u0090\u0000\u0000\u03b5\u03b6\u0005\u001e\u0000\u0000"+
		"\u03b6\u03b7\u0005\u0093\u0000\u0000\u03b7\u03c8\u0001\u0000\u0000\u0000"+
		"\u03b8\u03ba\u0005\u0088\u0000\u0000\u03b9\u03b8\u0001\u0000\u0000\u0000"+
		"\u03b9\u03ba\u0001\u0000\u0000\u0000\u03ba\u03bb\u0001\u0000\u0000\u0000"+
		"\u03bb\u03bc\u0005\u008d\u0000\u0000\u03bc\u03bd\u0007\u000e\u0000\u0000"+
		"\u03bd\u03be\u0005\u008e\u0000\u0000\u03be\u03bf\u0003t:\u0000\u03bf\u03c1"+
		"\u0005\u008b\u0000\u0000\u03c0\u03c2\u0005\u0087\u0000\u0000\u03c1\u03c0"+
		"\u0001\u0000\u0000\u0000\u03c1\u03c2\u0001\u0000\u0000\u0000\u03c2\u03c3"+
		"\u0001\u0000\u0000\u0000\u03c3\u03c4\u0005\u0090\u0000\u0000\u03c4\u03c5"+
		"\u0005\u001e\u0000\u0000\u03c5\u03c6\u0005\u0093\u0000\u0000\u03c6\u03c8"+
		"\u0001\u0000\u0000\u0000\u03c7\u034a\u0001\u0000\u0000\u0000\u03c7\u0353"+
		"\u0001\u0000\u0000\u0000\u03c7\u035b\u0001\u0000\u0000\u0000\u03c7\u0367"+
		"\u0001\u0000\u0000\u0000\u03c7\u0371\u0001\u0000\u0000\u0000\u03c7\u037e"+
		"\u0001\u0000\u0000\u0000\u03c7\u0388\u0001\u0000\u0000\u0000\u03c7\u0391"+
		"\u0001\u0000\u0000\u0000\u03c7\u039b\u0001\u0000\u0000\u0000\u03c7\u03aa"+
		"\u0001\u0000\u0000\u0000\u03c7\u03b9\u0001\u0000\u0000\u0000\u03c8e\u0001"+
		"\u0000\u0000\u0000\u03c9\u03cb\u0005\u0088\u0000\u0000\u03ca\u03c9\u0001"+
		"\u0000\u0000\u0000\u03ca\u03cb\u0001\u0000\u0000\u0000\u03cb\u03cc\u0001"+
		"\u0000\u0000\u0000\u03cc\u03cd\u0003j5\u0000\u03cd\u03ce\u0005\u0093\u0000"+
		"\u0000\u03ceg\u0001\u0000\u0000\u0000\u03cf\u03d1\u0005\u0087\u0000\u0000"+
		"\u03d0\u03cf\u0001\u0000\u0000\u0000\u03d0\u03d1\u0001\u0000\u0000\u0000"+
		"\u03d1\u03d2\u0001\u0000\u0000\u0000\u03d2\u03d3\u0003|>\u0000\u03d3\u03d4"+
		"\u0005$\u0000\u0000\u03d4\u03d5\u0003~?\u0000\u03d5\u03d6\u0005\u0093"+
		"\u0000\u0000\u03d6i\u0001\u0000\u0000\u0000\u03d7\u03dc\u0003t:\u0000"+
		"\u03d8\u03d9\u0005\u008a\u0000\u0000\u03d9\u03db\u0003t:\u0000\u03da\u03d8"+
		"\u0001\u0000\u0000\u0000\u03db\u03de\u0001\u0000\u0000\u0000\u03dc\u03da"+
		"\u0001\u0000\u0000\u0000\u03dc\u03dd\u0001\u0000\u0000\u0000\u03ddk\u0001"+
		"\u0000\u0000\u0000\u03de\u03dc\u0001\u0000\u0000\u0000\u03df\u03e0\u0005"+
		"\u0010\u0000\u0000\u03e0\u03e5\u0005\u0093\u0000\u0000\u03e1\u03e4\u0003"+
		":\u001d\u0000\u03e2\u03e4\u0003D\"\u0000\u03e3\u03e1\u0001\u0000\u0000"+
		"\u0000\u03e3\u03e2\u0001\u0000\u0000\u0000\u03e4\u03e7\u0001\u0000\u0000"+
		"\u0000\u03e5\u03e3\u0001\u0000\u0000\u0000\u03e5\u03e6\u0001\u0000\u0000"+
		"\u0000\u03e6m\u0001\u0000\u0000\u0000\u03e7\u03e5\u0001\u0000\u0000\u0000"+
		"\u03e8\u03ea\b\u000f\u0000\u0000\u03e9\u03e8\u0001\u0000\u0000\u0000\u03ea"+
		"\u03eb\u0001\u0000\u0000\u0000\u03eb\u03ec\u0001\u0000\u0000\u0000\u03eb"+
		"\u03e9\u0001\u0000\u0000\u0000\u03eco\u0001\u0000\u0000\u0000\u03ed\u03ee"+
		"\u0005\u0011\u0000\u0000\u03ee\u03ef\u0003|>\u0000\u03ef\u03f0\u0005\u0019"+
		"\u0000\u0000\u03f0\u03f4\u0005\u0089\u0000\u0000\u03f1\u03f3\u0005\u0093"+
		"\u0000\u0000\u03f2\u03f1\u0001\u0000\u0000\u0000\u03f3\u03f6\u0001\u0000"+
		"\u0000\u0000\u03f4\u03f2\u0001\u0000\u0000\u0000\u03f4\u03f5\u0001\u0000"+
		"\u0000\u0000\u03f5\u0448\u0001\u0000\u0000\u0000\u03f6\u03f4\u0001\u0000"+
		"\u0000\u0000\u03f7\u03f8\u0005\u0012\u0000\u0000\u03f8\u03f9\u0003|>\u0000"+
		"\u03f9\u03fa\u0005\u0019\u0000\u0000\u03fa\u03fe\u0005\u0089\u0000\u0000"+
		"\u03fb\u03fd\u0005\u0093\u0000\u0000\u03fc\u03fb\u0001\u0000\u0000\u0000"+
		"\u03fd\u0400\u0001\u0000\u0000\u0000\u03fe\u03fc\u0001\u0000\u0000\u0000"+
		"\u03fe\u03ff\u0001\u0000\u0000\u0000\u03ff\u0448\u0001\u0000\u0000\u0000"+
		"\u0400\u03fe\u0001\u0000\u0000\u0000\u0401\u0402\u0005\u0013\u0000\u0000"+
		"\u0402\u0403\u0003|>\u0000\u0403\u0404\u0005\u0019\u0000\u0000\u0404\u0408"+
		"\u0005\u0089\u0000\u0000\u0405\u0407\u0005\u0093\u0000\u0000\u0406\u0405"+
		"\u0001\u0000\u0000\u0000\u0407\u040a\u0001\u0000\u0000\u0000\u0408\u0406"+
		"\u0001\u0000\u0000\u0000\u0408\u0409\u0001\u0000\u0000\u0000\u0409\u0448"+
		"\u0001\u0000\u0000\u0000\u040a\u0408\u0001\u0000\u0000\u0000\u040b\u040c"+
		"\u0005\u0014\u0000\u0000\u040c\u040d\u0003|>\u0000\u040d\u040e\u0005\u0019"+
		"\u0000\u0000\u040e\u0412\u0005\u0089\u0000\u0000\u040f\u0411\u0005\u0093"+
		"\u0000\u0000\u0410\u040f\u0001\u0000\u0000\u0000\u0411\u0414\u0001\u0000"+
		"\u0000\u0000\u0412\u0410\u0001\u0000\u0000\u0000\u0412\u0413\u0001\u0000"+
		"\u0000\u0000\u0413\u0448\u0001\u0000\u0000\u0000\u0414\u0412\u0001\u0000"+
		"\u0000\u0000\u0415\u0416\u0005\u0015\u0000\u0000\u0416\u0417\u0003|>\u0000"+
		"\u0417\u0418\u0005\u0019\u0000\u0000\u0418\u041c\u0005\u0089\u0000\u0000"+
		"\u0419\u041b\u0005\u0093\u0000\u0000\u041a\u0419\u0001\u0000\u0000\u0000"+
		"\u041b\u041e\u0001\u0000\u0000\u0000\u041c\u041a\u0001\u0000\u0000\u0000"+
		"\u041c\u041d\u0001\u0000\u0000\u0000\u041d\u0448\u0001\u0000\u0000\u0000"+
		"\u041e\u041c\u0001\u0000\u0000\u0000\u041f\u0420\u0005\u0016\u0000\u0000"+
		"\u0420\u0421\u0003|>\u0000\u0421\u0422\u0005\u0019\u0000\u0000\u0422\u0426"+
		"\u0005\u0089\u0000\u0000\u0423\u0425\u0005\u0093\u0000\u0000\u0424\u0423"+
		"\u0001\u0000\u0000\u0000\u0425\u0428\u0001\u0000\u0000\u0000\u0426\u0424"+
		"\u0001\u0000\u0000\u0000\u0426\u0427\u0001\u0000\u0000\u0000\u0427\u0448"+
		"\u0001\u0000\u0000\u0000\u0428\u0426\u0001\u0000\u0000\u0000\u0429\u042a"+
		"\u0005\u0018\u0000\u0000\u042a\u042b\u0003|>\u0000\u042b\u042c\u0005\u0019"+
		"\u0000\u0000\u042c\u0430\u0005\u0089\u0000\u0000\u042d\u042f\u0005\u0093"+
		"\u0000\u0000\u042e\u042d\u0001\u0000\u0000\u0000\u042f\u0432\u0001\u0000"+
		"\u0000\u0000\u0430\u042e\u0001\u0000\u0000\u0000\u0430\u0431\u0001\u0000"+
		"\u0000\u0000\u0431\u0448\u0001\u0000\u0000\u0000\u0432\u0430\u0001\u0000"+
		"\u0000\u0000\u0433\u0434\u0005\u0017\u0000\u0000\u0434\u0435\u0003|>\u0000"+
		"\u0435\u0436\u0005\u0019\u0000\u0000\u0436\u043a\u0005\u0089\u0000\u0000"+
		"\u0437\u0439\u0005\u0093\u0000\u0000\u0438\u0437\u0001\u0000\u0000\u0000"+
		"\u0439\u043c\u0001\u0000\u0000\u0000\u043a\u0438\u0001\u0000\u0000\u0000"+
		"\u043a\u043b\u0001\u0000\u0000\u0000\u043b\u0448\u0001\u0000\u0000\u0000"+
		"\u043c\u043a\u0001\u0000\u0000\u0000\u043d\u043e\u0003n7\u0000\u043e\u043f"+
		"\u0003|>\u0000\u043f\u0440\u0005\u0019\u0000\u0000\u0440\u0444\u0005\u0089"+
		"\u0000\u0000\u0441\u0443\u0005\u0093\u0000\u0000\u0442\u0441\u0001\u0000"+
		"\u0000\u0000\u0443\u0446\u0001\u0000\u0000\u0000\u0444\u0442\u0001\u0000"+
		"\u0000\u0000\u0444\u0445\u0001\u0000\u0000\u0000\u0445\u0448\u0001\u0000"+
		"\u0000\u0000\u0446\u0444\u0001\u0000\u0000\u0000\u0447\u03ed\u0001\u0000"+
		"\u0000\u0000\u0447\u03f7\u0001\u0000\u0000\u0000\u0447\u0401\u0001\u0000"+
		"\u0000\u0000\u0447\u040b\u0001\u0000\u0000\u0000\u0447\u0415\u0001\u0000"+
		"\u0000\u0000\u0447\u041f\u0001\u0000\u0000\u0000\u0447\u0429\u0001\u0000"+
		"\u0000\u0000\u0447\u0433\u0001\u0000\u0000\u0000\u0447\u043d\u0001\u0000"+
		"\u0000\u0000\u0448q\u0001\u0000\u0000\u0000\u0449\u044a\u0003|>\u0000"+
		"\u044a\u044b\u0005\u008f\u0000\u0000\u044b\u044c\u0003t:\u0000\u044c\u044f"+
		"\u0001\u0000\u0000\u0000\u044d\u044f\u0003t:\u0000\u044e\u0449\u0001\u0000"+
		"\u0000\u0000\u044e\u044d\u0001\u0000\u0000\u0000\u044fs\u0001\u0000\u0000"+
		"\u0000\u0450\u0454\u0003v;\u0000\u0451\u0454\u0003x<\u0000\u0452\u0454"+
		"\u0003z=\u0000\u0453\u0450\u0001\u0000\u0000\u0000\u0453\u0451\u0001\u0000"+
		"\u0000\u0000\u0453\u0452\u0001\u0000\u0000\u0000\u0454u\u0001\u0000\u0000"+
		"\u0000\u0455\u0456\u0007\u0010\u0000\u0000\u0456w\u0001\u0000\u0000\u0000"+
		"\u0457\u0458\u0007\u0011\u0000\u0000\u0458y\u0001\u0000\u0000\u0000\u0459"+
		"\u045a\u0007\u0012\u0000\u0000\u045a{\u0001\u0000\u0000\u0000\u045b\u045c"+
		"\u0005\u0092\u0000\u0000\u045c}\u0001\u0000\u0000\u0000\u045d\u045f\u0007"+
		"\u0013\u0000\u0000\u045e\u045d\u0001\u0000\u0000\u0000\u045f\u0460\u0001"+
		"\u0000\u0000\u0000\u0460\u045e\u0001\u0000\u0000\u0000\u0460\u0461\u0001"+
		"\u0000\u0000\u0000\u0461\u007f\u0001\u0000\u0000\u0000\u0462\u0463\u0007"+
		"\u0014\u0000\u0000\u0463\u0081\u0001\u0000\u0000\u0000\\\u0086\u0089\u0092"+
		"\u009e\u00d6\u00e1\u00ec\u00f4\u00f6\u0113\u0129\u0131\u013c\u0149\u0159"+
		"\u017f\u018d\u0196\u01a4\u01ae\u01cd\u01e7\u01f9\u0206\u0236\u0239\u0246"+
		"\u024e\u0252\u0257\u0262\u0268\u0275\u027c\u0284\u0287\u028e\u0298\u029f"+
		"\u02a4\u02b1\u02b7\u02c4\u02ca\u02da\u02e1\u02e6\u02ee\u02f4\u0301\u030c"+
		"\u031b\u031e\u0325\u032e\u0338\u0343\u034a\u0353\u035b\u0367\u0371\u0377"+
		"\u037e\u0388\u0391\u039b\u03a3\u03aa\u03b2\u03b9\u03c1\u03c7\u03ca\u03d0"+
		"\u03dc\u03e3\u03e5\u03eb\u03f4\u03fe\u0408\u0412\u041c\u0426\u0430\u043a"+
		"\u0444\u0447\u044e\u0453\u0460";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}