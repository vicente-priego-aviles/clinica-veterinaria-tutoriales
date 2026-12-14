package dev.javacadabra.clinica.aplicacion.puerto.entrada;

import dev.javacadabra.clinica.aplicacion.dto.NuevaVisitaDTO;
import dev.javacadabra.clinica.aplicacion.dto.VisitaDTO;

public interface ProgramarVisitaCasoUso {

    VisitaDTO programar(NuevaVisitaDTO nueva);
}
