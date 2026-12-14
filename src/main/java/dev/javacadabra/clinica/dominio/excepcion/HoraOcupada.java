package dev.javacadabra.clinica.dominio.excepcion;

public class HoraOcupada extends VisitaNoPermitidaExcepcion {

    public HoraOcupada(String veterinario) {
        super(veterinario + " ya tiene una visita a esa hora");
    }
}
