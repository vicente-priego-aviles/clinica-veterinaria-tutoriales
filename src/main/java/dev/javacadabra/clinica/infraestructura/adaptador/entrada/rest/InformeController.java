package dev.javacadabra.clinica.infraestructura.adaptador.entrada.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.javacadabra.clinica.infraestructura.adaptador.salida.persistencia.VisitaRepositorioEnMemoria;

@RestController
public class InformeController {

    private final VisitaRepositorioEnMemoria visitas;

    public InformeController(VisitaRepositorioEnMemoria visitas) {
        this.visitas = visitas;
    }

    @GetMapping("/informes/visitas")
    public int totalDeVisitas() {
        return visitas.total();
    }
}
