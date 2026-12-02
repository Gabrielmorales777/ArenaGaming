
package modelo;

import java.util.ArrayList;

/**
 * Representa un equipo que participa en torneos.
 * Un equipo está compuesto por varios jugadores.
 */
public class Equipo extends Participante {

    private String nombreEquipo;
    private ArrayList<Jugador> integrantes;


    /**
     * Crea un equipo con un identificador y un nombre.
     * @param id identificador del equipo
     * @param nombreEquipo nombre del equipo
     */
    public Equipo(int id, String nombreEquipo) {
        super(id, nombreEquipo);

        if (nombreEquipo == null || nombreEquipo.isBlank()) {
            throw new IllegalArgumentException("El nombre del equipo no puede estar vacío.");
        }

        this.nombreEquipo = nombreEquipo;
        this.integrantes = new ArrayList<>();
    }

    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public ArrayList<Jugador> getIntegrantes() {
        return new ArrayList<>(integrantes);
    }

    public void agregarJugador(Jugador jugador) {
        if (jugador == null) {
            throw new IllegalArgumentException("El jugador no puede ser null.");
        }

        for (Jugador integrante : integrantes) {
            if (integrante.getId() == jugador.getId()) {
                throw new IllegalArgumentException("El jugador ya pertenece al equipo.");
            }
        }

        integrantes.add(jugador);
    }

    public boolean eliminarJugador(int idJugador) {
        for (Jugador integrante : integrantes) {
            if (integrante.getId() == idJugador) {
                integrantes.remove(integrante);
                return true;
            }
        }

        return false;
    }

    public int cantidadIntegrantes() {
        return integrantes.size();
    }

    @Override
    public String generarResumen() {
        return "Equipo: " + nombreEquipo +
                " | Integrantes: " + cantidadIntegrantes() +
                " | " + getEstadistica();
    }

    @Override
    public String toString() {
        return generarResumen();
    }
}