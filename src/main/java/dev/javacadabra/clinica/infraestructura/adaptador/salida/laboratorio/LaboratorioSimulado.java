package dev.javacadabra.clinica.infraestructura.adaptador.salida.laboratorio;

import java.util.concurrent.atomic.AtomicInteger;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import dev.javacadabra.clinica.aplicacion.puerto.salida.LaboratorioNoDisponibleExcepcion;
import dev.javacadabra.clinica.aplicacion.puerto.salida.LaboratorioPuerto;
import dev.javacadabra.clinica.dominio.modelo.VisitaId;

/** Hace de laboratorio externo: falla una de cada {@code fallarCada} peticiones (0, nunca). */
@Component
public class LaboratorioSimulado implements LaboratorioPuerto {

    private static final Logger log = LoggerFactory.getLogger(LaboratorioSimulado.class);

    private final int fallarCada;
    private final AtomicInteger peticiones = new AtomicInteger();

    public LaboratorioSimulado(@Value("${clinica.laboratorio.fallar-cada}") int fallarCada) {
        this.fallarCada = fallarCada;
    }

    @Override
    public String solicitarAnalitica(VisitaId visitaId) {
        int numero = peticiones.incrementAndGet();
        if (fallarCada > 0 && numero % fallarCada == 0) {
            log.warn("El laboratorio no responde (petición {})", numero);
            throw new LaboratorioNoDisponibleExcepcion("El laboratorio no responde");
        }
        log.info("Analítica {} solicitada para la visita {}", numero, visitaId.valor());
        return "LAB-" + numero;
    }
}
