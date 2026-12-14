import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.misc.Interval;
import org.antlr.v4.runtime.tree.ParseTree;

/**
 * La partida tal como la ve el narrador: preparación, lista de turnos y final.
 *
 * Se construye recorriendo el árbol sintáctico de ANTLR. Cada línea del log
 * es un Evento; los datos de la línea (jugadores, cartas, Pokémon, números,
 * nombre del ataque) los extrae constructorAst.extraer, de la PL1.
 *
 * Las sub-líneas (las que empiezan por "-") cuentan los efectos de la línea
 * principal anterior, así que se cuelgan de ella como "detalles"; las listas
 * de cartas ("• A, B, C") se cuelgan del evento al que detallan.
 */
public class Partida {

    /** Una línea del log ya interpretada. */
    public static class Evento {
        public final String tipo;              // nombre de la regla (attackAction, koAction...)
        public final astPokemon.Nodo datos;    // jugadores, cartas, refs, números, nombre
        public final boolean sub;              // la línea empezaba por "-" o "•"
        public final String texto;             // la línea original (para depurar)
        public final List<Evento> detalles = new ArrayList<>();   // sub-líneas que la siguen
        public final List<String> lista = new ArrayList<>();      // cartas de una línea "• A, B"
        public final List<Evento> extras = new ArrayList<>();     // debilidad/resistencia de un ataque
        public String energia;                 // tipo de energía (debilidad, resistencia, desglose)

        Evento(String tipo, astPokemon.Nodo datos, boolean sub, String texto) {
            this.tipo = tipo;
            this.datos = datos;
            this.sub = sub;
            this.texto = texto;
        }

        public String jugador() { return datos.jug(0); }
        public String carta(int i) { return datos.carta(i); }
        public astPokemon.Ref ref(int i) { return datos.ref(i); }
        public int num(int i) { return datos.num(i); }
        public boolean tiene(String palabra) { return datos.tiene(palabra); }
    }

    public static class Turno {
        public final String jugador;
        public final int numero;            // número de turno en la partida (1, 2, 3...)
        public final int numeroJugador;     // número de turno de ese jugador
        public final List<Evento> eventos = new ArrayList<>();

        Turno(String jugador, int numero, int numeroJugador) {
            this.jugador = jugador;
            this.numero = numero;
            this.numeroJugador = numeroJugador;
        }
    }

    public enum Categoria { POKEMON, ENTRENADOR, PARTIDARIO, OBJETO, HERRAMIENTA, ESTADIO, ENERGIA }

    public final List<String> jugadores = new ArrayList<>();
    public final List<Evento> preparacion = new ArrayList<>();
    public final List<Turno> turnos = new ArrayList<>();
    public Evento fin;                                          // null si el log no trae la línea final
    public String motivoFin;                                    // texto del motivo si no es uno de los conocidos
    public final Map<String, Categoria> categorias = new HashMap<>();

    // ------------------------------------------------------------------
    // Construcción desde el árbol
    // ------------------------------------------------------------------

