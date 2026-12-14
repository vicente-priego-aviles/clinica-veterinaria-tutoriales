package dev.javacadabra.clinica.aplicacion.dto;

import java.time.LocalDate;
import java.util.UUID;

public record MascotaDTO(UUID id, String nombre, String especie, LocalDate fechaNacimiento,
                         String nombrePropietario, String telefono, String email) {
}
