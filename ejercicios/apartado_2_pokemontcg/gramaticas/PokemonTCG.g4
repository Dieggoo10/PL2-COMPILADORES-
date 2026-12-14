grammar PokemonTCG;

/* =========================================================================
 * REGLAS SINTÁCTICAS (PARSER RULES)
 * ========================================================================= */

gameLog
    : setupSection turnSection+ endSection? EOF
    ;

/* --- SECCIÓN DE SETUP --- */
setupSection
    : SETUP NL setupLine+
    ;

setupLine
    : coinFlipChoiceLine
    | coinFlipWinLine
    | coinFlipDecisionLine
    | drawInitialHandLine
    | mulliganLine
    | mulliganRevealedHeader
    | mulliganDrawLine
    | subLineDraw
    | cardBulletLine
    | playCardLine
    ;

coinFlipChoiceLine
    : playerName CHOSE (HEADS | TAILS) FOR THE OPENING COIN FLIP DOT NL
    ;

coinFlipWinLine
    : playerName WON THE COIN TOSS DOT NL
    ;

coinFlipDecisionLine
    : playerName DECIDED TO GO (FIRST | SECOND) DOT NL
    ;

drawInitialHandLine
    : playerName DREW INT CARDS FOR THE OPENING HAND DOT NL
    ;

mulliganLine
    : playerName TOOK (A | INT) (MULLIGAN | MULLIGANS) DOT NL
    ;

mulliganRevealedHeader
    : DASH CARDS_REVEALED_FROM_MULLIGAN INT NL
    ;

mulliganDrawLine
    : playerName DREW INT MORE_WORD? (CARD | CARDS) (BECAUSE playerName TOOK AT LEAST INT MULLIGAN)? DOT NL
    ;

playCardLine
    : playerName PLAYED cardName (TO THE (BENCH | ACTIVE_SPOT | STADIUM_SPOT))? DOT NL
    ;

/* --- SECCIÓN DE TURNOS --- */
turnSection
    : turnHeader (turnAction | checkupSection)*
    ;

turnHeader
    : playerName APOSTROPHE_S TURN NL
    ;

turnAction
    : drawAction
    | playAction
    | attachEnergyAction
    | evolveAction
    | retreatAction
    | switchAction
    | attackAction
    | abilityOrCardEffectAction
    | timeoutAction
    | prizeAction
    | koAction
    | cardAddedHandAction
    | activeSpotUpdateAction
    | discardAction
    | damageCounterAction
    | healAction
    | activateAction
    | effectUsedAction
    | choiceSubLine
    | endTurnAction
    | subLine
    ;

drawAction
    : playerName DREW A CARD DOT NL
    | playerName DREW INT CARDS DOT NL
    | playerName DREW cardName DOT NL
    ;

playAction
    : playerName PLAYED cardName (TO THE (BENCH | ACTIVE_SPOT | STADIUM_SPOT))? DOT NL
    | playerName PLAYED cardName DOT NL
    ;

attachEnergyAction
    : playerName ATTACHED cardName TO pokemonRef (IN THE ACTIVE_SPOT | ON THE BENCH) DOT NL
    ;

evolveAction
    : playerName EVOLVED cardName TO cardName (IN THE ACTIVE_SPOT | ON THE BENCH) DOT NL
    ;

retreatAction
    : playerName RETREATED cardName TO THE BENCH DOT NL
    ;

switchAction
    : playerName PLAYED T_SWITCH DOT NL
    | playerName PLAYED T_SCRAMBLE_SWITCH DOT NL
    | playerName PLAYED T_PRIME_CATCHER DOT NL
    | playerName PLAYED T_BOSS_ORDERS DOT NL
    ;

attackAction
    : pokemonRef USED attackOrAbilityName ON pokemonRef FOR INT DAMAGE (DOT extraDamageClause)* DOT NL
    ;