    public static Partida desdeArbol(PokemonTCGParser.GameLogContext arbol) {
        Partida p = new Partida();
        p.clasificarCartas(arbol);
        Map<String, Integer> turnosPorJugador = new HashMap<>();
        for (ParseTree h : arbol.children) {
            if (h instanceof PokemonTCGParser.SetupSectionContext) {
                for (ParseTree l : ((ParserRuleContext) h).children) {
                    if (l instanceof ParserRuleContext) p.anadirLineas((ParserRuleContext) l, p.preparacion);
                }
            } else if (h instanceof PokemonTCGParser.TurnSectionContext) {
                PokemonTCGParser.TurnSectionContext t = (PokemonTCGParser.TurnSectionContext) h;
                String jugador = p.normalizar(t.turnHeader().playerName().getText());
                p.registrar(jugador);
                int n = turnosPorJugador.merge(jugador, 1, Integer::sum);
                Turno turno = new Turno(jugador, p.turnos.size() + 1, n);
                for (ParseTree l : t.children) {
                    if (l instanceof PokemonTCGParser.CheckupSectionContext) {
                        // La revisión entre turnos se guarda como un evento con sus líneas dentro.
                        ParserRuleContext c = (ParserRuleContext) l;
                        Evento rev = new Evento("checkupSection", new astPokemon.Nodo("checkupSection",
                                c.getStart().getLine()), false, "Pokémon Checkup");
                        turno.eventos.add(rev);
                        for (ParseTree x : c.children) {
                            if (x instanceof ParserRuleContext) p.anadirLineas((ParserRuleContext) x, rev.detalles);
                        }
                    } else if (l instanceof PokemonTCGParser.TurnActionContext) {
                        p.anadirLineas((ParserRuleContext) l, turno.eventos);
                    }
                }
                p.turnos.add(turno);
            } else if (h instanceof PokemonTCGParser.EndSectionContext) {
                ParserRuleContext c = (ParserRuleContext) h;
                p.fin = p.evento(c);
                // El motivo es la primera palabra-token (ALL_PRIZE_CARDS_TAKEN, OPPONENT_CONCEDED...).
                p.fin.energia = PokemonTCGLexer.VOCABULARY.getSymbolicName(c.getStart().getType());
                PokemonTCGParser.OtherEndReasonContext otro = ((PokemonTCGParser.EndSectionContext) c).otherEndReason();
                if (otro != null) {
                    // Motivo no previsto en la gramática: se guarda su texto tal cual.
                    p.fin.energia = "OTRO";
                    p.motivoFin = otro.getStart().getInputStream().getText(
                            org.antlr.v4.runtime.misc.Interval.of(otro.getStart().getStartIndex(),
                                                                  otro.getStop().getStopIndex()));
                }
            }
        }
        return p;
    }

    /**
     * Baja por las reglas envoltorio (setupLine, turnAction, subLine) hasta la
     * línea concreta y la añade a la lista, colgando sub-líneas y listas de
     * cartas del evento al que pertenecen.
     */
    private void anadirLineas(ParserRuleContext ctx, List<Evento> destino) {
        String regla = constructorAst.nombreRegla(ctx);
        if (constructorAst.ENVOLTORIOS.contains(regla)) {
            for (ParseTree h : ctx.children) {
                if (h instanceof ParserRuleContext) anadirLineas((ParserRuleContext) h, destino);
            }
            return;
        }
        Evento e = evento(ctx);
        if (regla.equals("cardBulletLine")) {
            Evento ultimo = ultimoDetallable(destino);
            if (ultimo != null) {
                ultimo.lista.addAll(e.datos.cartas);
            } else {
                destino.add(e);
            }
            return;
        }
        boolean desglose = regla.equals("damageBreakdownItem") || regla.equals("subLineDamageBreakdownHeader");
        if ((e.sub || desglose) && !destino.isEmpty()) {
            Evento padre = destino.get(destino.size() - 1);
            if (desglose) {
                // El desglose del daño se cuelga del último ataque de la lista.
                for (int i = destino.size() - 1; i >= 0; i--) {
                    if (destino.get(i).tipo.equals("attackAction")) { padre = destino.get(i); break; }
                }
            }
            padre.detalles.add(e);
            return;
        }
        destino.add(e);
    }

    /** El evento al que se refiere una lista "• A, B": la última sub-línea, o la última línea. */
    private static Evento ultimoDetallable(List<Evento> lista) {
        if (lista.isEmpty()) return null;
        Evento ultimo = lista.get(lista.size() - 1);
        return ultimo.detalles.isEmpty() ? ultimo : ultimo.detalles.get(ultimo.detalles.size() - 1);
    }

