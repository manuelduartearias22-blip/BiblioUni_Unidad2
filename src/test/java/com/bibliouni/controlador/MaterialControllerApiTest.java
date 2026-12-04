
package com.bibliouni.controlador;

import com.bibliouni.modelo.Material;
import com.bibliouni.servicio.MaterialService;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MaterialController.class)
@DisplayName("Pruebas API REST de materiales")
class MaterialControllerApiTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private MaterialService servicio;

    private Material material;

    @BeforeEach
    void prepararDatos() {
        material = new Material(1L, "Java", true);
    }

    @Nested
    @DisplayName("GET - Consultar materiales")
    class ConsultarMateriales {

        @Test
        @DisplayName("Listar materiales retorna HTTP 200")
        void listarMateriales() throws Exception {

            when(servicio.listar())
                    .thenReturn(List.of(material));

            mockMvc.perform(get("/api/materiales"))
                    .andExpect(status().isOk())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$").isArray())
                    .andExpect(jsonPath("$.length()").value(1))
                    .andExpect(jsonPath("$[0].id").value(1))
                    .andExpect(jsonPath("$[0].titulo").value("Java"))
                    .andExpect(jsonPath("$[0].disponible").value(true));
        }

        @Test
        @DisplayName("Consultar material existente retorna HTTP 200")
        void buscarMaterialExistente() throws Exception {

            when(servicio.buscarPorId(1L))
                    .thenReturn(Optional.of(material));

            mockMvc.perform(get("/api/materiales/1"))
                    .andExpect(status().isOk())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.id").isNumber())
                    .andExpect(jsonPath("$.titulo").isString())
                    .andExpect(jsonPath("$.disponible").isBoolean())
                    .andExpect(jsonPath("$.titulo").value("Java"));
        }

        @Test
        @DisplayName("Consultar material inexistente retorna HTTP 404")
        void buscarMaterialInexistente() throws Exception {

            when(servicio.buscarPorId(999L))
                    .thenReturn(Optional.empty());

            mockMvc.perform(get("/api/materiales/999"))
                    .andExpect(status().isNotFound());
        }
    }

    @Nested
    @DisplayName("POST - Crear materiales")
    class CrearMateriales {

        @Test
        @DisplayName("Crear material valido retorna HTTP 201")
        void crearMaterialValido() throws Exception {

            when(servicio.crearMaterial(any(Material.class)))
                    .thenReturn(material);

            mockMvc.perform(post("/api/materiales")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "id": 1,
                            "titulo": "Java",
                            "disponible": true
                        }
                        """))
                    .andExpect(status().isCreated())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.id").value(1))
                    .andExpect(jsonPath("$.titulo").value("Java"))
                    .andExpect(jsonPath("$.disponible").value(true));
        }

        @Test
        @DisplayName("Crear material duplicado retorna HTTP 409")
        void crearMaterialDuplicado() throws Exception {

            when(servicio.crearMaterial(any(Material.class)))
                    .thenThrow(new IllegalArgumentException(
                            "Identificador duplicado"));

            mockMvc.perform(post("/api/materiales")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "id": 1,
                            "titulo": "Java",
                            "disponible": true
                        }
                        """))
                    .andExpect(status().isConflict());
        }

        @ParameterizedTest
        @ValueSource(strings = {"", " ", "   "})
        @DisplayName("Titulos invalidos retornan HTTP 400")
        void rechazarTitulosInvalidos(String titulo)
                throws Exception {

            String json = """
                {
                    "id": 3,
                    "titulo": "%s",
                    "disponible": true
                }
                """.formatted(titulo);

            mockMvc.perform(post("/api/materiales")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(json))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(servicio);
        }

        @ParameterizedTest
        @ValueSource(longs = {0L, -1L, -100L})
        @DisplayName("Identificadores invalidos retornan HTTP 400")
        void rechazarIdentificadoresInvalidos(long id)
                throws Exception {

            String json = """
                {
                    "id": %d,
                    "titulo": "Java",
                    "disponible": true
                }
                """.formatted(id);

            mockMvc.perform(post("/api/materiales")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(json))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(servicio);
        }
    }

    @Nested
    @DisplayName("PUT - Actualizar materiales")
    class ActualizarMateriales {

        @Test
        @DisplayName("Actualizar material existente retorna HTTP 200")
        void actualizarMaterialExistente() throws Exception {

            Material actualizado =
                    new Material(1L, "Java avanzado", false);

            when(servicio.actualizarMaterial(
                    eq(1L), any(Material.class)))
                    .thenReturn(Optional.of(actualizado));

            mockMvc.perform(put("/api/materiales/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "id": 1,
                            "titulo": "Java avanzado",
                            "disponible": false
                        }
                        """))
                    .andExpect(status().isOk())
                    .andExpect(content().contentTypeCompatibleWith(
                            MediaType.APPLICATION_JSON))
                    .andExpect(jsonPath("$.id").value(1))
                    .andExpect(jsonPath("$.titulo").value("Java avanzado"))
                    .andExpect(jsonPath("$.disponible").value(false));
        }

        @Test
        @DisplayName("Actualizar material inexistente retorna HTTP 404")
        void actualizarMaterialInexistente() throws Exception {

            when(servicio.actualizarMaterial(
                    eq(999L), any(Material.class)))
                    .thenReturn(Optional.empty());

            mockMvc.perform(put("/api/materiales/999")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "id": 999,
                            "titulo": "Java",
                            "disponible": true
                        }
                        """))
                    .andExpect(status().isNotFound());
        }

        @Test
        @DisplayName("Identificadores diferentes retornan HTTP 400")
        void rechazarIdentificadoresDiferentes() throws Exception {

            mockMvc.perform(put("/api/materiales/1")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content("""
                        {
                            "id": 2,
                            "titulo": "Java",
                            "disponible": true
                        }
                        """))
                    .andExpect(status().isBadRequest());

            verifyNoInteractions(servicio);
        }
    }

    @Nested
    @DisplayName("DELETE - Eliminar materiales")
    class EliminarMateriales {

        @Test
        @DisplayName("Eliminar material existente retorna HTTP 204")
        void eliminarMaterialExistente() throws Exception {

            when(servicio.eliminarMaterial(1L))
                    .thenReturn(true);

            mockMvc.perform(delete("/api/materiales/1"))
                    .andExpect(status().isNoContent())
                    .andExpect(content().string(""));

            verify(servicio).eliminarMaterial(1L);
        }

        @Test
        @DisplayName("Eliminar material inexistente retorna HTTP 404")
        void eliminarMaterialInexistente() throws Exception {

            when(servicio.eliminarMaterial(999L))
                    .thenReturn(false);

            mockMvc.perform(delete("/api/materiales/999"))
                    .andExpect(status().isNotFound());
        }
    }
}
