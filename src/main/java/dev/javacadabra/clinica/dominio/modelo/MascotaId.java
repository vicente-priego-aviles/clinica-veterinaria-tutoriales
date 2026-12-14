package dev.javacadabra.clinica.dominio.modelo;

import java.util.UUID;

/** Identificador de una mascota. */
public record MascotaId(UUID valor) {

    public MascotaId {
        if (valor == null) {
            throw new IllegalArgumentException("El identificador es obligatorio");
        }
    }

    public static MascotaId nuevo() {
        return new MascotaId(UUID.randomUUID());
    }
}