    /** Crea el evento de una línea con los datos que extrae el constructor del AST de la PL1. */
    private Evento evento(ParserRuleContext ctx) {
        String regla = constructorAst.nombreRegla(ctx);
        astPokemon.Nodo datos = constructorAst.extraer(ctx);
        // Nombres de jugador normalizados (algunos logs traen basura de codificación delante).
        for (int i = 0; i < datos.jugadores.size(); i++) {
            datos.jugadores.set(i, normalizar(datos.jugadores.get(i)));
        }
        for (int i = 0; i < datos.refs.size(); i++) {
            astPokemon.Ref r = datos.refs.get(i);
            if (r.dueno != null) datos.refs.set(i, new astPokemon.Ref(normalizar(r.dueno), r.carta));
        }
        int primero = ctx.getStart().getType();
        boolean sub = primero == PokemonTCGLexer.DASH || primero == PokemonTCGLexer.BULLET;
        Evento e = new Evento(regla, datos, sub, textoOriginal(ctx));
        if (regla.equals("setupSection") || regla.equals("turnHeader")) return e;
        if (regla.startsWith("coinFlip") || regla.equals("drawInitialHandLine") || regla.startsWith("mulligan")) {
            for (String j : datos.jugadores) registrar(j);
        }
        // Tipo de energía de un desglose ("Weakness to Grass: 240 damage").
        for (ParseTree h : ctx.children) {
            if (h instanceof PokemonTCGParser.EnergyTypeContext) e.energia = h.getText();
        }
        // Debilidad o resistencia de un ataque: cláusulas extra de la misma línea.
        if (ctx instanceof PokemonTCGParser.AttackActionContext) {
            for (PokemonTCGParser.ExtraDamageClauseContext c : ((PokemonTCGParser.AttackActionContext) ctx).extraDamageClause()) {
                Evento x = evento(c);
                x.energia = c.energyType().getText();
                e.extras.add(x);
            }
        }
        return e;
    }

    // ------------------------------------------------------------------
    // Jugadores
    // ------------------------------------------------------------------

    private void registrar(String jugador) {
        if (jugador != null && !jugadores.contains(jugador)) jugadores.add(jugador);
    }

    /**
     * Algunos logs traen caracteres basura pegados al nombre ("áZeredev").
     * Si quitándolos sale un jugador ya conocido, es ese jugador.
     */
    String normalizar(String nombre) {
        if (nombre == null || jugadores.contains(nombre)) return nombre;
        String limpio = nombre.replaceAll("[^A-Za-z0-9_]", "");
        for (String j : jugadores) {
            if (j.replaceAll("[^A-Za-z0-9_]", "").equals(limpio)) return j;
        }
        return nombre;
    }

    public String rival(String jugador) {
        for (String j : jugadores) {
            if (!j.equals(jugador)) return j;
        }
        return null;
    }

    // ------------------------------------------------------------------
    // Clase de cada carta (para decir "a Riolu" pero "Ultra Ball")
    // ------------------------------------------------------------------

    private void clasificarCartas(ParseTree t) {
        if (t instanceof PokemonTCGParser.CardNameContext) {
            ParserRuleContext tipo = (ParserRuleContext) ((ParserRuleContext) t).getChild(0);
            String nombre = constructorAst.limpio(t.getText());
            Categoria c;
            if (tipo instanceof PokemonTCGParser.PokemonCardContext) {
                c = Categoria.POKEMON;
            } else if (tipo instanceof PokemonTCGParser.EnergyCardContext) {
                c = Categoria.ENERGIA;
            } else {
                switch (tipo.getStart().getType()) {
                    case PokemonTCGLexer.CARD_SUPPORTER:
                    case PokemonTCGLexer.T_BOSS_ORDERS:
                        c = Categoria.PARTIDARIO; break;
                    case PokemonTCGLexer.CARD_TOOL: c = Categoria.HERRAMIENTA; break;
                    case PokemonTCGLexer.CARD_STADIUM: c = Categoria.ESTADIO; break;
                    default: c = Categoria.OBJETO; break;
                }
            }
            categorias.put(nombre, c);
            return;
        }
        for (int i = 0; i < t.getChildCount(); i++) clasificarCartas(t.getChild(i));
    }

    public Categoria categoria(String carta) {
        return categorias.getOrDefault(carta, Categoria.ENTRENADOR);
    }

    public boolean esPokemon(String carta) {
        return categoria(carta) == Categoria.POKEMON;
    }

    private static String textoOriginal(ParserRuleContext c) {
        Token a = c.getStart();
        Token b = c.getStop();
        if (b == null || b.getStopIndex() < a.getStartIndex()) return "";
        return a.getInputStream().getText(Interval.of(a.getStartIndex(), b.getStopIndex())).strip();
    }
}
