package dev.javacadabra.clinica.aplicacion.puerto.entrada;

import dev.javacadabra.clinica.aplicacion.dto.MascotaDTO;
import dev.javacadabra.clinica.aplicacion.dto.NuevaMascotaDTO;

public interface RegistrarMascotaCasoUso {

    MascotaDTO registrar(NuevaMascotaDTO nueva);
}
