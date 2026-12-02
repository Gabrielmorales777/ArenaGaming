
package modelo;

public abstract class Participante {

    private int id;
    private String nombre;
    private Estadistica estadistica;

    public Participante(int id, String nombre) {
        this(id, nombre, new Estadistica());
    }

    public Participante(int id, String nombre, Estadistica estadistica) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser positivo.");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        this.id = id;
        this.nombre = nombre;
        this.estadistica = estadistica;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Estadistica getEstadistica() {
        return estadistica;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }

        this.nombre = nombre;
    }

    public abstract String generarResumen();

    @Override
    public String toString() {
        return "ID: " + id +
                " | Nombre: " + nombre +
                " | " + estadistica;
    }
}
