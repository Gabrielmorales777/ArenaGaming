package modelo;

/**
 * Define el comportamiento de los objetos que pueden generar un resumen.
 */

public interface Resumible {

    /**
     * Genera una descripción resumida del objeto.
     * @return resumen del objeto
     */
    String generarResumen();
}
