
package modelo;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Representa un torneo de videojuegos.
 * Administra inscripciones, partidas, resultados y premios.
 */

public class Torneo implements Resumible {

    private int id;
    private String nombre;
    private Videojuego videojuego;
    private ArrayList<Inscripcion> inscripciones;
    private ArrayList<Partida> partidas;
    private ArrayList<Premio> premios;


    /**
     * Crea un torneo asociado a un videojuego.
     * @param id identificador del torneo
     * @param nombre nombre del torneo
     * @param videojuego videojuego asociado
     */

    public Torneo(int id, String nombre, Videojuego videojuego) {

        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        if (videojuego == null) {
            throw new IllegalArgumentException("El videojuego es obligatorio.");
        }

        this.id = id;
        this.nombre = nombre;
        this.videojuego = videojuego;
        this.inscripciones = new ArrayList<>();
        this.partidas = new ArrayList<>();
        this.premios = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Videojuego getVideojuego() {
        return videojuego;
    }

    public ArrayList<Inscripcion> getInscripciones() {
        return new ArrayList<>(inscripciones);
    }

    public ArrayList<Partida> getPartidas() {
        return new ArrayList<>(partidas);
    }

    /**
     * Inscribe un participante si cumple con la modalidad del torneo.
     * @param idInscripcion identificador de la inscripción
     * @param participante participante que se desea inscribir
     */

    public void inscribirParticipante(int idInscripcion,
                                      Participante participante) {

        if (!videojuego.validarParticipante(participante)) {
            throw new IllegalArgumentException(
                    "El participante no cumple con la modalidad del videojuego.");
        }

        for (Inscripcion inscripcion : inscripciones) {

            if (inscripcion.getParticipante().getId()
                    == participante.getId()) {

                throw new IllegalArgumentException(
                        "El participante ya está inscripto.");
            }
        }

        inscripciones.add(
                new Inscripcion(idInscripcion, participante));
    }

    /**
     * Agrega una partida al torneo si sus participantes están inscriptos.
     * @param partida partida que se desea agregar
     */

    public void crearPartida(Partida partida) {

        if (partida == null) {
            throw new IllegalArgumentException("La partida no puede ser null.");
        }

        if (!estaInscripto(partida.getParticipanteA())
                || !estaInscripto(partida.getParticipanteB())) {

            throw new IllegalArgumentException(
                    "Ambos participantes deben estar inscriptos.");
        }

        for (Partida existente : partidas) {

            if (existente.getId() == partida.getId()) {
                throw new IllegalArgumentException(
                        "Ya existe una partida con ese ID.");
            }
        }

        partidas.add(partida);
    }

    private boolean estaInscripto(Participante participante) {

        for (Inscripcion inscripcion : inscripciones) {

            if (inscripcion.getParticipante().getId()
                    == participante.getId()) {

                return true;
            }
        }

        return false;
    }

    /**
     * Registra el resultado de una partida y actualiza las estadísticas.
     * @param idPartida identificador de la partida
     * @param marcadorA resultado del primer participante
     * @param marcadorB resultado del segundo participante
     */

    public void registrarResultado(int idPartida,
                                   int marcadorA,
                                   int marcadorB) {

        Partida partidaEncontrada = null;

        for (Partida partida : partidas) {

            if (partida.getId() == idPartida) {
                partidaEncontrada = partida;
                break;
            }
        }

        if (partidaEncontrada == null) {
            throw new IllegalArgumentException(
                    "No existe una partida con ese ID.");
        }

        partidaEncontrada.registrarResultado(marcadorA, marcadorB);

        Participante participanteA =
                partidaEncontrada.getParticipanteA();

        Participante participanteB =
                partidaEncontrada.getParticipanteB();

        int puntosA =
                partidaEncontrada.calcularPuntosPara(participanteA);

        int puntosB =
                partidaEncontrada.calcularPuntosPara(participanteB);

        if (marcadorA > marcadorB) {

            participanteA.getEstadistica()
                    .registrarVictoria(puntosA);

            participanteB.getEstadistica()
                    .registrarDerrota(puntosB);

        } else if (marcadorB > marcadorA) {

            participanteB.getEstadistica()
                    .registrarVictoria(puntosB);

            participanteA.getEstadistica()
                    .registrarDerrota(puntosA);

        } else {

            participanteA.getEstadistica()
                    .registrarEmpate(puntosA);

            participanteB.getEstadistica()
                    .registrarEmpate(puntosB);
        }
    }

    /**
     * Genera la clasificación de participantes ordenada por puntos.
     * @return lista de participantes ordenada según sus puntos
     */

    public ArrayList<Participante> generarTablaPosiciones() {

        ArrayList<Participante> tabla = new ArrayList<>();

        for (Inscripcion inscripcion : inscripciones) {
            tabla.add(inscripcion.getParticipante());
        }

        tabla.sort(
                Comparator.comparingInt(
                        (Participante p) -> p.getEstadistica().getPuntos()
                ).reversed()
        );

        return tabla;
    }

    /**
     * Genera un resumen con los datos principales del torneo.
     * @return descripción resumida del torneo
     */
    @Override
    public String generarResumen() {

        return "Torneo: " + nombre +
                " | Videojuego: " + videojuego.getNombre() +
                " | Inscriptos: " + inscripciones.size() +
                " | Partidas: " + partidas.size();
    }

    @Override
    public String toString() {
        return generarResumen();
    }

    public ArrayList<Premio> getPremios() {
        return new ArrayList<>(premios);
    }

    /**
     * Agrega un premio al torneo.
     * @param premio premio que se desea agregar
     */
    public void agregarPremio(Premio premio) {
        if (premio == null) {
            throw new IllegalArgumentException("El premio no puede ser nulo.");
        }

        for (Premio p : premios) {
            if (p.getId() == premio.getId()) {
                throw new IllegalArgumentException(
                        "Ya existe un premio con ese ID."
                );
            }
        }

        premios.add(premio);
    }

    /**
     * Asigna un premio existente a un participante inscripto.
     * @param idPremio identificador del premio
     * @param ganador participante ganador
     */
    public void asignarPremio(int idPremio, Participante ganador) {
        if (!estaInscripto(ganador)) {
            throw new IllegalArgumentException(
                    "El participante no está inscripto en el torneo."
            );
        }

        for (Premio premio : premios) {
            if (premio.getId() == idPremio) {
                premio.asignarA(ganador);
                return;
            }
        }

        throw new IllegalArgumentException("No se encontró el premio.");
    }

}
