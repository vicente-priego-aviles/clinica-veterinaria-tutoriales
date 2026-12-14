package dev.javacadabra.clinica.dominio.modelo;

import java.time.LocalDateTime;
import java.util.Objects;

import dev.javacadabra.clinica.dominio.excepcion.VisitaNoPermitidaExcepcion;

/** Agregado: la cita de una mascota con un veterinario. Apunta a la mascota por su identificador. */
public class Visita {

    private final VisitaId id;
    private final MascotaId mascotaId;
    private final String veterinario;
    private final LocalDateTime fechaHora;
    private final String motivo;
    private EstadoVisita estado;

    private Visita(VisitaId id, MascotaId mascotaId, String veterinario, LocalDateTime fechaHora, String motivo) {
        this.id = id;
        this.mascotaId = mascotaId;
        this.veterinario = veterinario;
        this.fechaHora = fechaHora;
        this.motivo = motivo;
        this.estado = EstadoVisita.PROGRAMADA;
    }

    /** La hora actual llega de fuera: así el dominio no depende del reloj del sistema. */
    public static Visita programar(MascotaId mascotaId, String veterinario, LocalDateTime fechaHora, String motivo,
                                   LocalDateTime ahora) {
        if (mascotaId == null) {
            throw new IllegalArgumentException("La mascota es obligatoria");
        }
        if (veterinario == null || veterinario.isBlank()) {
            throw new IllegalArgumentException("El veterinario es obligatorio");
        }
        if (fechaHora == null) {
            throw new IllegalArgumentException("La fecha y la hora son obligatorias");
        }
        if (!fechaHora.isAfter(ahora)) {
            throw new VisitaNoPermitidaExcepcion("No se puede programar una visita en el pasado");
        }
        return new Visita(VisitaId.nuevo(), mascotaId, veterinario, fechaHora, motivo);
    }

    public void cancelar(LocalDateTime ahora) {
        if (estado == EstadoVisita.CANCELADA) {
            throw new VisitaNoPermitidaExcepcion("La visita ya está cancelada");
        }
        if (!fechaHora.isAfter(ahora)) {
            throw new VisitaNoPermitidaExcepcion("No se puede cancelar una visita que ya ha empezado");
        }
        estado = EstadoVisita.CANCELADA;
    }

    public boolean estaProgramada() {
        return estado == EstadoVisita.PROGRAMADA;
    }

    public VisitaId getId() {
        return id;
    }

    public MascotaId getMascotaId() {
        return mascotaId;
    }

    public String getVeterinario() {
        return veterinario;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public EstadoVisita getEstado() {
        return estado;
    }

    @Override
    public boolean equals(Object otro) {
        return otro instanceof Visita visita && id.equals(visita.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Visita(id=" + id + ", fechaHora=" + fechaHora + ", estado=" + estado + ")";
    }
}
