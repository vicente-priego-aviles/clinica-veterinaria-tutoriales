package dev.javacadabra.clinica.dominio.excepcion;

public class VisitaNoPermitidaExcepcion extends RuntimeException {

    public VisitaNoPermitidaExcepcion(String mensaje) {
        super(mensaje);
    }
}
