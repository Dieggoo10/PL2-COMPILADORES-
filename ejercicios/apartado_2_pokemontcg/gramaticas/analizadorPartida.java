import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.antlr.v4.runtime.ParserRuleContext;


public class analizadorPartida extends PokemonTCGBaseListener {

    static class Jugador {
        final String nombre;
        final List<String> mano = new ArrayList<>();
        final List<String> banca = new ArrayList<>();
        final List<String> perdidos = new ArrayList<>();   // sus Pokemon puestos K.O.
        String activo;
        int premios = 6;
        int kos;                // Pokemon del rival que ha puesto K.O.
        int dano;               // dano total infligido
        int ataques, mayorGolpe, turnos;

        Jugador(String nombre) {
            this.nombre = nombre;
        }
    }

    private final Map<String, Jugador> jugadores = new LinkedHashMap<>();
    private final StringBuilder traza = new StringBuilder();
    private Jugador turnoActual;
    private int turnos = 0;
    private String ganador;
    private String motivo;
    private String estadio;


    private String pendiente;      
    private Jugador pendJugador;
    private int pendCantidad;

    // ---------------------------------------------------------------------
    // Evento del Listener
    // ---------------------------------------------------------------------

    @Override
    public void exitEveryRule(ParserRuleContext ctx) {
        if (constructorAst.nombreRegla(ctx).equals("turnSection")) {
            cerrarTurno();
        } else if (constructorAst.esNodo(ctx)) {
            aplicar(constructorAst.extraer(ctx));
        }
    }

    // ---------------------------------------------------------------------
    // Actualizacion del estado segun cada linea
    // ---------------------------------------------------------------------

    void aplicar(astPokemon.Nodo n) {
        if (n.regla.equals("cardBulletLine")) {
            detallar(n.cartas);
            return;
        }
        if (n.regla.equals("subLineDraw") && n.jugadores.isEmpty()) {
            return;   // "- 3 drawn cards." solo detalla el robo anterior
        }
        cerrarPendiente();

        Jugador j = jugador(n.jug(0));
        switch (n.regla) {
            case "turnHeader":
                if (turnos == 0) {
                    volcar("Setup (estado tras la preparacion)");
                }
                turnos++;
                turnoActual = j;
                j.turnos++;
                break;

            // ---- mano ----
            case "drawInitialHandLine":
            case "mulliganDrawLine":
                robar(j, Collections.nCopies(n.num(0), "?"), false);
                break;
            case "mulliganLine":
                j.mano.clear();
                break;
            case "drawAction":
            case "subLineDraw":
                // robar una carta con nombre, N cartas, o "a card"
                List<String> robadas = n.cartas;
                if (robadas.isEmpty()) {
                    robadas = Collections.nCopies(n.numeros.isEmpty() ? 1 : n.num(0), "?");
                }
                robar(j, robadas, n.tiene("and"));   // "... and played them to the Bench"
                break;
            case "cardAddedHandAction":
                j.mano.add(n.cartas.isEmpty() ? "?" : n.carta(0));
                break;
            case "subLineMoveCard":
                if (n.tiene("hand")) {
                    List<String> movidas = n.cartas;
                    if (movidas.isEmpty()) {
                        movidas = Collections.nCopies(n.numeros.isEmpty() ? 1 : n.num(0), "?");
                    }
                    robar(j, movidas, false);
                }
                break;
            case "subLineShuffleHand":
                sacarDeLaMano(j, n.numeros.isEmpty() ? 1 : n.num(0));
                break;
            case "subLineDiscard":
                if (n.refs.isEmpty()) {      // si trae Pokemon, se descarta del tablero, no de la mano
                    if (n.cartas.isEmpty()) {
                        sacarDeLaMano(j, n.num(0));
                    } else {
                        quitar(j, n.carta(0));
                    }
                }
                break;

            // ---- jugar cartas ----
            case "playCardLine":
            case "playAction":
            case "switchAction":
                quitar(j, n.carta(0));
                if (n.tiene("bench")) {
                    j.banca.add(n.carta(0));
                } else if (n.tiene("active spot")) {
                    ponerActivo(j, n.carta(0));
                } else if (n.tiene("stadium spot")) {
                    estadio = n.carta(0);
                }
                break;
            case "attachEnergyAction":
                quitar(j, n.carta(0));
                break;
            case "evolveAction":
            case "subLineEvolve":
                quitar(j, n.carta(1));
                evolucionar(j, n.carta(0), n.carta(1), n.tiene("bench"));
                break;

            // ---- activo y banca ----
            case "retreatAction":
                if (j.activo != null) {
                    j.banca.add(j.activo);
                    j.activo = null;
                }
                break;
            case "subLineSwitch":
            case "activeSpotUpdateAction":
                ponerActivo(duenoDe(n.ref(0), turnoActual), n.ref(0).carta);
                break;

            // ---- combate ----
            case "attackAction":
                Jugador atacante = duenoDe(n.ref(0), turnoActual);
                atacante.ataques++;
                atacante.dano += n.num(0);
                atacante.mayorGolpe = Math.max(atacante.mayorGolpe, n.num(0));
                break;
            case "subLineDamage":      // "X took N damage"
                if (duenoDe(n.ref(0), turnoActual) != turnoActual) {
                    turnoActual.dano += n.num(0);
                }
                break;
            case "subLineDamageCounters":   // "X put N damage counters on Y": cada contador son 10
                if (duenoDe(n.ref(0), j) != j) {
                    j.dano += 10 * n.num(0);
                }
                break;
            case "koAction":
                Jugador perdedor = duenoDe(n.ref(0), turnoActual);
                perdedor.perdidos.add(n.ref(0).carta);
                rival(perdedor).kos++;
                if (n.ref(0).carta.equals(perdedor.activo)) {
                    perdedor.activo = null;
                } else {
                    perdedor.banca.remove(n.ref(0).carta);
                }
                break;
            case "prizeAction":
                j.premios = Math.max(0, j.premios - (n.numeros.isEmpty() ? 1 : n.num(0)));
                break;

            // ---- fin de la partida ----
            case "endSection":
                ganador = j.nombre;
                motivo = n.palabras.get(0);
                break;
            default:
                break;
        }
    }

