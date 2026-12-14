package dev.javacadabra.clinica;

import java.time.Clock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ClinicaApplication {

    public static void main(String[] args) {
        SpringApplication.run(ClinicaApplication.class, args);
    }

    /** El reloj se inyecta para que los tests puedan fijar la hora. */
    @Bean
    Clock reloj() {
        return Clock.systemDefaultZone();
    }
}
