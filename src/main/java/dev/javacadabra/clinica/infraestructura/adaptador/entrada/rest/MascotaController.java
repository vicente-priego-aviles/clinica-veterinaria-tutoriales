package dev.javacadabra.clinica.infraestructura.adaptador.entrada.rest;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import dev.javacadabra.clinica.aplicacion.dto.MascotaDTO;
import dev.javacadabra.clinica.aplicacion.dto.NuevaMascotaDTO;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.RegistrarMascotaCasoUso;

@RestController
@RequestMapping("/mascotas")
public class MascotaController {

    private final RegistrarMascotaCasoUso registrarMascota;

    public MascotaController(RegistrarMascotaCasoUso registrarMascota) {
        this.registrarMascota = registrarMascota;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MascotaDTO registrar(@RequestBody NuevaMascotaDTO nueva) {
        return registrarMascota.registrar(nueva);
    }
}
