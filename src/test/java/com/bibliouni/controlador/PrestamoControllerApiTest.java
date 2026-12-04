
package com.bibliouni.controlador;

import com.bibliouni.modelo.Material;
import com.bibliouni.servicio.MaterialService;
import com.bibliouni.servicio.PrestamoService;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(PrestamoController.class)
@DisplayName("Pruebas API REST de prestamos")
class PrestamoControllerApiTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PrestamoService prestamoService;

    @MockitoBean
    private MaterialService materialService;

    @Nested
    @DisplayName("POST - Solicitudes de prestamo")
    class SolicitudesPrestamo {

        @Test
        @DisplayName("Prestamo aprobado retorna HTTP 200 y JSON anidado")
        void aprobarPrestamo() throws Exception {

            Material material =
                    new Material(1L, "Java", true);

            when(materialService.buscarPorId(1L))
                    .thenReturn(Optional.of(material));

            when(prestamoService.prestar(1L))
                    .thenReturn(true);

            mockMvc.perform(post("/api/prestamos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "materialId": 1
                        }
                        """))
                    .andExpect(status().isOk())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.aprobado").isBoolean())
                    .andExpect(jsonPath("$.aprobado").value(true))
                    .andExpect(jsonPath("$.mensaje").isString())
                    .andExpect(jsonPath("$.material").isMap())
                    .andExpect(jsonPath("$.material.id").isNumber())
                    .andExpect(jsonPath("$.material.id").value(1))
                    .andExpect(jsonPath("$.material.titulo").isString())
                    .andExpect(jsonPath("$.material.titulo").value("Java"))
                    .andExpect(jsonPath("$.material.disponible").isBoolean())
                    .andExpect(jsonPath("$.material.disponible").value(true));

            verify(prestamoService).prestar(1L);
        }

        @Test
        @DisplayName("Material inexistente retorna HTTP 404")
        void rechazarMaterialInexistente() throws Exception {

            when(materialService.buscarPorId(999L))
                    .thenReturn(Optional.empty());

            mockMvc.perform(post("/api/prestamos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "materialId": 999
                        }
                        """))
                    .andExpect(status().isNotFound())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.mensaje")
                            .value("Material no encontrado"));

            verifyNoInteractions(prestamoService);
        }

        @Test
        @DisplayName("Material no disponible retorna HTTP 409")
        void rechazarMaterialNoDisponible() throws Exception {

            Material material =
                    new Material(2L, "Software", false);

            when(materialService.buscarPorId(2L))
                    .thenReturn(Optional.of(material));

            when(prestamoService.prestar(2L))
                    .thenReturn(false);

            mockMvc.perform(post("/api/prestamos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "materialId": 2
                        }
                        """))
                    .andExpect(status().isConflict())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.mensaje")
                            .value("Material no disponible"));
        }

        @ParameterizedTest
        @ValueSource(longs = {0L, -1L, -100L})
        @DisplayName("Identificadores invalidos retornan HTTP 400")
        void rechazarIdentificadoresInvalidos(long id)
                throws Exception {

            String json = """
                {
                    "materialId": %d
                }
                """.formatted(id);

            mockMvc.perform(post("/api/prestamos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(json))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(
                    materialService, prestamoService);
        }

        @Test
        @DisplayName("Solicitud sin identificador retorna HTTP 400")
        void rechazarSolicitudSinIdentificador()
                throws Exception {

            mockMvc.perform(post("/api/prestamos")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("{}"))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(
                    materialService, prestamoService);
        }
    }

    @Nested
    @DisplayName("GET - Calculo de multas")
    class CalculoMultas {

        @ParameterizedTest
        @CsvSource({
            "0, 0",
            "1, 1000",
            "3, 3000",
            "10, 10000"
        })
        @DisplayName("Calculo de multas retorna HTTP 200")
        void calcularMulta(int dias, long multaEsperada)
                throws Exception {

            when(prestamoService.calcularMulta(dias))
                    .thenReturn(multaEsperada);

            mockMvc.perform(get("/api/prestamos/multa")
                    .param("diasRetraso", String.valueOf(dias)))
                    .andExpect(status().isOk())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.diasRetraso").isNumber())
                    .andExpect(jsonPath("$.diasRetraso").value(dias))
                    .andExpect(jsonPath("$.multa").isNumber())
                    .andExpect(jsonPath("$.multa").value(multaEsperada))
                    .andExpect(jsonPath("$.moneda").value("COP"));

            verify(prestamoService).calcularMulta(dias);
        }

        @ParameterizedTest
        @ValueSource(ints = {-1, -5, -100})
        @DisplayName("Dias negativos retornan HTTP 400")
        void rechazarDiasNegativos(int dias)
                throws Exception {

            mockMvc.perform(get("/api/prestamos/multa")
                    .param("diasRetraso", String.valueOf(dias)))
                    .andExpect(status().isBadRequest())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.mensaje").isString());

            verifyNoInteractions(prestamoService);
        }

        @Test
        @DisplayName("Parametro ausente retorna HTTP 400")
        void rechazarParametroAusente() throws Exception {

            mockMvc.perform(get("/api/prestamos/multa"))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(prestamoService);
        }

        @Test
        @DisplayName("Parametro no numerico retorna HTTP 400")
        void rechazarParametroNoNumerico() throws Exception {

            mockMvc.perform(get("/api/prestamos/multa")
                    .param("diasRetraso", "abc"))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(prestamoService);
        }
    }
}
