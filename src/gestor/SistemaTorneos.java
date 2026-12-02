
package gestor;

import modelo.Resumible;
import modelo.Participante;
import modelo.Videojuego;
import modelo.Torneo;
import java.util.ArrayList;
import modelo.Jugador;
import modelo.Equipo;
import modelo.Modalidad;
import modelo.PartidaGrupal;
import modelo.PartidaEliminatoria;
import modelo.Premio;

/**
 * Administra los participantes, videojuegos y torneos del sistema.
 * Centraliza las operaciones principales de Arena Gaming.
 */
public class SistemaTorneos {

    private ArrayList<Participante> participantes;
    private ArrayList<Videojuego> videojuegos;
    private ArrayList<Torneo> torneos;

    /**
     * Inicializa las colecciones del sistema.
     */
    public SistemaTorneos() {
        participantes = new ArrayList<>();
        videojuegos = new ArrayList<>();
        torneos = new ArrayList<>();
    }

    public ArrayList<Participante> getParticipantes() {
        return new ArrayList<>(participantes);
    }

    public ArrayList<Videojuego> getVideojuegos() {
        return new ArrayList<>(videojuegos);
    }

    public ArrayList<Torneo> getTorneos() {
        return new ArrayList<>(torneos);
    }

    public void agregarParticipante(Participante participante) {
        if (participante == null) {
            throw new IllegalArgumentException(
                    "El participante no puede ser nulo."
            );
        }

        for (Participante p : participantes) {
            if (p.getId() == participante.getId()) {
                throw new IllegalArgumentException(
                        "Ya existe un participante con ese ID."
                );
            }
        }

        participantes.add(participante);
    }

    public void agregarVideojuego(Videojuego videojuego) {
        if (videojuego == null) {
            throw new IllegalArgumentException(
                    "El videojuego no puede ser nulo."
            );
        }

        for (Videojuego v : videojuegos) {
            if (v.getId() == videojuego.getId()) {
                throw new IllegalArgumentException(
                        "Ya existe un videojuego con ese ID."
                );
            }
        }

        videojuegos.add(videojuego);
    }

    public void agregarTorneo(Torneo torneo) {
        if (torneo == null) {
            throw new IllegalArgumentException(
                    "El torneo no puede ser nulo."
            );
        }

        for (Torneo t : torneos) {
            if (t.getId() == torneo.getId()) {
                throw new IllegalArgumentException(
                        "Ya existe un torneo con ese ID."
                );
            }
        }

        torneos.add(torneo);
    }

    public Participante buscarParticipante(int id) {
        for (Participante p : participantes) {
            if (p.getId() == id) {
                return p;
            }
        }

        return null;
    }

    public Videojuego buscarVideojuego(int id) {
        for (Videojuego v : videojuegos) {
            if (v.getId() == id) {
                return v;
            }
        }

        return null;
    }

    public Torneo buscarTorneo(int id) {
        for (Torneo t : torneos) {
            if (t.getId() == id) {
                return t;
            }
        }

        return null;
    }

    public String generarReporteParticipantes() {
        StringBuilder reporte = new StringBuilder();

        for (Participante participante : participantes) {
            reporte.append(participante.generarResumen());
            reporte.append("\n--------------------\n");
        }

        return reporte.toString();
    }

    /**
     * Genera un resumen utilizando el comportamiento de la interfaz Resumible.
     * @param elemento objeto que permite generar un resumen
     * @return resumen del objeto
     */
    public String generarResumen(Resumible elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException(
                    "El elemento no puede ser nulo."
            );
        }