extraDamageClause
    : pokemonRef TOOK (DASH)? INT (MORE_WORD | LESS) DAMAGE BECAUSE OF (WEAKNESS_TO | RESISTANCE_TO) energyType (WEAKNESS | RESISTANCE)
    | pokemonRef TOOK (DASH)? INT (MORE_WORD | LESS) DAMAGE BECAUSE OF energyType (WEAKNESS | RESISTANCE)
    ;

abilityOrCardEffectAction
    : pokemonRef USED attackOrAbilityName DOT NL
    ;

timeoutAction
    : playerName DIDNT_TAKE_ACTION_IN_TIME DOT NL
    ;

prizeAction
    : playerName TOOK (A | INT) PRIZE (CARD | CARDS) DOT NL
    ;

koAction
    : pokemonRef WAS KNOCKED OUT EXCLAMATION NL
    ;

cardAddedHandAction
    : (A CARD | cardName) WAS ADDED TO playerName APOSTROPHE_S HAND DOT NL
    ;

activeSpotUpdateAction
    : pokemonRef IS NOW IN THE ACTIVE_SPOT DOT NL
    ;

discardAction
    : (INT CARDS WERE | cardName WAS) DISCARDED FROM pokemonRef DOT NL
    ;

damageCounterAction
    : (INT DAMAGE COUNTER WAS PLACED | INT DAMAGE COUNTERS WERE PLACED) ON pokemonRef FOR THE SPECIAL CONDITION specialCondition DOT NL
    ;

healAction
    : DASH? pokemonRef HEALED INT DAMAGE DOT NL
    ;

activateAction
    : cardName WAS ACTIVATED DOT NL
    ;

effectUsedAction
    : pokemonRef APOSTROPHE_S TERA EFFECT WAS USED DOT NL
    ;

endTurnAction
    : playerName ENDED THEIR TURN DOT NL
    ;

/* --- SUB-LÍNEAS --- */
subLine
    : subLineDraw
    | subLineShuffleDeck
    | subLineShuffleHand
    | subLineDiscard
    | subLineAttach
    | subLineEvolve
    | subLineSwitch
    | subLineMoveCard
    | subLineDamageCounters
    | subLinePrizeOperations
    | subLineDamageBreakdownHeader
    | damageBreakdownItem
    | cardBulletLine
    | choiceSubLine
    | subLineSpecialCondition
    | subLineDamage
    | subLineDamagePrevented
    ;

subLineDraw
    : DASH? (INT DRAWN CARDS DOT | playerName DREW (A CARD | INT CARDS | cardName) (AND PLAYED (IT | THEM) TO THE BENCH)? DOT) NL
    ;

subLineShuffleDeck
    : DASH? playerName SHUFFLED (THEIR DECK | cardName INTO THEIR DECK) DOT NL
    ;

subLineShuffleHand
    : DASH? playerName SHUFFLED INT CARDS INTO THEIR DECK DOT NL
    | DASH? playerName SHUFFLED (A CARD | cardName) INTO THEIR DECK DOT NL
    ;

subLineDiscard
    : DASH? (playerName DISCARDED (INT CARDS | cardName) DOT | (INT CARDS WERE | cardName WAS) DISCARDED FROM pokemonRef DOT) NL
    ;

subLineAttach
    : DASH? playerName ATTACHED cardName TO pokemonRef (IN THE ACTIVE_SPOT | ON THE BENCH) DOT NL
    ;

subLineEvolve
    : DASH? playerName EVOLVED cardName TO cardName (IN THE ACTIVE_SPOT | ON THE BENCH) DOT NL
    ;

subLineSwitch
    : DASH? pokemonRef WAS SWITCHED WITH pokemonRef TO BECOME THE ACTIVE POKEMON DOT NL
    ;

subLineMoveCard
    : DASH? playerName MOVED (playerName APOSTROPHE_S)? (INT CARDS | cardName) TO (THEIR HAND | THE PRIZE CARDS) DOT NL
    ;

subLineDamageCounters
    : DASH? playerName PUT (INT | A) DAMAGE (COUNTERS | COUNTER) ON pokemonRef DOT NL
    ;

