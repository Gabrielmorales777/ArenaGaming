
package modelo;
/**
 * Representa una partida eliminatoria en la que no se permiten empates.
 * El ganador obtiene un punto.
 */
public class PartidaEliminatoria extends Partida {

    public PartidaEliminatoria(int id, Participante participanteA,
                               Participante participanteB) {
        super(id, participanteA, participanteB);
    }

    @Override
    protected boolean permiteEmpate() {
        return false;
    }
    /**
     * Crea una partida eliminatoria entre dos participantes.
     * @param id identificador de la partida
     * @param participanteA primer participante
     * @param participanteB segundo participante
     */;
    @Override
    public int calcularPuntosPara(Participante participante) {

        if (participante == null) {
            throw new IllegalArgumentException("El participante no puede ser null.");
        }

        if (getEstado() != EstadoPartida.FINALIZADA) {
            return 0;
        }

        if (participante.getId() == getParticipanteA().getId()
                || participante.getId() == getParticipanteB().getId()) {

            return participante.getId() == getGanador().getId() ? 1 : 0;
        }

        throw new IllegalArgumentException("El participante no juega esta partida.");
    }
}
