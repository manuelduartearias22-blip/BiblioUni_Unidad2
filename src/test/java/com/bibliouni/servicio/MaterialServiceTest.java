package com.bibliouni.servicio;
import static org.junit.jupiter.api.Assertions.*;
import com.bibliouni.BiblioUniApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.bibliouni.modelo.Material;
@SpringBootTest(classes = BiblioUniApplication.class)
class MaterialServiceTest {
 @Autowired MaterialService servicio;
 @Test void contextLoads() { assertNotNull(servicio); }
 @Test void materialExistente() { assertTrue(servicio.buscarPorId(1L).isPresent()); }
 @Test void materialInexistente() { assertTrue(servicio.buscarPorId(999L).isEmpty()); }
@Test
void catalogoContieneDosMateriales() {
    assertEquals(2, servicio.listar().size());
}

@Test
void materialConIdCeroNoExiste() {
    assertTrue(servicio.buscarPorId(0L).isEmpty());
}
@Test
void debeContarMaterialesDisponibles() {
    assertEquals(1, servicio.contarDisponibles());
}
@Test
void buscarMaterialDisponible() {
    assertTrue(servicio.buscarDisponiblePorId(1L).isPresent());
    assertTrue(servicio.buscarDisponiblePorId(2L).isEmpty());
}

@Test
void debeCrearMaterialExitosamente() {
    // Arrange: preparar los datos de prueba
    MaterialService servicioPrueba = new MaterialService();
    Material nuevoMaterial = new Material(
        3L,
        "Pruebas de Software",
        true
    );

    // Act: ejecutar la funcionalidad
    Material resultado = servicioPrueba.crearMaterial(nuevoMaterial);

    // Assert: verificar los resultados
    assertNotNull(resultado);
    assertEquals(3L, resultado.id());
    assertEquals("Pruebas de Software", resultado.titulo());
    assertTrue(servicioPrueba.buscarPorId(3L).isPresent());
    assertEquals(3, servicioPrueba.listar().size());
}

    @Test
    void debeRechazarMaterialNulo() {
        MaterialService servicioPrueba = new MaterialService();

        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> servicioPrueba.crearMaterial(null)
        );

        assertEquals(
            "El material no puede ser nulo",
            excepcion.getMessage()
        );
    }

    @Test
    void debeRechazarMaterialConIdDuplicado() {
        MaterialService servicioPrueba = new MaterialService();
        Material duplicado = new Material(1L, "Duplicado", true);

        IllegalArgumentException excepcion = assertThrows(
            IllegalArgumentException.class,
            () -> servicioPrueba.crearMaterial(duplicado)
        );

        assertEquals(
            "Ya existe un material con ese identificador",
            excepcion.getMessage()
        );

        assertEquals(2, servicioPrueba.listar().size());
    }

    @Test
    void debeActualizarMaterialExistente() {
        MaterialService servicioPrueba = new MaterialService();

        Material nuevosDatos = new Material(
            2L, "Ingenieria de Software Actualizada", true
        );

        var resultado = servicioPrueba.actualizarMaterial(
            2L, nuevosDatos
        );

        assertTrue(resultado.isPresent());
        assertEquals(2L, resultado.get().id());
        assertEquals(
            "Ingenieria de Software Actualizada",
            resultado.get().titulo()
        );
        assertTrue(resultado.get().disponible());
        assertEquals(
            resultado,
            servicioPrueba.buscarPorId(2L)
        );
        assertEquals(2, servicioPrueba.listar().size());
    }

    @Test
    void debeRetornarVacioAlActualizarMaterialInexistente() {
        MaterialService servicioPrueba = new MaterialService();

        Material nuevosDatos = new Material(
            999L, "Material inexistente", true
        );

        var resultado = servicioPrueba.actualizarMaterial(
            999L, nuevosDatos
        );

        assertTrue(resultado.isEmpty());
        assertEquals(2, servicioPrueba.listar().size());
    }

    @Test
    void debeEliminarMaterialExistente() {
        MaterialService servicioPrueba = new MaterialService();

        boolean resultado = servicioPrueba.eliminarMaterial(1L);

        assertTrue(resultado);
        assertTrue(servicioPrueba.buscarPorId(1L).isEmpty());
        assertEquals(1, servicioPrueba.listar().size());
    }

    @Test
    void noDebeEliminarMaterialInexistente() {
        MaterialService servicioPrueba = new MaterialService();

        boolean resultado = servicioPrueba.eliminarMaterial(999L);

        assertFalse(resultado);
        assertEquals(2, servicioPrueba.listar().size());
    }

}
