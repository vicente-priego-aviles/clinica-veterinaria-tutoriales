package dev.javacadabra.clinica.aplicacion.mapper;

import org.springframework.stereotype.Component;

import dev.javacadabra.clinica.aplicacion.dto.VisitaDTO;
import dev.javacadabra.clinica.dominio.modelo.Visita;

@Component
public class VisitaMapper {

    public VisitaDTO aDTO(Visita visita) {
        return new VisitaDTO(
                visita.getId().valor(),
                visita.getMascotaId().valor(),
                visita.getVeterinario(),
                visita.getFechaHora(),
                visita.getMotivo(),
                visita.getEstado().name());
    }
}
