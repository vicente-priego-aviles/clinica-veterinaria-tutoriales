package dev.javacadabra.clinica.infraestructura.adaptador.entrada.rest;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import dev.javacadabra.clinica.aplicacion.dto.NuevaVisitaDTO;
import dev.javacadabra.clinica.aplicacion.dto.VisitaDTO;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.CancelarVisitaCasoUso;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.ProgramarVisitaCasoUso;
import dev.javacadabra.clinica.aplicacion.puerto.entrada.SolicitarAnaliticaCasoUso;

@RestController
@RequestMapping("/visitas")
public class VisitaController {

    private final ProgramarVisitaCasoUso programarVisita;
    private final CancelarVisitaCasoUso cancelarVisita;
    private final SolicitarAnaliticaCasoUso solicitarAnalitica;

    public VisitaController(ProgramarVisitaCasoUso programarVisita, CancelarVisitaCasoUso cancelarVisita,
                            SolicitarAnaliticaCasoUso solicitarAnalitica) {
        this.programarVisita = programarVisita;
        this.cancelarVisita = cancelarVisita;
        this.solicitarAnalitica = solicitarAnalitica;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VisitaDTO programar(@RequestBody NuevaVisitaDTO nueva) {
        return programarVisita.programar(nueva);
    }

    @PostMapping("/{id}/cancelacion")
    public VisitaDTO cancelar(@PathVariable UUID id) {
        return cancelarVisita.cancelar(id);
    }

    @PostMapping("/{id}/analitica")
    public String solicitarAnalitica(@PathVariable UUID id) {
        return solicitarAnalitica.solicitarAnalitica(id);
    }
}
