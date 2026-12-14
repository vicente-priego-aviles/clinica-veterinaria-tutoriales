package dev.javacadabra.clinica.infraestructura.adaptador.salida.persistencia;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import dev.javacadabra.clinica.dominio.modelo.Visita;
import dev.javacadabra.clinica.dominio.modelo.VisitaId;
import dev.javacadabra.clinica.dominio.repositorio.VisitaRepositorio;

@Repository
public class VisitaRepositorioEnMemoria implements VisitaRepositorio {

    private final Map<VisitaId, Visita> visitas = new ConcurrentHashMap<>();

    @Override
    public void guardar(Visita visita) {
        visitas.put(visita.getId(), visita);
    }

    @Override
    public Optional<Visita> buscarPorId(VisitaId id) {
        return Optional.ofNullable(visitas.get(id));
    }

    public int total() {
        return visitas.size();
    }

    @Override
    public boolean estaOcupado(String veterinario, LocalDateTime fechaHora) {
        return visitas.values().stream()
                .filter(Visita::estaProgramada)
                .anyMatch(v -> v.getVeterinario().equals(veterinario) && v.getFechaHora().equals(fechaHora));
    }
}
