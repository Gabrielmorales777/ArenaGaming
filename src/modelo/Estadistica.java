package modelo;
/**
 * Almacena las estadísticas de rendimiento de un participante.
 * Registra victorias, derrotas, empates y puntos obtenidos.
 */
    public class Estadistica {

        private int victorias;
        private int derrotas;
        private int empates;
        private int puntos;
    /**
     * Inicializa todas las estadísticas en cero.
     */
        public Estadistica() {
            this.victorias = 0;
            this.derrotas = 0;
            this.empates = 0;
            this.puntos = 0;
        }

        public void registrarVictoria(int puntosObtenidos) {
            victorias++;
            puntos += puntosObtenidos;
        }

        public void registrarDerrota(int puntosObtenidos) {
            derrotas++;
            puntos += puntosObtenidos;
        }

        public void registrarEmpate(int puntosObtenidos) {
            empates++;
            puntos += puntosObtenidos;
        }

        public int getVictorias() {
            return victorias;
        }

        public int getDerrotas() {
            return derrotas;
        }

        public int getEmpates() {
            return empates;
        }

        public int getPuntos() {
            return puntos;
        }

        @Override
        public String toString() {
            return "Victorias: " + victorias +
                    " | Derrotas: " + derrotas +
                    " | Empates: " + empates +
                    " | Puntos: " + puntos;
        }
    }


