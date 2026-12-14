package dev.javacadabra.clinica.aplicacion.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record VisitaDTO(UUID id, UUID mascotaId, String veterinario, LocalDateTime fechaHora, String motivo,
                        String estado) {
}
