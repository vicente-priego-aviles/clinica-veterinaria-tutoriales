package dev.javacadabra.clinica.dominio.excepcion;

public class NoEncontradoExcepcion extends RuntimeException {

    public NoEncontradoExcepcion(String mensaje) {
        super(mensaje);
    }
}