subLinePrizeOperations
    : DASH? playerName SHUFFLED THEIR PRIZE CARDS DOT NL
    | DASH? playerName PUT INT CARDS ON THE BOTTOM OF THEIR DECK DOT NL
    ;

subLineSpecialCondition
    : DASH? pokemonRef IS (NOW | NO LONGER) specialCondition DOT NL
    ;

specialCondition
    : POISONED | BURNED | ASLEEP | CONFUSED | PARALYZED
    ;

subLineDamage
    : DASH? pokemonRef TOOK INT DAMAGE DOT NL
    ;

subLineDamagePrevented
    : DASH? DAMAGE TO pokemonRef WAS PREVENTED DOT NL
    ;

subLineDamageBreakdownHeader
    : DASH? DAMAGE_BREAKDOWN COLON NL
    ;

damageBreakdownItem
    : BULLET? BASE DAMAGE COLON INT DAMAGE NL
    | BULLET? DAMAGE COLON INT DAMAGE NL
    | BULLET? LPAREN (ITEM | POKEMON_TOOL) RPAREN cardName COLON INT DAMAGE NL
    | BULLET? WEAKNESS_TO energyType COLON INT DAMAGE NL
    | BULLET? RESISTANCE_TO energyType COLON (DASH)? INT DAMAGE NL
    | BULLET? INT ATTACHED ENERGY COLON INT DAMAGE NL
    | BULLET? TOTAL DAMAGE COLON INT DAMAGE NL
    | BULLET? INT DAMAGE (COUNTER | COUNTERS) COLON INT DAMAGE NL
    | BULLET? LPAREN (ITEM | POKEMON_TOOL | STADIUM) RPAREN cardName COLON DASH? INT DAMAGE NL
    | BULLET? LPAREN ATTACK_LABEL RPAREN attackOrAbilityName COLON DASH? INT DAMAGE NL
    | BULLET? LPAREN (ITEM | POKEMON_TOOL | STADIUM | SUPPORTER_LABEL) RPAREN cardName COLON DASH? INT DAMAGE NL
    ;

cardBulletLine
    : BULLET? cardList NL
    ;

choiceSubLine
    : DASH? playerName CHOSE attackOrAbilityName NL
    ;

cardList
    : cardName (COMMA cardName)*
    ;

/* --- CHECKUP Y FIN DE PARTIDA --- */
checkupSection
    : POKEMON_CHECKUP NL (damageCounterAction | subLine)*
    ;

otherEndReason
    : (~(NL | WINS))+?
    ;

endSection
    : ALL_PRIZE_CARDS_TAKEN playerName WINS DOT NL*
    | OPPONENT_TOOK_ALL_PRIZES playerName WINS DOT NL*
    | KNOCKED_OUT_ALL playerName WINS DOT NL*
    | OPPONENT_CONCEDED playerName WINS DOT NL*
    | YOU_CONCEDED playerName WINS DOT NL*
    | KNOCKED_OUT_NO_BENCH playerName WINS DOT NL*
    | NO_BENCHED_POKEMON playerName WINS DOT NL*
    | DECK_OUT playerName WINS DOT NL*
    // Cualquier otro motivo: el juego escribe siempre "[motivo]. [jugador] wins."
    | otherEndReason playerName WINS DOT NL*
    ;

/* --- REFERENCIAS Y NOMBRES --- */
pokemonRef
    : playerName APOSTROPHE_S cardName
    | cardName
    ;

cardName
    : pokemonCard
    | trainerCard
    | energyCard
    ;

pokemonCard
    : CARD_POKEMON_BASIC
    | CARD_POKEMON_EVO
    | CARD_POKEMON_EX
    ;

trainerCard
    : CARD_SUPPORTER
    | CARD_ITEM
    | CARD_TOOL
    | CARD_STADIUM
    | T_SWITCH
    | T_SCRAMBLE_SWITCH
    | T_PRIME_CATCHER
    | T_BOSS_ORDERS
    ;

