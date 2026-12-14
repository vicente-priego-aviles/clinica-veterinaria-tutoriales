package dev.javacadabra.clinica.dominio.modelo;

/** Objeto de valor: los datos de contacto de la persona responsable de una mascota. */
public record Propietario(String nombre, String telefono, String email) {

    public Propietario {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del propietario es obligatorio");
        }
        if (telefono == null || telefono.isBlank()) {
            throw new IllegalArgumentException("El teléfono del propietario es obligatorio");
        }
    }
}
