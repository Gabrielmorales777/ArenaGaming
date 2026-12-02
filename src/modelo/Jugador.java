package modelo;

public class Jugador extends Participante implements Resumible {

    private String nickname;
    private int edad;

    public Jugador(int id, String nombre, String nickname, int edad) {
        super(id, nombre);

        if (nickname == null || nickname.isBlank()) {
            throw new IllegalArgumentException("El nickname no puede estar vacío.");
        }

        if (edad <= 0) {
            throw new IllegalArgumentException("La edad debe ser positiva.");
        }

        this.nickname = nickname;
        this.edad = edad;
    }

    public String getNickname() {
        return nickname;
    }

    public int getEdad() {
        return edad;
    }

    public void setNickname(String nickname) {
        if (nickname == null || nickname.isBlank()) {
            throw new IllegalArgumentException("El nickname no puede estar vacío.");
        }

        this.nickname = nickname;
    }

    @Override
    public String generarResumen() {
        return "Jugador: " + getNombre() +
                " | Nickname: " + nickname +
                " | Edad: " + edad +
                " | " + getEstadistica();
    }

    @Override
    public String toString() {
        return generarResumen();
    }
}