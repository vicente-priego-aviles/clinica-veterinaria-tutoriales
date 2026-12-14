package dev.javacadabra.clinica.aplicacion.servicio;

import org.springframework.stereotype.Service;

import dev.javacadabra.clinica.aplicacion.dto.MascotaDTO;
import dev.javacadabra.clinica.aplicacion.dto.NuevaMascotaDTO;
import dev.javacadabra.clinica.aplicacion.mapper.MascotaMapper;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.RegistrarMascotaCasoUso;
import dev.javacadabra.clinica.dominio.modelo.Mascota;
import dev.javacadabra.clinica.infraestructura.adaptador.salida.persistencia.MascotaRepositorioEnMemoria;

@Service
public class MascotaServicio implements RegistrarMascotaCasoUso {

    private final MascotaRepositorioEnMemoria mascotas;
    private final MascotaMapper mapper;

    public MascotaServicio(MascotaRepositorioEnMemoria mascotas, MascotaMapper mapper) {
        this.mascotas = mascotas;
        this.mapper = mapper;
    }

    @Override
    public MascotaDTO registrar(NuevaMascotaDTO nueva) {
        Mascota mascota = mapper.aDominio(nueva);
        mascotas.guardar(mascota);
        return mapper.aDTO(mascota);
    }
}
