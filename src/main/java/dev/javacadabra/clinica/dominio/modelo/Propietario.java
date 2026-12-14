package dev.javacadabra.clinica.dominio.modelo;

import org.springframework.util.StringUtils;

/** Objeto de valor: los datos de contacto de la persona responsable de una mascota. */
public record Propietario(String nombre, String telefono, String email) {

    public Propietario {
        if (!StringUtils.hasText(nombre)) {
            throw new IllegalArgumentException("El nombre del propietario es obligatorio");
        }
        if (!StringUtils.hasText(telefono)) {
            throw new IllegalArgumentException("El teléfono del propietario es obligatorio");
        }
    }
}
