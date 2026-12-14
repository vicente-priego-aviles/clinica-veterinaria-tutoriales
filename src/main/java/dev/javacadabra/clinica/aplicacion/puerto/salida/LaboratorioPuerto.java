package dev.javacadabra.clinica.aplicacion.puerto.salida;

import dev.javacadabra.clinica.dominio.modelo.VisitaId;

/** El laboratorio externo que analiza las muestras. */
public interface LaboratorioPuerto {

    String solicitarAnalitica(VisitaId visitaId);
}
