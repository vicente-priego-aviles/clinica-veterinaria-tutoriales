package dev.javacadabra.clinica.aplicacion.dto;

import java.time.LocalDate;

import dev.javacadabra.clinica.dominio.modelo.Especie;

public record NuevaMascotaDTO(String nombre, Especie especie, LocalDate fechaNacimiento,
                              String nombrePropietario, String telefono, String email) {
}
