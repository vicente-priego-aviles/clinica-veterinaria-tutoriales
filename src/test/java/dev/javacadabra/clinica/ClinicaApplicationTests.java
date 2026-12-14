package dev.javacadabra.clinica;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.test.web.servlet.assertj.MvcTestResult;

import com.jayway.jsonpath.JsonPath;

/** Recorre la API entera con la aplicación arrancada. */
@SpringBootTest(properties = "clinica.laboratorio.fallar-cada=2")
@AutoConfigureMockMvc
class ClinicaApplicationTests {

    @Autowired
    private MockMvcTester mvc;

    @Test
    void registra_una_mascota_y_gestiona_su_visita() throws Exception {
        MvcTestResult mascota = post("/mascotas", """
                {"nombre": "Luna", "especie": "PERRO", "fechaNacimiento": "2024-05-10",
                 "nombrePropietario": "Ana", "telefono": "600000000"}""");
        assertThat(mascota).hasStatus(HttpStatus.CREATED);

        String nuevaVisita = """
                {"mascotaId": "%s", "veterinario": "Dra. Ruiz", "fechaHora": "%s", "motivo": "Vacuna"}"""
                .formatted(id(mascota), LocalDateTime.now().plusDays(1).withNano(0));
        MvcTestResult visita = post("/visitas", nuevaVisita);
        assertThat(visita).hasStatus(HttpStatus.CREATED);
        assertThat(post("/visitas", nuevaVisita)).hasStatus(HttpStatus.CONFLICT);

        String ruta = "/visitas/" + id(visita);
        assertThat(post(ruta + "/analitica", "")).hasStatusOk().hasBodyTextEqualTo("LAB-1");
        assertThat(post(ruta + "/analitica", "")).hasStatus(HttpStatus.SERVICE_UNAVAILABLE);

        assertThat(post(ruta + "/cancelacion", "")).hasStatusOk()
                .bodyJson().extractingPath("$.estado").isEqualTo("CANCELADA");
    }

    @Test
    void rechaza_datos_incorrectos_y_visitas_que_no_existen() {
        assertThat(post("/mascotas", "{}")).hasStatus(HttpStatus.BAD_REQUEST);
        assertThat(post("/visitas/00000000-0000-0000-0000-000000000000/cancelacion", ""))
                .hasStatus(HttpStatus.NOT_FOUND);
    }

    private MvcTestResult post(String ruta, String cuerpo) {
        return mvc.post().uri(ruta).contentType(MediaType.APPLICATION_JSON).content(cuerpo).exchange();
    }

    private static String id(MvcTestResult resultado) throws Exception {
        return JsonPath.read(resultado.getResponse().getContentAsString(), "$.id");
    }
}
