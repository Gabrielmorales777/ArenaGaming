


package consola;

import gestor.SistemaTorneos;
import persistencia.RepositorioArchivo;

import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        SistemaTorneos sistema = new SistemaTorneos();
        RepositorioArchivo repositorio =
                new RepositorioArchivo();

        // Cargar participantes guardados
        try {
            repositorio.cargarParticipantes(sistema);

        } catch (IOException e) {
            System.out.println(
                    "Error al cargar participantes: "
                            + e.getMessage()
            );
        }

        // Precargar datos de prueba
        sistema.precargarDatosPrueba();

        // Guardar los participantes de prueba
        try {
            repositorio.guardarParticipantes(sistema);

        } catch (IOException e) {
            System.out.println(
                    "Error al guardar participantes: "
                            + e.getMessage()
            );
        }

        // Iniciar el menú
        Consola consola = new Consola(sistema);
        consola.iniciar();
    }
}
