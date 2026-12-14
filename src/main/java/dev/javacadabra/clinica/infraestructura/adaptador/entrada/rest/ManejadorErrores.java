package dev.javacadabra.clinica.infraestructura.adaptador.entrada.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import dev.javacadabra.clinica.aplicacion.puerto.salida.LaboratorioNoDisponibleExcepcion;
import dev.javacadabra.clinica.dominio.excepcion.NoEncontradoExcepcion;
import dev.javacadabra.clinica.dominio.excepcion.VisitaNoPermitidaExcepcion;

/** Traduce las excepciones a respuestas HTTP. */
@RestControllerAdvice
public class ManejadorErrores {

    @ExceptionHandler
    ProblemDetail datosIncorrectos(IllegalArgumentException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, e.getMessage());
    }

    @ExceptionHandler
    ProblemDetail noEncontrado(NoEncontradoExcepcion e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler
    ProblemDetail noPermitida(VisitaNoPermitidaExcepcion e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler
    ProblemDetail laboratorioNoDisponible(LaboratorioNoDisponibleExcepcion e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.SERVICE_UNAVAILABLE, e.getMessage());
    }
}
