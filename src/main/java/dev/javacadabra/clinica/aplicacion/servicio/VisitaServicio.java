package dev.javacadabra.clinica.aplicacion.servicio;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import dev.javacadabra.clinica.aplicacion.dto.NuevaVisitaDTO;
import dev.javacadabra.clinica.aplicacion.dto.VisitaDTO;
import dev.javacadabra.clinica.aplicacion.mapper.VisitaMapper;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.CancelarVisitaCasoUso;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.ProgramarVisitaCasoUso;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.SolicitarAnaliticaCasoUso;
import dev.javacadabra.clinica.aplicacion.puerto.salida.LaboratorioPuerto;
import dev.javacadabra.clinica.dominio.excepcion.NoEncontradoExcepcion;
import dev.javacadabra.clinica.dominio.excepcion.VisitaNoPermitidaExcepcion;
import dev.javacadabra.clinica.dominio.modelo.MascotaId;
import dev.javacadabra.clinica.dominio.modelo.Visita;
import dev.javacadabra.clinica.dominio.modelo.VisitaId;
import dev.javacadabra.clinica.dominio.repositorio.MascotaRepositorio;
import dev.javacadabra.clinica.dominio.repositorio.VisitaRepositorio;

@Service
public class VisitaServicio implements ProgramarVisitaCasoUso, CancelarVisitaCasoUso, SolicitarAnaliticaCasoUso {

    private final VisitaRepositorio visitas;
    private final MascotaRepositorio mascotas;
    private final LaboratorioPuerto laboratorio;
    private final VisitaMapper mapper;
    private final Clock reloj;

    public VisitaServicio(VisitaRepositorio visitas, MascotaRepositorio mascotas, LaboratorioPuerto laboratorio,
                          VisitaMapper mapper, Clock reloj) {
        this.visitas = visitas;
        this.mascotas = mascotas;
        this.laboratorio = laboratorio;
        this.mapper = mapper;
        this.reloj = reloj;
    }

    @Override
    public VisitaDTO programar(NuevaVisitaDTO nueva) {
        MascotaId mascotaId = new MascotaId(nueva.mascotaId());
        if (mascotas.buscarPorId(mascotaId).isEmpty()) {
            throw new NoEncontradoExcepcion("No existe la mascota " + nueva.mascotaId());
        }
        Visita visita = Visita.programar(mascotaId, nueva.veterinario(), nueva.fechaHora(), nueva.motivo(),
                LocalDateTime.now(reloj));
        if (visitas.estaOcupado(visita.getVeterinario(), visita.getFechaHora())) {
            throw new VisitaNoPermitidaExcepcion(visita.getVeterinario() + " ya tiene una visita a esa hora");
        }
        visitas.guardar(visita);
        return mapper.aDTO(visita);
    }

    @Override
    public VisitaDTO cancelar(UUID visitaId) {
        Visita visita = buscar(visitaId);
        visita.cancelar(LocalDateTime.now(reloj));
        visitas.guardar(visita);
        return mapper.aDTO(visita);
    }

    @Override
    public String solicitarAnalitica(UUID visitaId) {
        return laboratorio.solicitarAnalitica(buscar(visitaId).getId());
    }

    private Visita buscar(UUID visitaId) {
        return visitas.buscarPorId(new VisitaId(visitaId))
                .orElseThrow(() -> new NoEncontradoExcepcion("No existe la visita " + visitaId));
    }
}
