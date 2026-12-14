package dev.javacadabra.clinica.dominio.repositorio;

import java.util.Optional;

import dev.javacadabra.clinica.dominio.modelo.Mascota;
import dev.javacadabra.clinica.dominio.modelo.MascotaId;

public interface MascotaRepositorio {

    void guardar(Mascota mascota);

    Optional<Mascota> buscarPorId(MascotaId id);
}
