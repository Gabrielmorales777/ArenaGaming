
package modelo;

/**
 * Representa una partida grupal que permite empates.
 * Calcula los puntos según el resultado obtenido.
 */
public class PartidaGrupal extends Partida {

    public PartidaGrupal(int id, Participante participanteA,
                         Participante participanteB) {
        super(id, participanteA, participanteB);
    }

    @Override
    protected boolean permiteEmpate() {
        return true;
    }
    /**
     * Crea una partida grupal entre dos participantes.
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

        if (participante.getId() == getParticipanteA().getId()) {

            if (getMarcadorA() > getMarcadorB()) {
                return 3;
            }

            if (getMarcadorA() == getMarcadorB()) {
                return 1;
            }

            return 0;
        }

        if (participante.getId() == getParticipanteB().getId()) {

            if (getMarcadorB() > getMarcadorA()) {
                return 3;
            }

            if (getMarcadorB() == getMarcadorA()) {
                return 1;
            }

            return 0;
        }

        throw new IllegalArgumentException("El participante no juega esta partida.");
    }
}
