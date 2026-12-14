package dev.javacadabra.clinica.infraestructura.adaptador.salida.persistencia;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Repository;

import dev.javacadabra.clinica.dominio.modelo.Mascota;
import dev.javacadabra.clinica.dominio.modelo.MascotaId;
import dev.javacadabra.clinica.dominio.repositorio.MascotaRepositorio;

@Repository
public class MascotaRepositorioEnMemoria implements MascotaRepositorio {

    private final Map<MascotaId, Mascota> mascotas = new ConcurrentHashMap<>();

    @Override
    public void guardar(Mascota mascota) {
        mascotas.put(mascota.getId(), mascota);
    }

    @Override
    public Optional<Mascota> buscarPorId(MascotaId id) {
        return Optional.ofNullable(mascotas.get(id));
    }
}
