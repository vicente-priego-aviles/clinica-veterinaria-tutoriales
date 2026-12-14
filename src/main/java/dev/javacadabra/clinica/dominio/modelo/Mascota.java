package dev.javacadabra.clinica.dominio.modelo;

import java.time.LocalDate;
import java.time.Period;
import java.util.Objects;

/** Agregado: una mascota y los datos de su propietario. */
public class Mascota {

    private final MascotaId id;
    private final String nombre;
    private final Especie especie;
    private final LocalDate fechaNacimiento;
    private final Propietario propietario;

    private Mascota(Builder builder) {
        if (builder.nombre == null || builder.nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre de la mascota es obligatorio");
        }
        if (builder.especie == null) {
            throw new IllegalArgumentException("La especie es obligatoria");
        }
        if (builder.propietario == null) {
            throw new IllegalArgumentException("El propietario es obligatorio");
        }
        this.id = builder.id == null ? MascotaId.nuevo() : builder.id;
        this.nombre = builder.nombre;
        this.especie = builder.especie;
        this.fechaNacimiento = builder.fechaNacimiento;
        this.propietario = builder.propietario;
    }

    public static Builder builder() {
        return new Builder();
    }

    public MascotaId getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Especie getEspecie() {
        return especie;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    /** Años cumplidos. */
    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public Propietario getPropietario() {
        return propietario;
    }

    @Override
    public boolean equals(Object otro) {
        return otro instanceof Mascota mascota && id.equals(mascota.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Mascota(id=" + id + ", nombre=" + nombre + ", especie=" + especie + ")";
    }

    public static class Builder {

        private MascotaId id;
        private String nombre;
        private Especie especie;
        private LocalDate fechaNacimiento;
        private Propietario propietario;

        public Builder id(MascotaId id) {
            this.id = id;
            return this;
        }

        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public Builder especie(Especie especie) {
            this.especie = especie;
            return this;
        }

        public Builder fechaNacimiento(LocalDate fechaNacimiento) {
            this.fechaNacimiento = fechaNacimiento;
            return this;
        }

        public Builder propietario(Propietario propietario) {
            this.propietario = propietario;
            return this;
        }

        public Mascota build() {
            return new Mascota(this);
        }
    }
}
