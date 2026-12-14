package dev.javacadabra.clinica.dominio.excepcion;

import dev.javacadabra.clinica.dominio.modelo.MascotaId;
import dev.javacadabra.clinica.dominio.modelo.VisitaId;

public class NoEncontradoExcepcion extends RuntimeException {

    public NoEncontradoExcepcion(String mensaje) {
        super(mensaje);
    }

    public static NoEncontradoExcepcion mascota(MascotaId id) {
        return new NoEncontradoExcepcion("No existe la mascota " + id.valor());
    }

    public static NoEncontradoExcepcion visita(VisitaId id) {
        return new NoEncontradoExcepcion("No existe la visita " + id.valor());
    }
}