energyCard
    : CARD_BASIC_ENERGY
    | CARD_SPECIAL_ENERGY
    ;

playerName
    : ID
    ;

attackOrAbilityName
    : (ID | ATTACK_WORD | METAL | THE | OF | IN | ATTACK_LABEL)+
    ;

energyType
    : GRASS | FIGHTING | DARKNESS | PSYCHIC | METAL | FIRE | WATER | LIGHTNING
    ;


/* =========================================================================
 * REGLAS LÉXICAS
 * ========================================================================= */

// Fragmento blindado para cualquier tipo de apóstrofe y caracteres corruptos de encoding
fragment APOS: '\u0027' | '\u2019' | '\u2018' | '`' | '?' | '\uFFFD' | '\u00B4';

CARD_BASIC_ENERGY
    : 'Basic Grass Energy'
    | 'Basic Fighting Energy'
    | 'Basic Darkness Energy'
    | 'Basic Psychic Energy'
    | 'Basic Metal Energy'
    | 'Basic Fire Energy'
    | 'Basic Water Energy'
    | 'Basic Lightning Energy'
    ;

CARD_SPECIAL_ENERGY
    : 'Prism Energy'
    | 'Neo Upper Energy'
    | 'Rocky Fighting Energy'
    ;

CARD_POKEMON_EX
    : 'Lillie' APOS 's Clefairy ex'
    | 'Steven' APOS 's Metagross ex'
    | 'Mega Lucario ex'
    | 'Mega Latias ex'
    | 'Mega Venusaur ex'
    | 'Mega Mawile ex'
    | 'Mega Skarmory ex'
    | 'Meowth ex'
    | 'Mew ex'
    | 'Fezandipiti ex'
    | 'Dragapult ex'
    | 'Jellicent ex'
    | 'Hydreigon ex'
    | 'Pecharunt ex'
    | 'Teal Mask Ogerpon ex'
    | 'N' APOS 's Zoroark ex'
    | 'Genesect ex'
    ;

CARD_POKEMON_BASIC
    : 'Steven' APOS 's Beldum'
    | 'N' APOS 's Zorua'
    | 'N' APOS 's Zekrom'
    | 'N' APOS 's Reshiram'
    | 'N' APOS 's Darumaka'
    | 'Deino'
    | 'Latios'
    | 'Riolu'
    | 'Solrock'
    | 'Dreepy'
    | 'Frillish'
    | 'Duskull'
    | 'Bulbasaur'
    | 'Chikorita'
    | 'Makuhita'
    | 'Lunatone'
    | 'Okidogi'
    | 'Fan Rotom'
    | 'Hoothoot'
    ;

CARD_POKEMON_EVO
    : 'Steven' APOS 's Metang'
    | 'N' APOS 's Darmanitan'
    | 'Zweilous'
    | 'Drakloak'
    | 'Dusclops'
    | 'Dusknoir'
    | 'Ivysaur'
    | 'Bayleef'
    | 'Meganium'
    | 'Hariyama'
    | 'Noctowl'
    ;

CARD_SUPPORTER
    : 'Lillie' APOS 's Determination'
    | 'Black Belt' APOS 's Training'
    | 'Team Rocket' APOS 's Petrel'
    | 'Janine' APOS 's Secret Art'
    | 'Colress' APOS 's Tenacity'
    | 'Wally' APOS 's Compassion'
    | 'Lana' APOS 's Aid'
    | 'Hilda'
    | 'Judge'
    | 'Dawn'
    | 'Crispin'
    | 'Cyrano'
    | 'Salvatore'
    | 'Tarragon'
    ;

CARD_ITEM
    : 'Buddy-Buddy Poffin'
    | 'Ultra Ball'
    | 'Pok' ('e' | '\u00E9' | '\uFFFD' | '?') ' Pad'
    | 'Night Stretcher'
    | 'Rare Candy'
    | 'Energy Recycler'
    | 'Energy Search'
    | 'Bug Catching Set'
    | 'Redeemable Ticket'
    | 'Fighting Gong'
    | 'Unfair Stamp'
    | 'N' APOS 's PP Up'
    ;

