package dev.javacadabra.clinica.aplicacion.puerto.entrada;

import java.util.UUID;

import dev.javacadabra.clinica.aplicacion.dto.VisitaDTO;

public interface CancelarVisitaCasoUso {

    VisitaDTO cancelar(UUID visitaId);
}
