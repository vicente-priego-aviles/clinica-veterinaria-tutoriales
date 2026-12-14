package dev.javacadabra.clinica.dominio.modelo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import dev.javacadabra.clinica.dominio.excepcion.VisitaNoPermitidaExcepcion;

class VisitaTest {

    private static final LocalDateTime AHORA = LocalDateTime.of(2027, 1, 15, 10, 0);

    @Test
    void se_programa_en_el_futuro() {
        Visita visita = visitaPara(AHORA.plusDays(1));

        assertThat(visita.getEstado()).isEqualTo(EstadoVisita.PROGRAMADA);
    }

    @Test
    void no_se_programa_en_el_pasado() {
        assertThatThrownBy(() -> visitaPara(AHORA.minusMinutes(1)))
                .isInstanceOf(VisitaNoPermitidaExcepcion.class);
    }

    @Test
    void no_se_cancela_dos_veces() {
        Visita visita = visitaPara(AHORA.plusDays(1));
        visita.cancelar(AHORA);

        assertThat(visita.getEstado()).isEqualTo(EstadoVisita.CANCELADA);
        assertThatThrownBy(() -> visita.cancelar(AHORA)).isInstanceOf(VisitaNoPermitidaExcepcion.class);
    }

    @Test
    void no_se_cancela_una_visita_que_ya_ha_empezado() {
        Visita visita = visitaPara(AHORA.plusDays(1));

        assertThatThrownBy(() -> visita.cancelar(AHORA.plusDays(1))).isInstanceOf(VisitaNoPermitidaExcepcion.class);
    }

    private static Visita visitaPara(LocalDateTime fechaHora) {
        return Visita.programar(MascotaId.nuevo(), "Dra. Ruiz", fechaHora, "Vacuna", AHORA);
    }
}