CARD_TOOL
    : 'Air Balloon'
    | 'Maximum Belt'
    | 'Binding Mochi'
    | 'Hero' APOS 's Cape'
    | 'Powerglass'
    | 'Premium Power Pro'
    ;

CARD_STADIUM
    : 'Forest of Vitality'
    | 'Grand Tree'
    | 'Full Metal Lab'
    | 'Gravity Mountain'
    | 'Jamming Tower'
    | 'N' APOS 's Castle'
    ;

T_SWITCH: 'Switch';
T_SCRAMBLE_SWITCH: 'Scramble Switch';
T_PRIME_CATCHER: 'Prime Catcher';
T_BOSS_ORDERS: 'Boss' APOS 's Orders';

SETUP: 'Setup';
TURN: 'Turn'| 'turn';
POKEMON_CHECKUP: 'Pok' ('e' | '\u00E9' | '\uFFFD' | '?') 'mon Checkup';

ALL_PRIZE_CARDS_TAKEN: 'All Prize cards taken.';
OPPONENT_TOOK_ALL_PRIZES: 'Opponent took all of their Prize cards.';
KNOCKED_OUT_ALL: 'Knocked Out all your opponent' APOS 's Pok' ('e' | '\u00E9' | '\uFFFD' | '?') 'mon in play and took all your Prize cards.';
OPPONENT_CONCEDED: 'Opponent conceded.';
YOU_CONCEDED: 'You conceded.';
KNOCKED_OUT_NO_BENCH: 'Knocked Out with no Benched Pok' ('e' | '\u00E9' | '\uFFFD' | '?') 'mon.';
DECK_OUT: 'Your deck ran out of cards.';
NO_BENCHED_POKEMON: 'No Benched Pok' ('e' | '\u00E9' | '\uFFFD' | '?') 'mon' (~[.\r\n])* '.';
WINS: 'wins';

DREW: 'drew' | 'Drew';
CARD: 'card' | 'Card';
CARDS: 'cards' | 'Cards';
PRIZE: 'Prize' | 'prize';
DAMAGE: 'damage' | 'Damage';
MULLIGAN: 'mulligan' | 'Mulligan';
MULLIGANS: 'mulligans' | 'Mulligans';
DRAWN: 'drawn' | 'Drawn';
ENERGY: 'Energy' | 'energy';
A: 'a' | 'A';

CHOSE: 'chose';
WON: 'won';
DECIDED: 'decided';
PLAYED: 'played';
ATTACHED: 'attached';
EVOLVED: 'evolved';
RETREATED: 'retreated';
USED: 'used';
TOOK: 'took';
ADDED: 'added';
DISCARDED: 'discarded';
SHUFFLED: 'shuffled';
MOVED: 'moved';
PUT: 'put';
PLACED: 'placed';
HEALED: 'healed';
ACTIVATED: 'activated';
ENDED: 'ended';
SWITCHED: 'switched';

FOR: 'for';
THE: 'the' | 'The';
TO: 'to';
ON: 'on';
WAS: 'was';
WERE: 'were';
IS: 'is';
NOW: 'now';
IN: 'in';
FROM: 'from';
THEIR: 'their';
INTO: 'into';
OF: 'of';
BECAUSE: 'because';
MORE_WORD: 'more';
LESS: 'less';
WITH: 'with';
BECOME: 'become';
AT: 'at';
LEAST: 'least';
AND: 'and';
THEM: 'them';
IT: 'it';