        return elemento.generarResumen();
    }


    /**
     * Carga participantes, videojuegos y torneos de prueba.
     */
    public void precargarDatosPrueba() {

        // Crear o recuperar jugadores de prueba
        Jugador jugador1 = obtenerOCrearJugador(
                "Demo Pro", "demo_pro", 18
        );

        Jugador jugador2 = obtenerOCrearJugador(
                "Demo Nova", "demo_nova", 19
        );

        Jugador jugador3 = obtenerOCrearJugador(
                "Demo Pixel", "demo_pixel", 20
        );

        Jugador jugador4 = obtenerOCrearJugador(
                "Demo Rex", "demo_rex", 21
        );

        // Crear o recuperar equipos de prueba
        Equipo equipo1 = obtenerOCrearEquipo("Demo Alpha");
        Equipo equipo2 = obtenerOCrearEquipo("Demo Omega");

        // Agregar jugadores a los equipos
        agregarJugadorSiNoExiste(equipo1, jugador1);
        agregarJugadorSiNoExiste(equipo1, jugador2);

        agregarJugadorSiNoExiste(equipo2, jugador3);
        agregarJugadorSiNoExiste(equipo2, jugador4);

        // Crear videojuegos
        Videojuego individual = buscarVideojuego(1);

        if (individual == null) {
            individual = new Videojuego(
                    1,
                    "Valorant Demo",
                    "Shooter",
                    Modalidad.INDIVIDUAL,
                    1,
                    1
            );

            agregarVideojuego(individual);
        }

        Videojuego grupal = buscarVideojuego(2);

        if (grupal == null) {
            grupal = new Videojuego(
                    2,
                    "Counter Strike Demo",
                    "Shooter",
                    Modalidad.EQUIPOS,
                    2,
                    5
            );

            agregarVideojuego(grupal);
        }

        // Crear torneo individual
        if (buscarTorneo(1) == null) {

            Torneo torneoIndividual = new Torneo(
                    1,
                    "Copa Individual Demo",
                    individual
            );

            torneoIndividual.inscribirParticipante(
                    1, jugador1
            );

            torneoIndividual.inscribirParticipante(
                    2, jugador2
            );

            PartidaGrupal partidaGrupal = new PartidaGrupal(
                    1, jugador1, jugador2
            );

            torneoIndividual.crearPartida(partidaGrupal);

            torneoIndividual.registrarResultado(
                    1, 2, 1
            );

            torneoIndividual.agregarPremio(
                    new Premio(1, "Medalla Demo", 1000)
            );

            agregarTorneo(torneoIndividual);
        }

        // Crear torneo por equipos
        if (buscarTorneo(2) == null) {

            Torneo torneoEquipos = new Torneo(
                    2,
                    "Copa por Equipos Demo",
                    grupal
            );

            torneoEquipos.inscribirParticipante(
                    3, equipo1
            );

            torneoEquipos.inscribirParticipante(
                    4, equipo2
            );

            PartidaEliminatoria partidaEliminatoria =
                    new PartidaEliminatoria(
                            1, equipo1, equipo2
                    );

            torneoEquipos.crearPartida(partidaEliminatoria);

            torneoEquipos.agregarPremio(
                    new Premio(2, "Trofeo Demo", 5000)
            );

            agregarTorneo(torneoEquipos);
        }

        System.out.println("Datos de prueba cargados.");
    }

    private Jugador obtenerOCrearJugador(
            String nombre, String nickname, int edad) {

        for (Participante participante : participantes) {
            if (participante instanceof Jugador) {
                Jugador jugador = (Jugador) participante;

                if (jugador.getNickname().equals(nickname)) {
                    return jugador;
                }
            }
        }

        Jugador jugador = new Jugador(
                obtenerSiguienteIdParticipante(),
                nombre,
                nickname,
                edad
        );

        agregarParticipante(jugador);

        return jugador;
    }

    private Equipo obtenerOCrearEquipo(String nombre) {

        for (Participante participante : participantes) {
            if (participante instanceof Equipo) {
                Equipo equipo = (Equipo) participante;

                if (equipo.getNombreEquipo().equals(nombre)) {
                    return equipo;
                }
            }
        }

        Equipo equipo = new Equipo(
                obtenerSiguienteIdParticipante(),
                nombre
        );

        agregarParticipante(equipo);

        return equipo;
    }

    private int obtenerSiguienteIdParticipante() {
        int mayorId = 0;

        for (Participante participante : participantes) {
            if (participante.getId() > mayorId) {
                mayorId = participante.getId();
            }
        }

        return mayorId + 1;
    }

    private void agregarJugadorSiNoExiste(
            Equipo equipo, Jugador jugador) {

        for (Jugador integrante : equipo.getIntegrantes()) {
            if (integrante.getId() == jugador.getId()) {
                return;
            }
        }

        equipo.agregarJugador(jugador);
    }

}
