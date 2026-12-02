
package persistencia;

import gestor.SistemaTorneos;
import modelo.Participante;
import modelo.Jugador;
import modelo.Equipo;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la persistencia de participantes mediante archivos de texto.
 * Permite guardar y recuperar jugadores y equipos.
 */
public class RepositorioArchivo {

    private final Path ruta;

    /**
     * Inicializa la ruta del archivo donde se almacenan los participantes.
     */
    public RepositorioArchivo() {
        ruta = Path.of("datos", "participantes.txt");
    }

    /**
     * Guarda los participantes registrados en un archivo de texto.
     * @param sistema sistema que contiene los participantes
     * @throws IOException si ocurre un error al escribir el archivo
     */
    public void guardarParticipantes(
            SistemaTorneos sistema) throws IOException {

        Files.createDirectories(ruta.getParent());

        ArrayList<String> lineas = new ArrayList<>();

        for (Participante participante :
                sistema.getParticipantes()) {

            if (participante instanceof Jugador) {
                Jugador jugador = (Jugador) participante;

                lineas.add(
                        "J;"
                                + jugador.getId() + ";"
                                + limpiar(jugador.getNombre()) + ";"
                                + limpiar(jugador.getNickname()) + ";"
                                + jugador.getEdad()
                );

            } else if (participante instanceof Equipo) {
                Equipo equipo = (Equipo) participante;

                lineas.add(
                        "E;"
                                + equipo.getId() + ";"
                                + limpiar(equipo.getNombreEquipo())
                );
            }
        }

        Files.write(
                ruta,
                lineas,
                StandardCharsets.UTF_8
        );
    }

    /**
     * Recupera los participantes almacenados en el archivo.
     * @param sistema sistema al que se incorporan los participantes
     * @throws IOException si ocurre un error al leer el archivo
     */
    public void cargarParticipantes(
            SistemaTorneos sistema) throws IOException {

        if (!Files.exists(ruta)) {
            return;
        }

        List<String> lineas = Files.readAllLines(
                ruta,
                StandardCharsets.UTF_8
        );

        for (String linea : lineas) {
            try {
                String[] datos = linea.split(";", -1);

                if (datos[0].equals("J") && datos.length == 5) {
                    int id = Integer.parseInt(datos[1]);
                    String nombre = datos[2];
                    String nickname = datos[3];
                    int edad = Integer.parseInt(datos[4]);

                    Jugador jugador = new Jugador(
                            id, nombre, nickname, edad
                    );

                    sistema.agregarParticipante(jugador);

                } else if (datos[0].equals("E")
                        && datos.length == 3) {

                    int id = Integer.parseInt(datos[1]);
                    String nombreEquipo = datos[2];

                    Equipo equipo = new Equipo(
                            id, nombreEquipo
                    );

                    sistema.agregarParticipante(equipo);
                }

            } catch (RuntimeException e) {
                System.out.println(
                        "No se pudo cargar una línea: " + linea
                );
            }
        }
    }

    private String limpiar(String texto) {
        return texto.replace(";", ",")
                .replace("\n", " ")
                .replace("\r", " ");
    }
}