HEADS: 'heads';
TAILS: 'tails';
OPENING: 'opening';
COIN: 'coin';
FLIP: 'flip';
TOSS: 'toss';
GO: 'go';
FIRST: 'first';
SECOND: 'second';
HAND: 'hand';
KNOCKED: 'Knocked';
OUT: 'Out';
DECK: 'deck';
COUNTERS: 'counters';
COUNTER: 'counter';
BOTTOM: 'bottom';
ACTIVE: 'Active';
BENCH: 'Bench';
STADIUM: 'Stadium';
SPOT: 'Spot';
POKEMON: 'Pok' ('e' | '\u00E9' | '\uFFFD' | '?') 'mon';
POISONED: 'Poisoned';
BURNED: 'Burned';
ASLEEP: 'Asleep';
CONFUSED: 'Confused';
PARALYZED: 'Paralyzed';
NO: 'no';
LONGER: 'longer';
TERA: 'Tera';
EFFECT: 'effect';
PREVENTED: 'prevented';
SPECIAL: 'Special';
CONDITION: 'Condition';
REVEALED: 'revealed';
BASE: 'Base';
TOTAL: 'Total';
ITEM: 'Item';
ATTACK_LABEL: 'Attack';
SUPPORTER_LABEL: 'Supporter';
WEAKNESS: 'Weakness';
RESISTANCE: 'Resistance';

ACTIVE_SPOT: 'Active Spot';
STADIUM_SPOT: 'Stadium spot';
DAMAGE_BREAKDOWN: 'Damage breakdown';
POKEMON_TOOL: 'Pok' ('e' | '\u00E9' | '\uFFFD' | '?') 'mon ' ('Tool' | 'tool');
WEAKNESS_TO: 'Weakness to';
RESISTANCE_TO: 'Resistance to';
CARDS_REVEALED_FROM_MULLIGAN: 'Cards revealed from Mulligan';
DIDNT_TAKE_ACTION_IN_TIME: 'didn' APOS 't take an action in time';

GRASS: 'Grass';
FIGHTING: 'Fighting';
DARKNESS: 'Darkness';
PSYCHIC: 'Psychic';
METAL: 'Metal';
FIRE: 'Fire';
WATER: 'Water';
LIGHTNING: 'Lightning';

DASH: '-';
BULLET: '\u2022' | '\u00B7';
DOT: '.';
COMMA: ',';
COLON: ':';
EXCLAMATION: '!';
LPAREN: '(';
RPAREN: ')';

APOSTROPHE_S: APOS 's';

INT: [0-9]+;

ATTACK_WORD
    : 'Accelerating' | 'Stab' | 'Aura' | 'Jab' | 'X-Boot' | 'Stomp'
    | 'Mega' | 'Brave' | 'Cosmic' | 'Beam' | 'Recon' | 'Directive' | 'Power' | 'Press'
    | 'Phantom' | 'Dive' | 'Flip' | 'Script' | 'Trade' | 'Night' | 'Joker' | 'Rampaging'
    | 'Thunder' | 'Solar' | 'Transfer' | 'Cruel' | 'Arrow' | 'Teal' | 'Dance' | 'Jungle'
    | 'Dump' | 'Rolling' | 'Tackle' | 'Myriad' | 'Leaf' | 'Shower' | 'Virtuous' | 'Flame'
    | 'Back' | 'Draft' | 'Corkscrew' | 'Punch' | 'Metallic' | 'Signal' | 'Petty' | 'Grudge'
    | 'Crashing' | 'Headbutt' | 'Subjugating' | 'Chains' | 'Shred' | 'Bind' | 'Down'
    | 'Lunar' | 'Cycle' | 'Heave-Ho' | 'Catcher' | 'Wild' | 'Fan' | 'Call' | 'Last-Ditch' | 'Catch'
    | 'Cursed' | 'Blast' | 'Scratch'
    ;

// Cualquier letra o dígito Unicode (nombres como ÈricTwo o Ñandú).
ID: [\p{L}\p{N}_]+;

NL: ('\r'? '\n')+;

// Absorbe de forma tolerante espacios normales y codificaciones invisibles corruptas
WS: [ \t\u00A0\u1680\u2000-\u200B\u202F\u205F\u3000\u00C2]+ -> skip;
BOM: '\uFEFF' -> skip;