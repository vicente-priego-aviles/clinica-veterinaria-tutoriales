package dev.javacadabra.clinica.aplicacion.puerto.salida;

public class LaboratorioNoDisponibleExcepcion extends RuntimeException {

    public LaboratorioNoDisponibleExcepcion(String mensaje) {
        super(mensaje);
    }
}
