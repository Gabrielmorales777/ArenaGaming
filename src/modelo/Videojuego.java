
package modelo;
/**
 * Representa un videojuego disponible para organizar torneos.
 * Define su género, modalidad y cantidad permitida de integrantes.
 */
public class Videojuego {

    private int id;
    private String nombre;
    private String genero;
    private Modalidad modalidad;
    private int minimoIntegrantes;
    private int maximoIntegrantes;


    /**
     * Crea un videojuego con sus características y modalidad.
     * @param id identificador del videojuego
     * @param nombre nombre del videojuego
     * @param genero género del videojuego
     * @param modalidad modalidad de participación
     * @param minimoIntegrantes cantidad mínima de integrantes
     * @param maximoIntegrantes cantidad máxima de integrantes
     */
    public Videojuego(int id, String nombre, String genero,
                      Modalidad modalidad, int minimoIntegrantes,
                      int maximoIntegrantes) {

        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacío.");
        }

        if (modalidad == null) {
            throw new IllegalArgumentException("La modalidad es obligatoria.");
        }

        if (minimoIntegrantes <= 0 || maximoIntegrantes < minimoIntegrantes) {
            throw new IllegalArgumentException("Cantidad de integrantes inválida.");
        }

        if (modalidad == Modalidad.INDIVIDUAL
                && (minimoIntegrantes != 1 || maximoIntegrantes != 1)) {
            throw new IllegalArgumentException(
                    "Un videojuego individual debe tener exactamente 1 jugador.");
        }

        this.id = id;
        this.nombre = nombre;
        this.genero = genero;
        this.modalidad = modalidad;
        this.minimoIntegrantes = minimoIntegrantes;
        this.maximoIntegrantes = maximoIntegrantes;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getGenero() {
        return genero;
    }

    public Modalidad getModalidad() {
        return modalidad;
    }

    public int getMinimoIntegrantes() {
        return minimoIntegrantes;
    }

    public int getMaximoIntegrantes() {
        return maximoIntegrantes;
    }

    /**
     * Comprueba si un participante cumple con la modalidad del videojuego.
     * @param participante participante que se desea validar
     * @return true si cumple las condiciones, false en caso contrario
     */

    public boolean validarParticipante(Participante participante) {

        if (participante == null) {
            return false;
        }

        if (modalidad == Modalidad.INDIVIDUAL) {
            return participante instanceof Jugador;
        }

        if (modalidad == Modalidad.EQUIPOS) {
            if (!(participante instanceof Equipo)) {
                return false;
            }

            Equipo equipo = (Equipo) participante;

            return equipo.cantidadIntegrantes() >= minimoIntegrantes
                    && equipo.cantidadIntegrantes() <= maximoIntegrantes;
        }

        return false;
    }

    @Override
    public String toString() {
        return "Videojuego: " + nombre +
                " | Género: " + genero +
                " | Modalidad: " + modalidad;
    }
}
