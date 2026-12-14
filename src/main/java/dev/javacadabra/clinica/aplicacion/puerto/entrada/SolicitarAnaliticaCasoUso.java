package dev.javacadabra.clinica.aplicacion.puerto.entrada;

import java.util.UUID;

public interface SolicitarAnaliticaCasoUso {

    /** Devuelve el número de petición que da el laboratorio. */
    String solicitarAnalitica(UUID visitaId);
}
