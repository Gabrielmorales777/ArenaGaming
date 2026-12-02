
package modelo;


/**
 * Representa una partida entre dos participantes.
 * Define las operaciones comunes para los distintos tipos de partidas.
 */
public abstract class Partida {

    private int id;
    private Participante participanteA;
    private Participante participanteB;
    private int marcadorA;
    private int marcadorB;
    private EstadoPartida estado;


    /**
     * Crea una partida entre dos participantes.
     * @param id identificador de la partida
     * @param participanteA primer participante
     * @param participanteB segundo participante
     */
    public Partida(int id, Participante participanteA,
                   Participante participanteB) {

        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }

        if (participanteA == null || participanteB == null) {
            throw new IllegalArgumentException("Los participantes no pueden ser null.");
        }

        if (participanteA.getId() == participanteB.getId()) {
            throw new IllegalArgumentException("No pueden enfrentarse al mismo participante.");
        }

        this.id = id;
        this.participanteA = participanteA;
        this.participanteB = participanteB;
        this.marcadorA = 0;
        this.marcadorB = 0;
        this.estado = EstadoPartida.PENDIENTE;
    }

    public int getId() {
        return id;
    }

    public Participante getParticipanteA() {
        return participanteA;
    }

    public Participante getParticipanteB() {
        return participanteB;
    }

    public int getMarcadorA() {
        return marcadorA;
    }

    public int getMarcadorB() {
        return marcadorB;
    }

    public EstadoPartida getEstado() {
        return estado;
    }


    /**
     * Registra los marcadores y finaliza la partida.
     * @param marcadorA resultado del primer participante
     * @param marcadorB resultado del segundo participante
     */
    public void registrarResultado(int marcadorA, int marcadorB) {

        if (estado == EstadoPartida.FINALIZADA) {
            throw new IllegalStateException("La partida ya fue finalizada.");
        }

        if (marcadorA < 0 || marcadorB < 0) {
            throw new IllegalArgumentException("Los marcadores no pueden ser negativos.");
        }

        if (marcadorA == marcadorB && !permiteEmpate()) {
            throw new IllegalArgumentException("Esta partida no permite empates.");
        }

        this.marcadorA = marcadorA;
        this.marcadorB = marcadorB;
        this.estado = EstadoPartida.FINALIZADA;
    }

    public Participante getGanador() {

        if (estado != EstadoPartida.FINALIZADA) {
            return null;
        }

        if (marcadorA > marcadorB) {
            return participanteA;
        }

        if (marcadorB > marcadorA) {
            return participanteB;
        }

        return null;
    }

    public abstract int calcularPuntosPara(Participante participante);

    protected abstract boolean permiteEmpate();

    @Override
    public String toString() {
        return "Partida " + id +
                " | " + participanteA.getNombre() +
                " " + marcadorA +
                " - " + marcadorB +
                " " + participanteB.getNombre() +
                " | Estado: " + estado;
    }
}