    // ---------------------------------------------------------------------
    // Operaciones sobre la mano
    // ---------------------------------------------------------------------

    /** Anade cartas a la mano (o a la banca si se jugan directamente). */
    private void robar(Jugador j, List<String> cartas, boolean aBanca) {
        (aBanca ? j.banca : j.mano).addAll(cartas);
        pendiente = aBanca ? "banca" : "revelar";
        pendJugador = j;
    }

    /** Quita una carta concreta de la mano; si no estaba identificada, quita una "?". */
    private void quitar(Jugador j, String carta) {
        if (!j.mano.remove(carta)) {
            j.mano.remove("?");
        }
    }

    /** Quita k cartas cuyo nombre se sabra (o no) en la lista de vinetas que sigue. */
    private void sacarDeLaMano(Jugador j, int k) {
        pendiente = "quitar";
        pendJugador = j;
        pendCantidad = k;
    }

    private void quitarSinNombre(Jugador j, int k) {
        for (int i = 0; i < k; i++) {
            if (!j.mano.remove("?") && !j.mano.isEmpty()) {
                j.mano.remove(j.mano.size() - 1);
            }
        }
    }

    /** Usa una lista de vinetas para detallar la accion anterior. */
    private void detallar(List<String> nombres) {
        if (pendiente == null) {
            return;
        }
        for (String c : nombres) {
            if (pendiente.equals("revelar") && pendJugador.mano.remove("?")) {
                pendJugador.mano.add(c);
            } else if (pendiente.equals("quitar")) {
                quitar(pendJugador, c);
            } else if (pendiente.equals("banca") && pendJugador.banca.contains("?")) {
                pendJugador.banca.set(pendJugador.banca.indexOf("?"), c);
            }
        }
        pendCantidad -= nombres.size();   // las que no aparezcan en la lista se quitan sin nombre
        cerrarPendiente();
    }

    private void cerrarPendiente() {
        if ("quitar".equals(pendiente)) {
            quitarSinNombre(pendJugador, pendCantidad);
        }
        pendiente = null;
    }

    // ---------------------------------------------------------------------
    // Operaciones sobre el tablero
    // ---------------------------------------------------------------------

    /** Pone un Pokemon como activo; el activo anterior (si hay) pasa a la banca. */
    private void ponerActivo(Jugador j, String pokemon) {
        if (pokemon.equals(j.activo)) {
            return;
        }
        j.banca.remove(pokemon);
        if (j.activo != null) {
            j.banca.add(j.activo);
        }
        j.activo = pokemon;
    }

    private void evolucionar(Jugador j, String desde, String hasta, boolean enBanca) {
        int i = j.banca.indexOf(desde);
        boolean esElActivo = desde.equals(j.activo);
        if (esElActivo && (!enBanca || i < 0)) {
            j.activo = hasta;
        } else if (i >= 0) {
            j.banca.set(i, hasta);
        }
    }

