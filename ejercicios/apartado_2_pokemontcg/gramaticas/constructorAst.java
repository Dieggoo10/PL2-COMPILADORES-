import java.util.Arrays;
import java.util.List;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;

/**
 * Visitor que convierte el arbol de ANTLR en el AST propio.
 *
 * - Las reglas auxiliares (playerName, cardName, pokemonRef...) no generan nodo:
 *   sus datos se guardan en el nodo de la linea que las contiene.
 * - Las reglas "envoltorio" (turnAction, subLine, setupLine) solo eligen una
 *   alternativa, asi que tampoco generan nodo.
 * - Todas las demas reglas (una por linea del log) generan un nodo.
 */
public class constructorAst extends PokemonTCGBaseVisitor<astPokemon.Nodo> {

    static final List<String> AUXILIARES = Arrays.asList("playerName", "cardName", "pokemonCard",
            "trainerCard", "energyCard", "pokemonRef", "cardList", "attackOrAbilityName",
            "energyType", "specialCondition");
    static final List<String> ENVOLTORIOS = Arrays.asList("setupLine", "turnAction", "subLine");

    static String nombreRegla(ParseTree ctx) {
        return PokemonTCGParser.ruleNames[((ParserRuleContext) ctx).getRuleIndex()];
    }

    /** true si la regla corresponde a una linea (o seccion) del log y por tanto tiene nodo. */
    static boolean esNodo(ParseTree ctx) {
        String r = nombreRegla(ctx);
        return !AUXILIARES.contains(r) && !ENVOLTORIOS.contains(r);
    }

    @Override
    public astPokemon.Nodo visitChildren(RuleNode nodo) {
        ParserRuleContext ctx = (ParserRuleContext) nodo;
        astPokemon.Nodo n = esNodo(ctx) ? extraer(ctx) : null;
        astPokemon.Nodo hijoUnico = null;
        for (ParseTree h : ctx.children) {
            if (h instanceof ParserRuleContext && !AUXILIARES.contains(nombreRegla(h))) {
                astPokemon.Nodo hijo = visit(h);
                if (n == null) {
                    hijoUnico = hijo;        // envoltorio: devuelve el nodo de su alternativa
                } else {
                    n.hijos.add(hijo);
                }
            }
        }
        return n != null ? n : hijoUnico;
    }

    /** Crea el nodo de una regla y rellena sus datos mirando solo a sus hijos directos. */
    static astPokemon.Nodo extraer(ParserRuleContext ctx) {
        String regla = nombreRegla(ctx);
        astPokemon.Nodo n = new astPokemon.Nodo(regla, ctx.getStart().getLine());
        if (regla.equals("switchAction")) {
            // la carta es un token (T_SWITCH...), no la regla cardName
            n.cartas.add(ctx.getChild(2).getText());
        }
        for (ParseTree h : ctx.children) {
            if (h instanceof TerminalNode) {
                String t = h.getText();
                if (t.matches("[0-9]+")) {
                    n.numeros.add(Integer.parseInt(t));
                } else if (Character.isLetter(t.charAt(0))) {
                    n.palabras.add(limpio(t));
                }
                continue;
            }
            ParserRuleContext c = (ParserRuleContext) h;
            switch (nombreRegla(c)) {
                case "playerName":
                    n.jugadores.add(c.getText());
                    break;
                case "cardName":
                    n.cartas.add(limpio(c.getText()));
                    break;
                case "pokemonRef":
                    n.refs.add(leerRef(c));
                    break;
                case "cardList":
                    for (ParseTree carta : c.children) {
                        if (carta instanceof ParserRuleContext) {
                            n.cartas.add(limpio(carta.getText()));
                        }
                    }
                    break;
                case "attackOrAbilityName":
                    n.nombre = limpio(textoOriginal(c));
                    break;
                case "specialCondition":
                    n.nombre = c.getText();
                    break;
                default:
                    break;
            }
        }
        return n;
    }

    private static astPokemon.Ref leerRef(ParserRuleContext ref) {
        String dueno = null;
        String carta = null;
        for (ParseTree h : ref.children) {
            if (h instanceof ParserRuleContext) {
                if (nombreRegla(h).equals("playerName")) {
                    dueno = h.getText();
                } else {
                    carta = limpio(h.getText());
                }
            }
        }
        return new astPokemon.Ref(dueno, carta);
    }

    /** Texto de la regla tal como esta en el log (con espacios). */
    private static String textoOriginal(ParserRuleContext c) {
        Token a = c.getStart();
        Token b = c.getStop();
        return a.getInputStream().getText(Interval.of(a.getStartIndex(), b.getStopIndex()));
    }

    /**
     * El log mezcla varios apostrofes (' y las comillas tipograficas) y la e de
     * "Pokemon" sale a veces rota. Se normaliza para que una misma carta se escriba
     * siempre igual. Caracteres no ASCII con su codigo para no depender de la codificacion.
     */
    static String limpio(String s) {
        char e = (char) 0x00E9;
        String raros = "[" + (char) 0x2019 + (char) 0x2018 + (char) 0x00B4 + (char) 0xFFFD + "`?]";
        return s.replaceAll("Pok[e" + e + (char) 0xFFFD + "?]", "Pok" + e).replaceAll(raros, "'");
    }
}