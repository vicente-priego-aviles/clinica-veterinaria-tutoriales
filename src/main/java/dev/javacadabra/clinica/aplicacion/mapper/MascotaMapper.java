package dev.javacadabra.clinica.aplicacion.mapper;

import org.springframework.stereotype.Component;

import dev.javacadabra.clinica.aplicacion.dto.MascotaDTO;
import dev.javacadabra.clinica.aplicacion.dto.NuevaMascotaDTO;
import dev.javacadabra.clinica.dominio.modelo.Mascota;
import dev.javacadabra.clinica.dominio.modelo.Propietario;

@Component
public class MascotaMapper {

    public Mascota aDominio(NuevaMascotaDTO dto) {
        return Mascota.builder()
                .nombre(dto.nombre())
                .especie(dto.especie())
                .fechaNacimiento(dto.fechaNacimiento())
                .propietario(new Propietario(dto.nombrePropietario(), dto.telefono(), dto.email()))
                .build();
    }

    public MascotaDTO aDTO(Mascota mascota) {
        return new MascotaDTO(
                mascota.getId().valor(),
                mascota.getNombre(),
                mascota.getEspecie().name(),
                mascota.getFechaNacimiento(),
                mascota.getPropietario().nombre(),
                mascota.getPropietario().telefono(),
                mascota.getPropietario().email());
    }
}
