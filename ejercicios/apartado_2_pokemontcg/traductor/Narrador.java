import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Convierte la partida en una retransmisión: narración en directo, en
 * presente, con el ritmo y las exclamaciones de un comentarista deportivo.
 * Las exclamaciones se reservan para lo importante (golpes fuertes, K.O.,
 * premios, evoluciones a Mega o ex, el final), para que sigan destacando.
 *
 * Estructura: un párrafo de introducción (preparación), uno por turno y uno
 * de cierre con el resultado.
 *
 * Dentro de cada turno los eventos se recorren en orden y se convierten en
 * "acciones" (cláusulas que empiezan por el verbo, con un sujeto) o en frases
 * completas (ataques, K.O., premios). Las acciones seguidas del mismo jugador
 * se juntan en una sola frase ("roba una carta, baja a Riolu a la banca y
 * juega Switch"), y cuando el sujeto ya se ha nombrado se omite y se usa un
 * conector ("Ahora, ...").
 *
 * El narrador lleva el estado de la partida (premios tomados, K.O.,
 * Pokémon activo de cada jugador, mayor daño visto) para elegir la expresión
 * según el contexto: no se cuenta igual el último premio que el primero, ni
 * un ataque de 30 que uno de 270.
 */
public class Narrador {

    private final Partida p;
    private final Variador v;
    private final List<String> parrafos = new ArrayList<>();

    // ---- estado de la partida ----
    private final Map<String, Integer> premios = new HashMap<>();   // premios tomados por cada jugador
    private final Map<String, Integer> kos = new HashMap<>();       // Pokémon rivales derribados
    private final Map<String, String> activo = new HashMap<>();     // Pokémon activo de cada jugador
    private int mayorDano;
    private String mayorDanoTexto;
    private String turnoDe;                 // jugador del turno que se está contando
    private String recien;                  // carta que el jugador acaba de robar o buscar...
    private String mencionAnterior;         // ...y la que se mencionó en la acción anterior (para "lo bajó")
    private String perdioUnPokemon;         // jugador que perdió un Pokémon en el turno anterior
    private String perdidoNombre;
    private boolean partidaDecidida;        // ya se ha contado el último premio

    // ---- párrafo en construcción ----
    private final List<String> frases = new ArrayList<>();
    private final List<String> acciones = new ArrayList<>();
    private String sujetoAcciones;
    private String ultimoSujeto;
    private String apertura;                // inicio de la primera frase del turno, con {J}

    // ---- eventos del turno ----
    private List<Partida.Evento> cola;
    private int pos;

    public Narrador(Partida p, long semilla) {
        this.p = p;
        this.v = new Variador(semilla);
        for (String j : p.jugadores) {
            premios.put(j, 0);
            kos.put(j, 0);
        }
    }

    public String narrar() {
        narrarPreparacion();
        for (Partida.Turno t : p.turnos) narrarTurno(t);
        narrarFinal();
        return String.join("\n\n", parrafos) + "\n";
    }

    // =================================================================
    // Construcción de párrafos
    // =================================================================

    /** Añade una acción (cláusula sin sujeto, empezando por el verbo) de un jugador. */
    private void accion(String sujeto, String clausula) {
        if (clausula == null || clausula.isBlank()) return;
        if (!acciones.isEmpty() && (!sujeto.equals(sujetoAcciones) || acciones.size() >= 3)) volcar();
        sujetoAcciones = sujeto;
        acciones.add(clausula);
        // Una cláusula larga (con sus efectos tras ":") va sola en su frase.
        if (clausula.contains(":") || clausula.length() > 100) volcar();
    }

    /** Añade una frase completa; sujeto es el jugador al que se refiere (para los pronombres). */
    private void frase(String texto, String sujeto) {
        volcar();
        abrirTurno();
        frases.add(Texto.frase(texto));
        ultimoSujeto = sujeto;
    }

    /** Si el turno empieza con una frase completa, antes se presenta el turno con una frase corta. */
    private void abrirTurno() {
        if (apertura == null) return;
        frases.add(Texto.frase(Texto.rellenar(v.elige("turnoSolo",
                "¡turno para {J}!", "le toca mover a {J}", "¡atención, que mueve {J}!"), "J", turnoDe)));
        apertura = null;
        ultimoSujeto = turnoDe;
    }

    /** Convierte las acciones acumuladas en una frase. */
    private void volcar() {
        if (acciones.isEmpty()) return;
        String cuerpo = Texto.lista(acciones);
        String s;
        if (apertura != null) {
            String ap = Texto.rellenar(apertura, "J", sujetoAcciones);
            s = ap + (ap.endsWith("! ") ? Texto.mayuscula(cuerpo) : cuerpo);
            apertura = null;
        } else if (sujetoAcciones.equals(ultimoSujeto) && !frases.isEmpty()
                   && (cuerpo.startsWith("la ") || cuerpo.startsWith("lo "))) {
            s = cuerpo;                      // "La juega de inmediato", sin conector delante
        } else if (sujetoAcciones.equals(ultimoSujeto) && !frases.isEmpty()) {
            s = v.elige("conector", "ahora, ", "a continuación, ", "sin perder tiempo, ", "acto seguido, ", "", "además, ", "y ojo, que ") + cuerpo;
        } else {
            s = nombre(sujetoAcciones) + " " + cuerpo;
        }
        frases.add(Texto.frase(s));
        ultimoSujeto = sujetoAcciones;
        acciones.clear();
    }

    private void cerrarParrafo() {
        volcar();
        if (!frases.isEmpty()) parrafos.add(String.join(" ", frases));
        frases.clear();
        ultimoSujeto = null;
        apertura = null;
    }

    /** Nombre del jugador como sujeto; a veces "su rival" si ya está claro de quién se habla. */
    private String nombre(String jugador) {
        if (turnoDe != null && !jugador.equals(turnoDe) && turnoDe.equals(ultimoSujeto)
                && p.jugadores.size() == 2 && v.probabilidad(0.3)) {
            return "su rival";
        }
        return jugador;
    }

    // =================================================================
    // Referencias a cartas y Pokémon
    // =================================================================

    /** Carta como complemento directo: "a Riolu" (Pokémon, con a personal) o "Ultra Ball". */
    private String objeto(String carta) {
        return p.esPokemon(carta) ? "a " + carta : carta;
    }

    /** Dueño de un Pokémon citado: el que dice el log o, si no lo dice, el jugador del turno. */
    private String dueno(astPokemon.Ref r) {
        return r.dueno != null ? r.dueno : turnoDe;
    }

    /**
     * Pokémon como sujeto o tras preposición, desde el punto de vista de 'quien':
     * "su Riolu" o "el Riolu de X". Si el log no dice de quién es, solo el nombre
     * (no se supone el dueño, para no inventar).
     */
    private String pokemon(astPokemon.Ref r, String quien) {
        if (r == null) return "un Pokémon";
        String d = r.dueno;
        if (d == null) return r.carta;
        return d.equals(quien) ? "su " + r.carta : "el " + r.carta + " de " + d;
    }

    /** Pokémon como complemento directo: "a su Riolu" o "al Riolu de X". */
    private String aPokemon(astPokemon.Ref r, String quien) {
        String s = pokemon(r, quien);
        return s.startsWith("el ") ? "al " + s.substring(3) : "a " + s;
    }

    /** "de su Riolu" o "del Riolu de X". */
    private String dePokemon(astPokemon.Ref r, String quien) {
        String s = pokemon(r, quien);
        return s.startsWith("el ") ? "del " + s.substring(3) : "de " + s;
    }

    /** Lista de cartas entre paréntesis, solo si es corta: " (A, B y C)". */
    private static String entreParentesis(List<String> cartas) {
        return !cartas.isEmpty() && cartas.size() <= 3 ? " (" + Texto.lista(Texto.agrupar(cartas, "")) + ")" : "";
    }

    /** "dos Basic Fighting Energy", "una Basic Grass Energy y una Prism Energy". */
    private static String energias(List<String> cartas) {
        Map<String, Integer> cuenta = new LinkedHashMap<>();
        for (String c : cartas) cuenta.merge(c, 1, Integer::sum);
        List<String> partes = new ArrayList<>();
        cuenta.forEach((c, n) -> partes.add(Texto.numero(n, true) + " " + c));
        return Texto.lista(partes);
    }

    // =================================================================
    // Preparación
    // =================================================================

    private void narrarPreparacion() {
        List<String> js = p.jugadores;
        if (js.size() >= 2) {
            frases.add(Texto.frase(Texto.rellenar(v.elige("presentacion",
                    "¡bienvenidos a esta partida entre {A}{Y}{B}!",
                    "¡arranca el duelo! {A}{Y}{B} se ven las caras sobre el tapete",
                    "buenas tardes, amigos: hoy se miden {A}{Y}{B}"),
                    "A", js.get(0), "B", js.get(1), "Y", Texto.conjuncion(js.get(1)))));
        }
        String elige = null, lado = null, ganaMoneda = null, decision = null;
        Map<String, Integer> manos = new LinkedHashMap<>();
        Map<String, String> activos = new LinkedHashMap<>();
        Map<String, List<String>> bancas = new LinkedHashMap<>();
        List<String> otras = new ArrayList<>();
        for (Partida.Evento e : p.preparacion) {
            String j = e.jugador();
            switch (e.tipo) {
                case "coinFlipChoiceLine":
                    elige = j;
                    lado = e.tiene("heads") ? "cara" : "cruz";
                    break;
                case "coinFlipWinLine":
                    ganaMoneda = j;
                    break;
                case "coinFlipDecisionLine":
                    decision = e.tiene("first") ? "empezar" : "jugar en segundo lugar";
                    if (ganaMoneda == null) ganaMoneda = j;
                    break;
                case "drawInitialHandLine":
                    manos.put(j, e.num(0));
                    break;
                case "mulliganLine": {
                    int n = e.tiene("a") || e.datos.numeros.isEmpty() ? 1 : e.num(0);
                    otras.add(Texto.frase(Texto.rellenar(v.elige("mulligan",
                            "{J} tiene que hacer {M}: no tiene ningún Pokémon básico en la mano",
                            "¡mal comienzo para {J}: {M}!"),
                            "J", j, "M", Texto.cantidad(n, "mulligan", "mulligans", false))));
                    break;
                }
                case "mulliganDrawLine":
                    otras.add(Texto.frase(Texto.rellenar(v.elige("mulliganRobo",
                            "{J} roba {N} como compensación por el mulligan de su rival",
                            "a cambio, {J} se lleva {N}"),
                            "J", j, "N", Texto.cantidad(e.num(0), "carta extra", "cartas extra", true))));
                    break;
                case "playCardLine":
                    if (e.tiene("bench")) {
                        bancas.computeIfAbsent(j, k -> new ArrayList<>()).add(e.carta(0));
                    } else {
                        activos.put(j, e.carta(0));
                        activo.put(j, e.carta(0));
                    }
                    break;
                default:
                    // Una línea suelta de la preparación (raro): se cuenta como en un turno.
                    String c = efecto(e, j, new ArrayList<>(List.of(e)), new int[] {0});
                    if (c != null) otras.add(Texto.frase((j != null ? j + " " : "") + c));
                    break;
            }
        }
        if (ganaMoneda != null) {
            String s;
            if (elige != null && elige.equals(ganaMoneda)) {
                s = Texto.rellenar(v.elige("moneda",
                        "{E} pide {L} en el sorteo inicial, acierta y decide {D}",
                        "¡{L} para {E}, que gana el sorteo y prefiere {D}!"),
                        "E", elige, "L", lado, "D", decision == null ? "empezar" : decision);
            } else if (elige != null) {
                s = Texto.rellenar(v.elige("monedaFalla",
                        "{E} pide {L} en el sorteo inicial, pero la moneda favorece a {G}, que decide {D}",
                        "{E} pide {L} y falla, así que es {G} quien decide {D}"),
                        "E", elige, "L", lado, "G", ganaMoneda, "D", decision == null ? "empezar" : decision);
            } else {
                s = ganaMoneda + " gana el sorteo inicial y decide " + (decision == null ? "empezar" : decision);
            }
            frases.add(Texto.frase(s));
        }
        frases.addAll(otras);
        if (!manos.isEmpty()) {
            boolean iguales = manos.values().stream().distinct().count() == 1;
            if (iguales && manos.size() == p.jugadores.size()) {
                frases.add(Texto.frase(Texto.rellenar(v.elige("manos",
                        "los dos roban {N} para su mano inicial", "cada uno coge {N} para su mano inicial",
                        "{N} en la mano para cada jugador"), "N", Texto.cartas(manos.values().iterator().next()))));
            } else {
                List<String> partes = new ArrayList<>();
                manos.forEach((j, n) -> partes.add(j + " roba " + Texto.cartas(n)));
                frases.add(Texto.frase(Texto.lista(partes) + " para su mano inicial"));
            }
        }
        List<String> despliegues = new ArrayList<>();
        for (String j : p.jugadores) {
            String a = activos.get(j);
            List<String> b = bancas.getOrDefault(j, List.of());
            if (a == null && b.isEmpty()) continue;
            List<String> bA = Texto.agrupar(b, "a ");
            b = Texto.agrupar(b, "");
            if (a != null) {
                // Cada forma lleva su propia continuación para la banca ("con Solrock", "y a Solrock").
                String[] forma = v.elige("activoInicial",
                        "{J} abre con {A} como Pokémon activo|, con {L} en la banca",
                        "{J} coloca a {A} en el puesto activo| y {LA} en la banca",
                        "{J} sale con {A} al frente|, con {L} esperando en la banca").split("\\|");
                String banca = b.isEmpty() ? "" : Texto.rellenar(forma[1], "L", Texto.lista(b), "LA", Texto.lista(bA));
                despliegues.add(Texto.rellenar(forma[0], "J", j, "A", a) + banca);
            } else {
                despliegues.add(j + " coloca " + Texto.lista(bA) + " en la banca");
            }
        }
        if (despliegues.size() == 2) {
            frases.add(Texto.frase(despliegues.get(0) + ", mientras que " + despliegues.get(1)));
        } else {
            for (String d : despliegues) frases.add(Texto.frase(d));
        }
        cerrarParrafo();
    }

    // =================================================================
    // Turnos
    // =================================================================

    private void narrarTurno(Partida.Turno t) {
        turnoDe = t.jugador;
        cola = t.eventos;
        pos = 0;
        apertura = aperturaTurno(t);
        perdioUnPokemon = null;      // se vuelve a anotar si en este turno cae algún Pokémon
        boolean ataco = false;
        for (Partida.Evento e : t.eventos) if (e.tipo.equals("attackAction")) ataco = true;

        while (pos < cola.size()) {
            Partida.Evento e = cola.get(pos++);
            mencionAnterior = recien;
            recien = null;
            String j = e.jugador() != null ? e.jugador() : turnoDe;
            switch (e.tipo) {
                case "drawAction":
                    accion(j, robo(e));
                    break;
                case "playAction":
                case "playCardLine":
                    jugarCarta(e, j);
                    break;
                case "attachEnergyAction":
                    unirEnergias(e, j);
                    break;
                case "evolveAction":
                    evolucionar(e, j);
                    break;
                case "retreatAction":
                    retirar(e, j);
                    break;
                case "abilityOrCardEffectAction":
                    habilidad(e);
                    break;
                case "attackAction":
                    atacar(e);
                    break;
                case "koAction":
                case "prizeAction":
                    pos--;
                    consecuencias(null);
                    break;
                case "activeSpotUpdateAction":
                    nuevoActivo(e);
                    break;
                case "cardAddedHandAction":
                    accion(j, e.carta(0) != null ? "se lleva " + objeto(e.carta(0)) + " a la mano"
                                                 : "añade una carta a su mano");
                    break;
                case "timeoutAction":
                    frase(Texto.rellenar(v.elige("tiempo",
                            "¡a {J} se le agota el tiempo!",
                            "¡{J} no actúa a tiempo y el reloj decide por él!"), "J", j), j);
                    break;
                case "endTurnAction":
                    if (!ataco) {
                        boolean vacio = frases.isEmpty() && acciones.isEmpty();
                        accion(j, vacio ? v.elige("pasaVacio", "se limita a pasar turno", "pasa turno sin más")
                                : v.elige("pasa", "pasa turno sin atacar", "cierra su turno sin atacar",
                                          "termina su turno sin llegar a atacar"));
                    }
                    break;
                case "checkupSection":
                    revision(e);
                    break;
                case "discardAction": {
                    String c = efecto(e, turnoDe, cola, new int[] {pos - 1});
                    if (c != null) frase(c, turnoDe);
                    break;
                }
                default: {
                    // Resto de líneas (curaciones, estados, efectos sueltos...).
                    int[] i = {pos - 1};
                    String c = efecto(e, j, cola, i);
                    pos = i[0] + 1;
                    if (c != null) {
                        if (e.jugador() != null) accion(j, c); else frase(c, ultimoSujeto);
                    }
                    break;
                }
            }
        }
        volcar();
        if (frases.isEmpty()) {
            frases.add(Texto.frase(Texto.rellenar("{J} no llega a hacer nada en su turno", "J", turnoDe)));
        }
        cerrarParrafo();
    }

    /** Comienzo del primer párrafo de un turno, según el momento de la partida. */
    private String aperturaTurno(Partida.Turno t) {
        if (t.numero == 1) {
            return v.elige("primerTurno", "¡empieza la partida! {J} ", "{J} rompe el hielo: ");
        }
        String j = t.jugador, r = p.rival(j);
        int mios = premios.getOrDefault(j, 0), suyos = r == null ? 0 : premios.getOrDefault(r, 0);
        if (j.equals(perdioUnPokemon) && v.probabilidad(0.6)) {
            return Texto.rellenar(v.elige("trasPerder",
                    "tras perder a {P}, {J} ",
                    "sin {P} sobre la mesa, {J} ",
                    "con la baja de {P} todavía doliendo, {J} "), "P", perdidoNombre);
        }
        if (suyos - mios >= 2 && v.probabilidad(0.6)) {
            return Texto.rellenar(v.elige("detras",
                    "con el marcador en contra ({M} a {S} en premios), {J} ",
                    "¡{J} necesita remontar un {S} a {M}! De momento, ",
                    "toca reaccionar para {J}, que pierde {M} a {S}, y "), "M", mios, "S", suyos, "J", j);
        }
        if (mios - suyos >= 2 && v.probabilidad(0.6)) {
            return Texto.rellenar(v.elige("delante",
                    "con ventaja en el marcador ({M} a {S}), {J} ",
                    "dominando por {M} premios a {S}, {J} "), "M", mios, "S", suyos);
        }
        return Texto.rellenar(v.elige("apertura",
                "¡{O} turno de {J}! ",
                "turno para {J}, que ",
                "{J} ",
                "vamos con el turno {N}: {J} ",
                "le toca a {J}, que "), "O", Texto.mayuscula(Texto.ordinal(t.numeroJugador)), "N", t.numero);
    }

    // ---- acciones simples ----

    private String robo(Partida.Evento e) {
        if (e.carta(0) != null) {
            recien = e.carta(0);
            return "roba " + e.carta(0);
        }
        int n = e.datos.numeros.isEmpty() ? 1 : e.num(0);
        if (n == 1) return v.elige("robo", "roba una carta", "empieza robando", "roba carta");
        return "roba " + Texto.cartas(n);
    }

    private void jugarCarta(Partida.Evento e, String j) {
        String carta = e.carta(0);
        if (e.tiene("bench") && e.detalles.isEmpty()) {
            List<String> bajados = new ArrayList<>();
            bajados.add(carta);
            while (pos < cola.size()) {
                Partida.Evento s = cola.get(pos);
                if (!(s.tipo.equals("playAction") || s.tipo.equals("playCardLine")) || !s.tiene("bench")
                        || !j.equals(s.jugador()) || !s.detalles.isEmpty()) break;
                bajados.add(s.carta(0));
                pos++;
            }
            if (bajados.size() == 1 && carta.equals(mencionAnterior)) {
                // Acaba de robarlo o buscarlo: "y lo baja a la banca"
                accion(j, v.elige("bancaPronombre", "lo baja a la banca", "lo pone en la banca", "lo coloca en la banca"));
            } else {
                accion(j, Texto.rellenar(v.elige("banca",
                        "baja {L} a la banca", "pone {L} en la banca", "saca {L} a la banca", "coloca {L} en la banca"),
                        "L", Texto.lista(Texto.agrupar(bajados, "a "))));
            }
            return;
        }
        if (e.tiene("active spot")) {
            activo.put(j, carta);
            accion(j, "pone a " + carta + " como Pokémon activo");
            return;
        }
        String jugada;
        switch (p.categoria(carta)) {
            case PARTIDARIO:
                jugada = v.elige("partidario", "juega {C}", "recurre a {C}", "echa mano de {C}", "tira de {C}");
                break;
            case HERRAMIENTA:
                jugada = v.elige("herramienta", "equipa la herramienta {C}", "juega la herramienta {C}");
                break;
            case ESTADIO:
                jugada = v.elige("estadio", "pone en juego el estadio {C}", "despliega el estadio {C}");
                break;
            default:
                jugada = v.elige("objeto", "usa {C}", "juega {C}", "tira de {C}");
                break;
        }
        jugada = Texto.rellenar(jugada, "C", carta);
        if (carta.equals(mencionAnterior)) {
            // Acaba de robarla o buscarla: "la juega de inmediato"
            jugada = v.elige("entrenadorPronombre", "la juega de inmediato", "la juega sin pensárselo", "la pone en juego en el acto");
        }
        List<String> ef = efectos(e, j);
        if (ef.size() == 1 && ef.get(0).startsWith("busca ") && recien != null) {
            // Carta de búsqueda: "usa Ultra Ball para buscar a Riolu en su mazo"
            accion(j, Texto.rellenar(v.elige("busqueda",
                    "usa {C} para buscar {X} en su mazo",
                    "con {C} se hace con {Y}",
                    "tira de {C} para encontrar {X}"), "C", carta, "X", objeto(recien), "Y", recien));
        } else if (ef.isEmpty()) {
            accion(j, jugada);
        } else {
            accion(j, jugada + ": " + Texto.lista(ef));
        }
    }

    private void unirEnergias(Partida.Evento e, String j) {
        // Se juntan las uniones seguidas del mismo jugador, agrupadas por Pokémon.
        Map<String, List<String>> porDestino = new LinkedHashMap<>();
        Map<String, astPokemon.Ref> destinos = new HashMap<>();
        anadirUnion(porDestino, destinos, e, j);
        while (e.detalles.isEmpty() && pos < cola.size()) {
            Partida.Evento s = cola.get(pos);
            if (!s.tipo.equals("attachEnergyAction") || !j.equals(s.jugador()) || !s.detalles.isEmpty()) break;
            anadirUnion(porDestino, destinos, s, j);
            pos++;
        }
        List<String> partes = new ArrayList<>();
        for (Map.Entry<String, List<String>> en : porDestino.entrySet()) {
            astPokemon.Ref r = destinos.get(en.getKey());
            partes.add(Texto.rellenar(v.elige("energia",
                    "une {E} {P}", "le da {E} {P}", "carga {E} en {Q}"),
                    "E", energias(en.getValue()), "P", aPokemon(r, j), "Q", pokemon(r, j)));
        }
        if (!e.detalles.isEmpty()) {
            List<String> ef = efectos(e, j);
            if (!ef.isEmpty()) partes.set(partes.size() - 1, partes.get(partes.size() - 1) + ": " + Texto.lista(ef));
        }
        for (String s : partes) accion(j, s);
    }

    private void anadirUnion(Map<String, List<String>> porDestino, Map<String, astPokemon.Ref> destinos,
                             Partida.Evento s, String j) {
        astPokemon.Ref r = s.ref(0) != null ? s.ref(0) : new astPokemon.Ref(j, "un Pokémon");
        String clave = r.carta + (s.tiene("bench") ? "@banca" : "@activo");
        porDestino.computeIfAbsent(clave, k -> new ArrayList<>()).add(s.carta(0));
        destinos.put(clave, new astPokemon.Ref(r.dueno != null ? r.dueno : j, r.carta));
    }

    private void evolucionar(Partida.Evento e, String j) {
        List<String[]> evos = new ArrayList<>();
        evos.add(new String[] {e.carta(0), e.carta(1), e.tiene("active spot") ? "a" : "b"});
        while (pos < cola.size()) {
            Partida.Evento s = cola.get(pos);
            if (!s.tipo.equals("evolveAction") || !j.equals(s.jugador()) || !s.detalles.isEmpty()) break;
            evos.add(new String[] {s.carta(0), s.carta(1), s.tiene("active spot") ? "a" : "b"});
            pos++;
        }
        List<String> partes = new ArrayList<>();
        boolean destacada = false;
        for (String[] ev : evos) {
            partes.add("a " + ev[0] + " en " + ev[1]);
            if (ev[2].equals("a")) activo.put(j, ev[1]);
            if (ev[1].startsWith("Mega ") || ev[1].endsWith(" ex")) destacada = true;
        }
        String lista = Texto.lista(partes);
        if (destacada && evos.size() == 1) {
            // Evolución a Mega o ex: se destaca con una frase propia.
            String[] ev = evos.get(0);
            frase(Texto.rellenar(v.elige("evolucionEx",
                    "¡atención, que {J} evoluciona a su {A}! ¡{B} entra en escena!",
                    "¡y {J} da el gran paso: su {A} evoluciona en {B}!",
                    "{J} convierte a su {A} en todo un {B}, ¡menuda amenaza!",
                    "¡ahí está {B}! {J} hace evolucionar a su {A}"), "J", nombre(j), "A", ev[0], "B", ev[1]), j);
        } else {
            accion(j, Texto.rellenar(v.elige("evolucion",
                    "evoluciona {L}", "hace evolucionar {L}"), "L", lista));
        }
    }

    private void retirar(Partida.Evento e, String j) {
        activo.remove(j);
        if (pos < cola.size() && cola.get(pos).tipo.equals("activeSpotUpdateAction")
                && j.equals(dueno(cola.get(pos).ref(0)))) {
            String nuevo = cola.get(pos++).ref(0).carta;
            activo.put(j, nuevo);
            if (nuevo.equals(e.carta(0))) nuevo = "otro " + nuevo;
            accion(j, Texto.rellenar(v.elige("retiradaRelevo",
                    "retira a {P} a la banca para dar paso a {N}",
                    "releva a {P} con {N} en el puesto activo",
                    "manda a {P} a la banca para que {N} ocupe su lugar"), "P", e.carta(0), "N", nuevo));
        } else {
            accion(j, Texto.rellenar(v.elige("retirada",
                    "retira a {P} a la banca", "manda a {P} de vuelta a la banca"), "P", e.carta(0)));
        }
    }

    private void habilidad(Partida.Evento e) {
        astPokemon.Ref r = e.ref(0);
        String j = dueno(r);
        String nombre = e.datos.nombre;
        String c = Texto.rellenar(v.elige("habilidad",
                "activa {N} {DP}", "usa {N} con {P}", "recurre a {N} {DP}"),
                "N", nombre, "P", pokemon(r, j), "DP", dePokemon(r, j));
        List<String> ef = efectos(e, j);
        if (!ef.isEmpty()) c += ": " + Texto.lista(ef);
        accion(j, c);
    }

    private void nuevoActivo(Partida.Evento e) {
        astPokemon.Ref r = e.ref(0);
        String d = dueno(r);
        if (r.carta.equals(activo.get(d))) return;      // ya se ha contado (Switch, retirada...)
        activo.put(d, r.carta);
        if (d.equals(turnoDe)) {
            accion(d, Texto.rellenar(v.elige("subeActivo", "sube a {X} al puesto activo", "adelanta a {X}", "pone a {X} al frente"),
                    "X", r.carta));
        } else {
            frase(Texto.rellenar(v.elige("nuevoActivo",
                    "{O} tiene que adelantar a su {X}",
                    "{O} sube a {X} al puesto activo",
                    "{X} pasa a ocupar el puesto activo de {O}",
                    "el relevo de {O} es {X}"), "O", d, "X", r.carta), d);
        }
    }

    private void revision(Partida.Evento e) {
        List<String> partes = new ArrayList<>();
        int[] i = {0};
        for (i[0] = 0; i[0] < e.detalles.size(); i[0]++) {
            String c = efecto(e.detalles.get(i[0]), turnoDe, e.detalles, i);
            if (c != null) partes.add(c);
        }
        if (partes.isEmpty()) return;
        frase(Texto.rellenar(v.elige("revision",
                "en la revisión entre turnos, {L}", "al terminar el turno, {L}", "ya entre turnos, {L}"),
                "L", Texto.lista(partes)), turnoDe);
    }

    // =================================================================
    // Ataques, K.O. y premios
    // =================================================================

    private void atacar(Partida.Evento e) {
        volcar();
        abrirTurno();
        astPokemon.Ref atk = e.ref(0), obj = e.ref(1);
        String atacante = dueno(atk);
        int d = e.num(0);
        String ataque = e.datos.nombre;
        for (Partida.Evento x : e.detalles) {
            if (x.tipo.equals("choiceSubLine")) ataque += " (eligiendo " + x.datos.nombre + ")";
        }
        String nombreAtaque = e.datos.nombre;
        // "su Mega Lucario ex" si el jugador acaba de nombrarse; si no, "el Mega Lucario ex de X".
        String atkTxt = atacante.equals(ultimoSujeto)
                ? pokemon(new astPokemon.Ref(atacante, atk.carta), atacante)
                : pokemon(new astPokemon.Ref(atacante, atk.carta), null);
        String objSin = pokemon(obj, atacante), objA = aPokemon(obj, atacante);

        String s;
        if (d == 0) {
            s = Texto.rellenar(v.elige("ataqueCero",
                    "{Atk} usa {A} contra {O}, pero no le hace daño",
                    "{Atk} lanza {A} sobre {O}... ¡y no le hace ni un rasguño!"),
                    "Atk", atkTxt, "A", ataque, "O", objSin);
        } else {
            String dano;
            if (d >= 200) {
                dano = v.elige("danoAlto", "¡nada menos que {d} puntos de daño!", "¡{d} puntos de daño, qué barbaridad!",
                        "¡{d} de daño, un golpe demoledor!");
            } else if (d <= 50) {
                dano = v.elige("danoBajo", "apenas {d} puntos de daño", "{d} puntos de daño", "unos tímidos {d} puntos de daño");
            } else {
                dano = v.elige("danoMedio", "{d} puntos de daño", "{d} de daño");
            }
            dano = Texto.rellenar(dano, "d", d);
            s = Texto.rellenar(v.elige("ataque",
                    "{Atk} ataca con {A} {OA} y le hace {D}",
                    "¡{A}! {Atk} se lanza contra {O}: {D}",
                    "con {A}, {atk} castiga {OA} con {D}",
                    "{Atk} golpea {OA} con {A} y le causa {D}"),
                    "Atk", atkTxt, "atk", atkTxt, "A", ataque, "OA", objA, "O", objSin, "D", dano);
            // Si la frase acaba en "!", los añadidos van detrás como frases aparte.
            boolean aparte = s.endsWith("!");
            s += modificadores(e, aparte);
            if (d > mayorDano && mayorDano > 0 && d >= 100) {
                s += aparte
                        ? " " + Texto.frase(v.elige("recordAparte", "es el golpe más fuerte de la partida hasta ahora",
                                "¡el mayor daño que hemos visto hoy!", "¡nuevo récord de daño en esta partida!"))
                        : v.elige("record", ", el golpe más fuerte de la partida hasta ahora",
                                ", el mayor daño que hemos visto hoy");
            }
        }
        if (d > mayorDano) {
            mayorDano = d;
            mayorDanoTexto = "el " + nombreAtaque + " del " + atk.carta + " de " + atacante + ", con " + d + " puntos de daño";
        }
        // Efectos del ataque (energías unidas, daño a la banca...).
        List<String> ef = efectos(e, atacante);
        frases.add(Texto.frase(s));
        ultimoSujeto = atacante;
        if (!ef.isEmpty()) {
            frases.add(Texto.frase(v.elige("efectoAtaque", "además, ", "y con el mismo ataque, ") + Texto.lista(ef)));
        }
        // Si entre el ataque y el K.O. hay otra frase, el K.O. no puede contarse con pronombre ("lo dejó...").
        consecuencias(ef.isEmpty() ? obj : null);
    }

    /** Debilidad, resistencia y desglose del daño. */
    private String modificadores(Partida.Evento e, boolean aparte) {
        StringBuilder sb = new StringBuilder();
        for (Partida.Evento x : e.extras) {
            String tipo = Texto.tipoEnergia(x.energia);
            if (aparte) {
                sb.append(" ").append(Texto.frase(Texto.rellenar(x.tiene("more")
                        ? v.elige("debilidadAparte", "la debilidad al tipo {T} suma {x}", "¡{x} de ellos por la debilidad al tipo {T}!")
                        : v.elige("resistenciaAparte", "la resistencia al tipo {T} le resta {x}", "la resistencia al tipo {T} le ahorra {x}"),
                        "x", x.num(0), "T", tipo)));
            } else if (x.tiene("more")) {
                sb.append(Texto.rellenar(v.elige("debilidad",
                        ", {x} de ellos por su debilidad al tipo {T}",
                        " (la debilidad al tipo {T} suma {x})"), "x", x.num(0), "T", tipo));
            } else {
                sb.append(Texto.rellenar(v.elige("resistencia",
                        ", aunque la resistencia al tipo {T} le resta {x}",
                        " (la resistencia al tipo {T} le ahorra {x})"), "x", x.num(0), "T", tipo));
            }
        }
        // Desglose: "(130 de base y 30 más de Premium Power Pro)"
        int base = -1;
        List<String> partes = new ArrayList<>();
        for (Partida.Evento it : e.detalles) {
            if (!it.tipo.equals("damageBreakdownItem")) continue;
            int valor = it.datos.numeros.isEmpty() ? 0 : it.num(it.datos.numeros.size() - 1);
            boolean negativo = it.texto.contains(": -");
            if (it.tiene("Base") || (it.datos.palabras.size() == 1 && it.tiene("damage"))) {
                base = valor;
            } else if (it.tiene("Total") || ((it.tiene("Weakness to") || it.tiene("Resistance to")) && !e.extras.isEmpty())) {
                continue;
            } else {
                String fuente;
                if (it.carta(0) != null) fuente = it.carta(0);
                else if (it.datos.nombre != null) fuente = it.datos.nombre;
                else if (it.tiene("Weakness to")) fuente = "la debilidad al tipo " + Texto.tipoEnergia(it.energia);
                else if (it.tiene("Resistance to")) fuente = "la resistencia al tipo " + Texto.tipoEnergia(it.energia);
                else if (it.tiene("attached")) fuente = "las " + it.num(0) + " energías unidas";
                else fuente = "los contadores de daño";
                partes.add((negativo ? valor + " menos por " : valor + " más de ") + fuente);
            }
        }
        if (base >= 0 && !partes.isEmpty() && aparte) {
            sb.append(" ").append(Texto.frase(base + " de base y " + Texto.lista(partes)));
        } else if (base >= 0 && !partes.isEmpty()) {
            sb.append(" (").append(base).append(" de base y ").append(Texto.lista(partes)).append(")");
        }
        return sb.toString();
    }

    /**
     * Cuenta lo que viene detrás de un ataque (o de un K.O. sin ataque): K.O.,
     * cartas descartadas, premios, cartas a la mano y el nuevo Pokémon activo.
     * Si el K.O. es del Pokémon atacado, se cuenta pegado al ataque.
     */
    private void consecuencias(astPokemon.Ref atacado) {
        while (pos < cola.size()) {
            Partida.Evento e = cola.get(pos);
            switch (e.tipo) {
                case "koAction": {
                    pos++;
                    astPokemon.Ref r = e.ref(0);
                    String d = dueno(r);
                    String rival = p.rival(d);
                    if (rival != null) kos.merge(rival, 1, Integer::sum);
                    if (r.carta.equals(activo.get(d))) activo.remove(d);
                    perdioUnPokemon = d;
                    perdidoNombre = r.carta;
                    // ¿Este K.O. da el último premio? (mira el premio que viene detrás)
                    int premiosQueVienen = premiosSiguientes(rival);
                    boolean decisivo = rival != null && premios.getOrDefault(rival, 0) + premiosQueVienen >= 6;
                    boolean esElAtacado = atacado != null && atacado.carta.equals(r.carta)
                            && d.equals(dueno(atacado)) && !frases.isEmpty();
                    String ko;
                    if (decisivo) {
                        ko = Texto.rellenar(v.elige("koFinal",
                                "¡{P} no lo resiste y cae fuera de combate! ¡Es el K.O. decisivo!",
                                "¡es el golpe definitivo! ¡{P} cae fuera de combate!",
                                "¡{P} queda fuera de combate, y eso lo decide todo!"),
                                "P", Texto.mayuscula(pokemon(r, null)), "p", pokemon(r, null));
                    } else if (esElAtacado) {
                        ko = v.elige("koAtaque",
                                "¡y es suficiente para dejarlo fuera de combate!",
                                "¡el golpe lo deja fuera de combate!",
                                "¡" + Texto.mayuscula(pokemon(r, null)) + " no lo resiste y cae fuera de combate!",
                                "¡" + Texto.mayuscula(pokemon(r, null)) + " no aguanta más!");
                    } else {
                        ko = Texto.rellenar(v.elige("ko",
                                "¡{P} cae fuera de combate!", "¡{P} queda fuera de combate!"),
                                "P", pokemon(r, null));
                    }
                    if (r.carta.startsWith("Mega ") && !decisivo && v.probabilidad(0.5)) {
                        ko += " Una baja que duele";
                    }
                    frase(ko, d);
                    break;
                }
                case "discardAction":
                    pos++;   // cartas que se van al descarte con el Pokémon derribado: detalle poco relevante
                    break;
                case "prizeAction": {
                    pos++;
                    String j = e.jugador();
                    int n = e.datos.numeros.isEmpty() ? 1 : e.num(0);
                    int antes = premios.getOrDefault(j, 0), despues = antes + n;
                    premios.put(j, despues);
                    int otro = premios.getOrDefault(p.rival(j), 0);
                    String s;
                    if (despues >= 6) {
                        partidaDecidida = true;
                        s = n == 1
                                ? v.elige("premioFinal1", "¡{J} se lleva su último premio y cierra la partida!",
                                          "¡y con ese último premio, {J} completa sus seis!")
                                : v.elige("premioFinalN", "¡{J} se lleva {N}, los últimos que le quedaban, y cierra la partida!",
                                          "¡con esos {N}, {J} completa sus seis premios!");
                        s = Texto.rellenar(s, "J", j, "N", Texto.premios(n));
                    } else if (n == 1) {
                        s = Texto.rellenar(v.elige("premio",
                                "{J} se lleva su {O} premio",
                                "¡{O} premio para {J}!",
                                "{J} suma su {O} premio"), "J", j, "O", Texto.ordinal(despues));
                    } else {
                        s = Texto.rellenar(v.elige("premios",
                                "¡{J} se lleva {N} de golpe!",
                                "¡eso vale {N} para {J}!",
                                "¡{J} cobra {N} de una vez!"), "J", j, "N", Texto.premios(n));
                    }
                    if (despues < 6 && v.probabilidad(0.5)) {
                        String m;
                        if (despues == otro) {
                            m = Texto.rellenar("¡empate a {M} en el marcador!", "M", despues);
                        } else {
                            m = Texto.rellenar(v.elige("marcador",
                                    "el marcador se pone {A} a {B}", "{A} a {B} en el marcador"),
                                    "A", despues, "B", otro);
                        }
                        s = Texto.frase(s) + " " + Texto.frase(m);
                    }
                    frase(s, j);
                    break;
                }
                case "cardAddedHandAction":
                    pos++;   // la carta de premio que va a la mano: ya está dicho con el premio
                    break;
                case "activeSpotUpdateAction":
                    if (dueno(e.ref(0)).equals(turnoDe)) return;   // lo cuenta el turno normal
                    pos++;
                    nuevoActivo(e);
                    break;
                default:
                    return;
            }
        }
    }

    /** Premios que toma el jugador en las líneas que siguen al K.O. actual (antes de otra acción). */
    private int premiosSiguientes(String jugador) {
        int n = 0;
        for (int i = pos; i < cola.size(); i++) {
            Partida.Evento e = cola.get(i);
            if (e.tipo.equals("prizeAction")) {
                if (e.jugador().equals(jugador)) n += e.datos.numeros.isEmpty() ? 1 : e.num(0);
            } else if (!e.tipo.equals("discardAction") && !e.tipo.equals("cardAddedHandAction")
                       && !e.tipo.equals("koAction")) {
                break;
            }
        }
        return n;
    }

    // =================================================================
    // Efectos (sub-líneas)
    // =================================================================

    /**
     * Efectos de una línea (sus sub-líneas), como cláusulas. Primero van los
     * del propio jugador y después los del rival, cada grupo con su sujeto:
     * "devolvió dos cartas al mazo y robó cuatro; DrCompiler devolvió siete...".
     */
    private List<String> efectos(Partida.Evento padre, String actor) {
        List<String> propios = new ArrayList<>(), ajenos = new ArrayList<>();
        String otro = null;
        int[] i = {0};
        List<Partida.Evento> ds = padre.detalles;
        boolean hayMas = ds.size() > 1;
        for (i[0] = 0; i[0] < ds.size(); i[0]++) {
            Partida.Evento d = ds.get(i[0]);
            if (d.tipo.equals("subLineShuffleDeck") && d.carta(0) == null && hayMas) continue;   // barajar: se omite
            if (d.tipo.equals("choiceSubLine") && padre.tipo.equals("attackAction")) continue;   // va en la frase del ataque
            String quien = d.jugador();
            String c = efecto(d, quien == null || quien.equals(actor) ? actor : quien, ds, i);
            if (c == null) continue;
            if (quien != null && !quien.equals(actor)) {
                if (otro == null) otro = quien;
                ajenos.add(c);
            } else {
                propios.add(c);
            }
        }
        List<String> r = new ArrayList<>();
        if (!propios.isEmpty()) r.add(Texto.lista(propios));
        if (!ajenos.isEmpty()) {
            String grupo = otro + " " + Texto.lista(ajenos);
            if (r.isEmpty()) r.add(grupo); else r.set(0, r.get(0) + ", mientras que " + grupo);
        }
        return r;
    }

    /**
     * Una línea de efecto como cláusula (empezando por el verbo, sujeto 'actor'),
     * o como frase con su propio sujeto si el sujeto es un Pokémon.
     * 'i' apunta a la línea dentro de 'lista' y se avanza si se consumen las siguientes.
     * Devuelve null si la línea no aporta nada que contar.
     */
    private String efecto(Partida.Evento d, String actor, List<Partida.Evento> lista, int[] i) {
        switch (d.tipo) {
            case "subLineDraw": {
                if (d.jugador() == null) return null;           // "- 7 drawn cards."
                if (d.tiene("and")) {
                    if (d.carta(0) != null) return Texto.rellenar(v.elige("mazoBanca",
                            "saca a {X} de su mazo directamente a la banca", "planta a {X} en la banca desde el mazo"), "X", d.carta(0));
                    return Texto.rellenar(v.elige("mazoBancaN",
                            "pone {N} de su mazo directamente en la banca", "saca {N} del mazo y los planta en la banca"),
                            "N", Texto.cantidad(d.num(0), "Pokémon", "Pokémon", false)) + entreParentesis(d.lista);
                }
                if (d.carta(0) != null) {
                    if (actor.equals(turnoDe)) recien = d.carta(0);
                    boolean baraja = i[0] + 1 < lista.size()
                            && lista.get(i[0] + 1).tipo.equals("subLineShuffleDeck")
                            && actor.equals(lista.get(i[0] + 1).jugador());
                    if (baraja) {
                        i[0]++;
                        return "busca " + objeto(d.carta(0)) + " en su mazo";
                    }
                    return v.elige("roboEfecto", "roba ", "se hace con ", "consigue ") + d.carta(0);
                }
                int n = d.datos.numeros.isEmpty() ? 1 : d.num(0);
                return v.elige("roboN", "roba ", "saca ", "se lleva ") + Texto.cartas(n) + entreParentesis(d.lista);
            }
            case "drawAction":
                return robo(d);
            case "subLineShuffleDeck":
                return d.carta(0) != null ? "devuelve " + objeto(d.carta(0)) + " a su mazo"
                        : v.elige("baraja", "baraja su mazo", "mezcla el mazo");
            case "subLineShuffleHand":
                if (d.carta(0) != null) return v.elige("devuelve1", "devuelve ", "manda de vuelta ") + objeto(d.carta(0)) + " al mazo";
                return v.elige("devuelveN", "devuelve ", "manda de vuelta ", "mete ") + (d.datos.numeros.isEmpty() ? "una carta" : Texto.cartas(d.num(0))) + " al mazo";
            case "subLineDiscard":
            case "discardAction": {
                if (d.ref(0) != null) {
                    String de = pokemon(d.ref(0), actor);
                    if (d.carta(0) != null) return Texto.mayuscula(d.carta(0)) + " se va al descarte desde " + de;
                    return Texto.cartas(d.num(0)) + " " + dePokemon(d.ref(0), actor) + " acaban en el descarte";
                }
                if (d.carta(0) != null) {
                    String verbo = v.elige("descarta1", "descarta ", "tira al descarte ", "se deshace de ");
                    return verbo + (verbo.startsWith("se deshace") ? d.carta(0) : objeto(d.carta(0)));
                }
                return v.elige("descartaN", "descarta ", "tira al descarte ", "se deshace de ") + Texto.cartas(d.num(0)) + entreParentesis(d.lista);
            }
            case "subLineAttach":
            case "attachEnergyAction": {
                List<String> es = new ArrayList<>();
                es.add(d.carta(0));
                while (i[0] + 1 < lista.size()) {
                    Partida.Evento s = lista.get(i[0] + 1);
                    if (!s.tipo.equals(d.tipo) || s.ref(0) == null || d.ref(0) == null
                            || !s.ref(0).carta.equals(d.ref(0).carta) || !s.jugador().equals(d.jugador())) break;
                    es.add(s.carta(0));
                    i[0]++;
                }
                return Texto.rellenar(v.elige("energiaEfecto", "une {E} {P}", "carga {E} en {Q}"),
                        "E", energias(es), "P", aPokemon(d.ref(0), actor), "Q", pokemon(d.ref(0), actor));
            }
            case "subLineEvolve":
                if (d.tiene("active spot")) activo.put(actor, d.carta(1));
                return Texto.rellenar(v.elige("evolucionEfecto", "evoluciona a {A} en {B}", "convierte a {A} en {B}"),
                        "A", d.carta(0), "B", d.carta(1));
            case "subLineSwitch": {
                astPokemon.Ref nuevo = d.ref(0), viejo = d.ref(1);
                String dn = dueno(nuevo);
                activo.put(dn, nuevo.carta);
                if (!dn.equals(actor)) {
                    return Texto.rellenar(v.elige("forzar",
                            "obliga a {O} a adelantar a su {X}", "fuerza a {O} a sacar a {X} al puesto activo",
                            "arrastra al {X} de {O} al puesto activo"),
                            "O", dn, "X", nuevo.carta);
                }
                if (viejo != null && viejo.carta.equals(nuevo.carta)) {
                    return "cambia su " + nuevo.carta + " activo por otro de la banca";
                }
                return Texto.rellenar(v.elige("cambio",
                        "cambia a {V} por {N} en el puesto activo", "sube a {N} al puesto activo en lugar de {V}",
                        "manda a {V} a la banca y adelanta a {N}"),
                        "V", viejo == null ? "su activo" : viejo.carta, "N", nuevo.carta);
            }
            case "subLineMoveCard": {
                String que = d.carta(0) != null ? objeto(d.carta(0)) : Texto.cartas(d.num(0));
                if (d.tiene("hand")) return Texto.rellenar(v.elige("recupera",
                        "recupera {Q} para su mano", "vuelve a meter {Q} en la mano", "se devuelve {Q} a la mano"), "Q", que);
                return "mueve " + que + " a sus cartas de premio";
            }
            case "subLineDamageCounters": {
                int n = d.datos.numeros.isEmpty() ? 1 : d.num(0);
                return Texto.rellenar(v.elige("contadores", "pone {N} sobre {P}", "coloca {N} encima de {P}", "reparte {N} sobre {P}"),
                        "N", Texto.cantidad(n, "contador de daño", "contadores de daño", false), "P", pokemon(d.ref(0), actor));
            }
            case "damageCounterAction": {
                int n = d.num(0);
                return Texto.rellenar(v.elige("estadoDano",
                        "{C} le hace {D} puntos de daño {A}", "{C} le resta {D} puntos {A}", "{C} sigue haciendo efecto: {D} de daño {A}"),
                        "C", Texto.causaEstado(d.datos.nombre), "D", 10 * n, "A", aPokemon(d.ref(0), null));
            }
            case "subLinePrizeOperations":
                if (d.tiene("bottom")) return "coloca " + Texto.cartas(d.num(0)) + " en el fondo de su mazo";
                return "baraja sus cartas de premio";
            case "subLineSpecialCondition":
                if (d.tiene("longer")) return pokemon(d.ref(0), actor) + " deja de estar " + Texto.estado(d.datos.nombre);
                return pokemon(d.ref(0), actor) + v.elige("estado", " queda ", " está ahora ", " acaba ") + Texto.estado(d.datos.nombre);
            case "subLineDamage":
                return pokemon(d.ref(0), actor) + v.elige("recibe", " recibe ", " encaja ", " se come ") + d.num(0) + " puntos de daño";
            case "subLineDamagePrevented":
                return "el daño " + aPokemon(d.ref(0), actor) + " queda anulado";
            case "choiceSubLine":
                return v.elige("elige", "elige ", "se decide por ", "escoge ") + d.datos.nombre;
            case "healAction":
                return pokemon(d.ref(0), actor) + v.elige("cura", " recupera ", " se cura ", " recobra ") + d.num(0) + " puntos de salud";
            case "activateAction":
                return "se activa " + d.carta(0);
            case "effectUsedAction":
                return "se usa el efecto Tera " + dePokemon(d.ref(0), actor);
            case "timeoutAction":
                return "no actúa a tiempo";
            case "endTurnAction":
                return "pasa turno";
            case "cardAddedHandAction":
                return d.carta(0) != null ? "se lleva " + objeto(d.carta(0)) + " a la mano" : "añade una carta a su mano";
            case "playAction":
            case "playCardLine":
                return "juega " + d.carta(0);
            case "evolveAction":
                return "evoluciona a " + d.carta(0) + " en " + d.carta(1);
            case "subLineDamageBreakdownHeader":
            case "damageBreakdownItem":
            case "cardBulletLine":
            case "mulliganRevealedHeader":
                return null;
            case "koAction":
                return pokemon(d.ref(0), null) + " cae fuera de combate";
            case "prizeAction":
                return "se lleva " + Texto.premios(d.datos.numeros.isEmpty() ? 1 : d.num(0));
            case "activeSpotUpdateAction":
                return pokemon(d.ref(0), actor) + " pasa al puesto activo";
            case "attackAction":
                return "ataca con " + d.datos.nombre;
            case "abilityOrCardEffectAction":
                return "usa " + d.datos.nombre;
            default:
                return null;
        }
    }

    // =================================================================
    // Final
    // =================================================================

    /**
     * Motivo de final que la gramática no conoce por su nombre (el juego escribe
     * siempre "[motivo]. [jugador] wins."). Se reconoce por palabras clave y, si
     * no encaja con ninguna, se cita el motivo tal como viene en el log.
     */
    private String finDesconocido(String motivo) {
        String m = motivo == null ? "" : motivo.toLowerCase();
        if (m.contains("deck") && (m.contains("ran out") || m.contains("no cards"))) {
            return "¡{P} se queda sin cartas en el mazo, y eso le da la victoria a {G}!";
        }
        if (m.contains("time")) {
            return v.elige("finTiempo", "¡a {P} se le acaba el tiempo! La victoria es para {G}",
                    "¡el reloj juega en contra de {P}, y {G} se lleva la victoria!");
        }
        if (m.contains("conced")) {
            return "¡{P} se rinde! La victoria es para {G}";
        }
        if (m.contains("prize")) {
            return "¡{G} se lleva todos sus premios y, con ellos, la victoria!";
        }
        if (m.contains("bench")) {
            return "¡{P} se queda sin Pokémon en la banca para sustituir a su activo! La victoria es para {G}";
        }
        if (m.contains("knocked out")) {
            return "¡se acabó! {G} gana la partida al dejar a {P} sin ningún Pokémon en juego";
        }
        String cita = motivo == null ? "" : motivo.trim().replaceAll("\\.$", "");
        return cita.isEmpty() ? "¡la victoria es para {G}!"
                : "¡la victoria es para {G}! El registro da como motivo «" + cita + "»";
    }

    private void narrarFinal() {
        turnoDe = null;
        String ganador = p.fin != null ? p.fin.jugador() : null;
        String motivo = p.fin != null ? p.fin.energia : null;
        if (ganador == null) {
            for (String j : p.jugadores) if (premios.getOrDefault(j, 0) >= 6) ganador = j;
        }
        if (ganador == null) {
            frases.add(Texto.frase("y aquí se corta la señal: el registro no recoge cómo acaba la partida"));
            cerrarParrafo();
            return;
        }
        String perdedor = p.rival(ganador);
        int a = premios.getOrDefault(ganador, 0), b = perdedor == null ? 0 : premios.getOrDefault(perdedor, 0);
        String s;
        if (motivo == null || motivo.equals("ALL_PRIZE_CARDS_TAKEN") || motivo.equals("OPPONENT_TOOK_ALL_PRIZES")) {
            s = partidaDecidida
                    ? v.elige("finPremios", "¡se acabó! {G} gana la partida por premios",
                              "¡final! La victoria es para {G}, que se lleva los seis premios",
                              "¡{G} se impone al completar sus seis premios!")
                    : "¡{G} se lleva todos sus premios y, con ellos, la victoria!";
        } else if (motivo.equals("KNOCKED_OUT_ALL")) {
            s = "¡se acabó! {G} gana la partida al dejar a {P} sin ningún Pokémon en juego";
        } else if (motivo.equals("OPPONENT_CONCEDED") || motivo.equals("YOU_CONCEDED")) {
            s = v.elige("finRendicion", "¡{P} se rinde! La victoria es para {G}",
                    "¡y {P} tira la toalla! {G} se lleva la victoria");
        } else if (motivo.equals("KNOCKED_OUT_NO_BENCH") || motivo.equals("NO_BENCHED_POKEMON")) {
            s = "¡{P} se queda sin Pokémon en la banca para sustituir a su activo! La victoria es para {G}";
        } else if (motivo.equals("DECK_OUT")) {
            s = "¡{P} se queda sin cartas en el mazo, y eso le da la victoria a {G}!";
        } else {
            s = finDesconocido(p.motivoFin);
        }
        int nTurnos = p.turnos.size();
        frases.add(Texto.frase(Texto.rellenar(s, "G", ganador, "P", perdedor == null ? "su rival" : perdedor)));
        frases.add(Texto.frase("han hecho falta " + nTurnos + (nTurnos == 1 ? " turno" : " turnos")));
        if (perdedor != null && (a > 0 || b > 0)) {
            frases.add(Texto.frase(Texto.rellenar(v.elige("marcadorFinal",
                    "el marcador de premios se queda en {A} a {B}",
                    "en premios, la partida termina {A} a {B}"), "A", a, "B", b)));
        }
        if (mayorDanoTexto != null && mayorDano >= 100) {
            frases.add(Texto.frase(Texto.rellenar(v.elige("mejorGolpe",
                    "el golpe más fuerte de la tarde: {X}", "para el recuerdo queda {X}"), "X", mayorDanoTexto)));
        }
        cerrarParrafo();
    }
}
