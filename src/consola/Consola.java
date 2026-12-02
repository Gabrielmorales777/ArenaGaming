
package consola;

import gestor.SistemaTorneos;
import modelo.Jugador;
import modelo.Equipo;
import modelo.Participante;
import modelo.Videojuego;
import modelo.Modalidad;
import modelo.Torneo;
import persistencia.RepositorioArchivo;
import java.io.IOException;
import java.util.Scanner;
import modelo.Resumible;

public class Consola {

    private SistemaTorneos sistema;
    private Scanner scanner;
    private RepositorioArchivo repositorio;

    public Consola(SistemaTorneos sistema) {
        this.sistema = sistema;
        this.scanner = new Scanner(System.in);
        this.repositorio = new RepositorioArchivo();
    }

    public void iniciar() {
        int opcion;

        do {
            System.out.println("\n===== ARENA GAMING =====");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Registrar equipo");
            System.out.println("3. Listar participantes");
            System.out.println("4. Reporte de participantes");
            System.out.println("5. Registrar videojuego");
            System.out.println("6. Crear torneo");
            System.out.println("7. Listar torneos");
            System.out.println("8. Inscribir participante en torneo");
            System.out.println("9. Listar inscriptos de un torneo");
            System.out.println("10. Crear partida");
            System.out.println("11. Registrar resultado");
            System.out.println("12. Tabla de posiciones");
            System.out.println("13. Guardar participantes");
            System.out.println("14. Buscar participante");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = leerEntero();

            switch (opcion) {
                case 1:
                    registrarJugador();
                    break;

                case 2:
                    registrarEquipo();
                    break;

                case 3:
                    listarParticipantes();
                    break;

                case 4:
                    mostrarReporte();
                    break;
                case 5:
                    registrarVideojuego();
                    break;

                case 6:
                    crearTorneo();
                    break;

                case 7:
                    listarTorneos();
                    break;

                case 8:
                    inscribirParticipante();
                    break;

                case 9:
                    listarInscriptos();
                    break;

                case 10:
                    crearPartida();
                    break;

                case 11:
                    registrarResultado();
                    break;

                case 12:
                    mostrarTablaPosiciones();
                    break;

                case 13:
                    guardarParticipantes();
                    break;

                case 14:
                    buscarParticipante();
                    break;

                case 0:
                    System.out.println("Cerrando Arena Gaming...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);
    }

    private void registrarJugador() {
        try {
            System.out.print("ID del jugador: ");
            int id = leerEntero();

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Nickname: ");
            String nickname = scanner.nextLine();

            System.out.print("Edad: ");
            int edad = leerEntero();

            Jugador jugador = new Jugador(
                    id, nombre, nickname, edad
            );

            sistema.agregarParticipante(jugador);

            System.out.println("Jugador registrado correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void registrarEquipo() {
        try {
            System.out.print("ID del equipo: ");
            int id = leerEntero();

            System.out.print("Nombre del equipo: ");
            String nombre = scanner.nextLine();

            Equipo equipo = new Equipo(id, nombre);

            sistema.agregarParticipante(equipo);

            System.out.println("Equipo registrado correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listarParticipantes() {
        if (sistema.getParticipantes().isEmpty()) {
            System.out.println("No hay participantes registrados.");
            return;
        }

        System.out.println("\n--- PARTICIPANTES ---");

        for (Participante participante :
                sistema.getParticipantes()) {

            System.out.println(
                    "ID: " + participante.getId()
                            + " | " + participante
            );
        }
    }

    private void mostrarReporte() {
        String reporte = sistema.generarReporteParticipantes();

        if (reporte.isEmpty()) {
            System.out.println("No hay participantes para mostrar.");
        } else {
            System.out.println("\n--- REPORTE ---");
            System.out.println(reporte);
        }
    }

    private int leerEntero() {
        while (true) {
            String entrada = scanner.nextLine();

            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.print(
                        "Ingrese un número válido: "
                );
            }
        }
    }

    private void registrarVideojuego() {
        try {
            System.out.print("ID del videojuego: ");
            int id = leerEntero();

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Género: ");
            String genero = scanner.nextLine();

            System.out.println("Modalidad:");
            System.out.println("1. Individual");
            System.out.println("2. Equipos");
            System.out.print("Seleccione: ");

            int opcion = leerEntero();

            Modalidad modalidad;
            int minimo;
            int maximo;

            if (opcion == 1) {
                modalidad = Modalidad.INDIVIDUAL;
                minimo = 1;
                maximo = 1;

            } else if (opcion == 2) {
                modalidad = Modalidad.EQUIPOS;

                System.out.print("Cantidad mínima de integrantes: ");
                minimo = leerEntero();

                System.out.print("Cantidad máxima de integrantes: ");
                maximo = leerEntero();

            } else {
                System.out.println("Modalidad inválida.");
                return;
            }

            Videojuego videojuego = new Videojuego(
                    id, nombre, genero, modalidad, minimo, maximo
            );

            sistema.agregarVideojuego(videojuego);

            System.out.println("Videojuego registrado correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void crearTorneo() {
        try {
            if (sistema.getVideojuegos().isEmpty()) {
                System.out.println("Primero debe registrar un videojuego.");
                return;
            }

            System.out.println("\n--- VIDEOJUEGOS DISPONIBLES ---");

            for (Videojuego videojuego : sistema.getVideojuegos()) {
                System.out.println(videojuego);
            }

            System.out.print("ID del torneo: ");
            int id = leerEntero();

            System.out.print("Nombre del torneo: ");
            String nombre = scanner.nextLine();

            System.out.print("ID del videojuego: ");
            int idVideojuego = leerEntero();

            Videojuego videojuego =
                    sistema.buscarVideojuego(idVideojuego);

            if (videojuego == null) {
                System.out.println("No se encontró ese videojuego.");
                return;
            }

            Torneo torneo = new Torneo(
                    id, nombre, videojuego
            );

            sistema.agregarTorneo(torneo);

            System.out.println("Torneo creado correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void listarTorneos() {
        if (sistema.getTorneos().isEmpty()) {
            System.out.println("No hay torneos registrados.");
            return;
        }

        System.out.println("\n--- TORNEOS ---");

        for (Torneo torneo : sistema.getTorneos()) {
            Resumible elemento = torneo;

            System.out.println(
                    "ID: " + torneo.getId()
                            + " | " + sistema.generarResumen(elemento)
            );
        }
    }


    private void inscribirParticipante() {
        try {
            System.out.println("--- TORNEOS ---");

            for (Torneo torneo : sistema.getTorneos()) {
                System.out.println(torneo);
            }

            System.out.print("ID del torneo: ");
            int idTorneo = leerEntero();

            Torneo torneo = sistema.buscarTorneo(idTorneo);

            if (torneo == null) {
                System.out.println("No se encontró el torneo.");
                return;
            }

            System.out.println("--- PARTICIPANTES ---");

            for (Participante participante :
                    sistema.getParticipantes()) {
                System.out.println(participante);
            }

            System.out.print("ID del participante: ");
            int idParticipante = leerEntero();

            Participante participante =
                    sistema.buscarParticipante(idParticipante);

            if (participante == null) {
                System.out.println("No se encontró el participante.");
                return;
            }

            System.out.print("ID de inscripción: ");
            int idInscripcion = leerEntero();

            torneo.inscribirParticipante(
                    idInscripcion, participante
            );

            System.out.println("Inscripción realizada correctamente.");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void listarInscriptos() {
        System.out.print("ID del torneo: ");
        int idTorneo = leerEntero();

        Torneo torneo = sistema.buscarTorneo(idTorneo);

        if (torneo == null) {
            System.out.println("No se encontró el torneo.");
            return;
        }

        if (torneo.getInscripciones().isEmpty()) {
            System.out.println("No hay inscriptos.");
            return;
        }

        System.out.println("--- INSCRIPTOS ---");

        for (modelo.Inscripcion inscripcion :
                torneo.getInscripciones()) {
            System.out.println(inscripcion);
        }
    }

    private void registrarResultado() {
        try {
            System.out.println("--- TORNEOS ---");

            for (Torneo torneo : sistema.getTorneos()) {
                System.out.println(torneo);
            }

            System.out.print("ID del torneo: ");
            int idTorneo = leerEntero();

            Torneo torneo = sistema.buscarTorneo(idTorneo);

            if (torneo == null) {
                System.out.println("No se encontró el torneo.");
                return;
            }

            System.out.println("--- PARTIDAS ---");

            for (modelo.Partida partida : torneo.getPartidas()) {
                System.out.println(partida);
            }

            System.out.print("ID de la partida: ");
            int idPartida = leerEntero();

            System.out.print("Marcador A: ");
            int marcadorA = leerEntero();

            System.out.print("Marcador B: ");
            int marcadorB = leerEntero();

            torneo.registrarResultado(
                    idPartida, marcadorA, marcadorB
            );

            System.out.println("Resultado registrado correctamente.");

        } catch (IllegalArgumentException |
                 IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void mostrarTablaPosiciones() {
        System.out.println("--- TORNEOS ---");

        for (Torneo torneo : sistema.getTorneos()) {
            System.out.println(torneo);
        }

        System.out.print("ID del torneo: ");
        int idTorneo = leerEntero();

        Torneo torneo = sistema.buscarTorneo(idTorneo);

        if (torneo == null) {
            System.out.println("No se encontró el torneo.");
            return;
        }

        System.out.println("--- TABLA DE POSICIONES ---");

        for (Participante participante :
                torneo.generarTablaPosiciones()) {

            System.out.println(
                    participante.getNombre()
                            + " | Puntos: "
                            + participante.getEstadistica().getPuntos()
            );
        }
    }


    private void crearPartida() {
        try {
            System.out.println("--- TORNEOS ---");

            for (Torneo torneo : sistema.getTorneos()) {
                System.out.println(torneo);
            }

            System.out.print("ID del torneo: ");
            int idTorneo = leerEntero();

            Torneo torneo = sistema.buscarTorneo(idTorneo);

            if (torneo == null) {
                System.out.println("No se encontró el torneo.");
                return;
            }

            if (torneo.getInscripciones().size() < 2) {
                System.out.println("Se necesitan al menos 2 inscriptos.");
                return;
            }

            System.out.println("--- INSCRIPTOS ---");

            for (modelo.Inscripcion inscripcion :
                    torneo.getInscripciones()) {
                System.out.println(inscripcion);
            }

            System.out.print("ID de la partida: ");
            int idPartida = leerEntero();

            System.out.print("ID del participante A: ");
            int idA = leerEntero();

            System.out.print("ID del participante B: ");
            int idB = leerEntero();

            Participante participanteA =
                    sistema.buscarParticipante(idA);

            Participante participanteB =
                    sistema.buscarParticipante(idB);

            if (participanteA == null || participanteB == null) {
                System.out.println("No se encontró un participante.");
                return;
            }

            System.out.println("Tipo de partida:");
            System.out.println("1. Grupal (permite empate)");
            System.out.println("2. Eliminatoria (sin empate)");
            System.out.print("Seleccione: ");

            int tipo = leerEntero();

            modelo.Partida partida;

            if (tipo == 1) {
                partida = new modelo.PartidaGrupal(
                        idPartida, participanteA, participanteB
                );

            } else if (tipo == 2) {
                partida = new modelo.PartidaEliminatoria(
                        idPartida, participanteA, participanteB
                );

            } else {
                System.out.println("Tipo inválido.");
                return;
            }

            torneo.crearPartida(partida);

            System.out.println("Partida creada correctamente.");

        } catch (IllegalArgumentException |
                 IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }


    private void guardarParticipantes() {
        try {
            repositorio.guardarParticipantes(sistema);

            System.out.println(
                    "Participantes guardados correctamente."
            );

        } catch (IOException e) {
            System.out.println(
                    "Error al guardar los participantes: "
                            + e.getMessage()
            );
        }
    }

    private void buscarParticipante() {
        System.out.print("Ingrese el ID del participante: ");
        int id = leerEntero();

        Participante participante =
                sistema.buscarParticipante(id);

        if (participante == null) {
            System.out.println("No se encontró el participante.");
        } else {
            System.out.println("--- PARTICIPANTE ENCONTRADO ---");
            System.out.println(participante);
        }
    }

}
