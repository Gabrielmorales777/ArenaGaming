
package modelo;

import java.time.LocalDate;

/**
 * Representa la inscripción de un participante en un torneo.
 * Registra el participante y la fecha de inscripción.
 */
public class Inscripcion {

    private int id;
    private Participante participante;
    private LocalDate fecha;


    /**
     * Crea una inscripción para un participante.
     * @param id identificador de la inscripción
     * @param participante participante que se inscribe
     */

    public Inscripcion(int id, Participante participante) {

        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }

        if (participante == null) {
            throw new IllegalArgumentException("El participante no puede ser null.");
        }

        this.id = id;
        this.participante = participante;
        this.fecha = LocalDate.now();
    }

    public int getId() {
        return id;
    }

    public Participante getParticipante() {
        return participante;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    @Override
    public String toString() {
        return "Inscripción N° " + id +
                " | Participante: " + participante.getNombre() +
                " | Fecha: " + fecha;
    }
}