    // ---------------------------------------------------------------------
    // Jugadores
    // ---------------------------------------------------------------------

    private Jugador jugador(String nombre) {
        if (nombre == null) {
            return null;
        }
        if (!jugadores.containsKey(nombre)) {
            jugadores.put(nombre, new Jugador(nombre));
        }
        return jugadores.get(nombre);
    }

    private Jugador rival(Jugador j) {
        for (Jugador otro : jugadores.values()) {
            if (otro != j) {
                return otro;
            }
        }
        return j;
    }

    /**
     * Dueno de un Pokemon citado en el log. Si la referencia lo dice ("X's Mew ex"),
     * ese jugador; si solo trae la carta, el unico jugador que la tiene en juego; si
     * hay duda, el jugador por defecto.
     */
    private Jugador duenoDe(astPokemon.Ref ref, Jugador porDefecto) {
        if (ref.dueno != null) {
            return jugador(ref.dueno);
        }
        Jugador unico = null;
        int cuantos = 0;
        for (Jugador j : jugadores.values()) {
            if (ref.carta.equals(j.activo) || j.banca.contains(ref.carta)) {
                unico = j;
                cuantos++;
            }
        }
        return cuantos == 1 ? unico : porDefecto;
    }

    // ---------------------------------------------------------------------
    // Salida
    // ---------------------------------------------------------------------

    void cerrarTurno() {
        cerrarPendiente();
        volcar("Turno " + turnos + " (" + turnoActual.nombre + ")");
    }

    /** Foto del estado de los dos jugadores: se guarda al acabar cada turno. */
    private void volcar(String titulo) {
        traza.append(titulo).append('\n');
        for (Jugador j : jugadores.values()) {
            traza.append("  ").append(j.nombre).append(": mano=").append(textoMano(j))
                 .append(" | premios restantes=").append(j.premios)
                 .append(" | activo=").append(j.activo == null ? "(ninguno)" : j.activo)
                 .append(" | banca=").append(j.banca).append('\n');
        }
    }

    private String textoMano(Jugador j) {
        List<String> conocidas = new ArrayList<>(j.mano);
        conocidas.removeAll(Collections.singleton("?"));
        int sinNombre = j.mano.size() - conocidas.size();
        String s = j.mano.size() + (j.mano.size() == 1 ? " carta" : " cartas");
        if (!conocidas.isEmpty()) {
            s += ": " + String.join(", ", conocidas);
        }
        if (sinNombre > 0) {
            s += " (" + sinNombre + " sin identificar)";
        }
        return s;
    }

    public String traza() {
        return traza.toString();
    }

    public String resumen() {
        if (ganador == null) {
            // algunos logs no traen la linea final: gana quien ha tomado los 6 premios
            for (Jugador j : jugadores.values()) {
                if (j.premios == 0) {
                    ganador = j.nombre;
                    motivo = "todos los premios tomados (deducido, el log no trae linea final)";
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Ganador: ").append(ganador == null ? "(no determinado)" : ganador);
        if (motivo != null) {
            sb.append(" - ").append(constructorAst.limpio(motivo));
        }
        List<String> turnosPorJugador = new ArrayList<>();
        for (Jugador j : jugadores.values()) {
            turnosPorJugador.add(j.nombre + ": " + j.turnos);
        }
        sb.append("\nTurnos totales: ").append(turnos).append(" (")
          .append(String.join(", ", turnosPorJugador)).append(")\n");
        if (estadio != null) {
            sb.append("Estadio en juego: ").append(estadio).append('\n');
        }
        for (Jugador j : jugadores.values()) {
            sb.append("\nJugador ").append(j.nombre).append('\n');
            sb.append("  Pokemon K.O. conseguidos: ").append(j.kos).append('\n');
            sb.append("  Pokemon propios K.O.: ").append(j.perdidos.size()).append(' ').append(j.perdidos).append('\n');
            sb.append("  Premios restantes: ").append(j.premios).append(" (tomados: ").append(6 - j.premios).append(")\n");
            sb.append("  Dano total infligido: ").append(j.dano).append('\n');
            sb.append("  Ataques: ").append(j.ataques).append(" (mayor golpe: ").append(j.mayorGolpe).append(")\n");
            sb.append("  Mano final: ").append(textoMano(j)).append('\n');
            sb.append("  Activo: ").append(j.activo == null ? "(ninguno)" : j.activo).append('\n');
            sb.append("  Banca (").append(j.banca.size()).append("): ").append(j.banca).append('\n');
        }
        return sb.toString();
    }
}