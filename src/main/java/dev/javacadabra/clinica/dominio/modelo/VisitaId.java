package dev.javacadabra.clinica.dominio.modelo;

import java.util.UUID;

/** Identificador de una visita. */
public record VisitaId(UUID valor) {

    public VisitaId {
        if (valor == null) {
            throw new IllegalArgumentException("El identificador es obligatorio");
        }
    }

    public static VisitaId nuevo() {
        return new VisitaId(UUID.randomUUID());
    }
}
