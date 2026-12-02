
package modelo;
/**
 * Representa un premio que puede asignarse al ganador de un torneo.
 * Almacena su descripción, valor y estado de asignación.
 */
public class Premio {

    private int id;
    private String descripcion;
    private double valor;
    private boolean asignado;
    private Participante ganador;

    /**
     * Crea un premio sin asignar.
     * @param id identificador del premio
     * @param descripcion descripción del premio
     * @param valor valor económico del premio
     */
    public Premio(int id, String descripcion, double valor) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }

        if (descripcion == null || descripcion.isBlank()) {
            throw new IllegalArgumentException("La descripción no puede estar vacía.");
        }

        if (valor < 0) {
            throw new IllegalArgumentException("El valor no puede ser negativo.");
        }

        this.id = id;
        this.descripcion = descripcion;
        this.valor = valor;
        this.asignado = false;
        this.ganador = null;
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getValor() {
        return valor;
    }

    public boolean isAsignado() {
        return asignado;
    }

    public Participante getGanador() {
        return ganador;
    }

    /**
     * Asigna el premio a un participante ganador.
     * @param ganador participante que recibe el premio
     */
    public void asignarA(Participante ganador) {
        if (ganador == null) {
            throw new IllegalArgumentException("El ganador no puede ser nulo.");
        }

        if (asignado) {
            throw new IllegalStateException("El premio ya fue asignado.");
        }

        this.ganador = ganador;
        this.asignado = true;
    }

    @Override
    public String toString() {
        String estado = asignado
                ? "Ganador: " + ganador.getNombre()
                : "Sin asignar";

        return "Premio: " + descripcion
                + " | Valor: $" + valor
                + " | " + estado;
    }
}
