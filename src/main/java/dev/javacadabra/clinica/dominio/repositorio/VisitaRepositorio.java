package dev.javacadabra.clinica.dominio.repositorio;

import java.time.LocalDateTime;
import java.util.Optional;

import dev.javacadabra.clinica.dominio.modelo.Visita;
import dev.javacadabra.clinica.dominio.modelo.VisitaId;

public interface VisitaRepositorio {

    void guardar(Visita visita);

    Optional<Visita> buscarPorId(VisitaId id);

    /** ¿Tiene ya el veterinario una visita programada a esa hora? */
    boolean estaOcupado(String veterinario, LocalDateTime fechaHora);
}
