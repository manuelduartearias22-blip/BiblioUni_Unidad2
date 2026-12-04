
package com.bibliouni.controlador;

import com.bibliouni.modelo.Material;
import com.bibliouni.servicio.MaterialService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/materiales")
public class MaterialController {

    private final MaterialService servicio;

    public MaterialController(MaterialService servicio) {
        this.servicio = servicio;
    }

    // GET: listar todos los materiales
    @GetMapping
    public List<Material> listar() {
        return servicio.listar();
    }

    // GET: buscar material por identificador
    @GetMapping("/{id}")
    public ResponseEntity<Material> buscar(
            @PathVariable Long id) {

        return servicio.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                    ResponseEntity.notFound().build());
    }

    // POST: crear un nuevo material
    @PostMapping
    public ResponseEntity<Material> crear(
            @Valid @RequestBody Material material) {

        try {
            Material creado = servicio.crearMaterial(material);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(creado);

        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .build();
        }
    }

    // PUT: actualizar un material existente
    @PutMapping("/{id}")
    public ResponseEntity<Material> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Material material) {

        if (!id.equals(material.id())) {
            return ResponseEntity.badRequest().build();
        }

        return servicio.actualizarMaterial(id, material)
                .map(ResponseEntity::ok)
                .orElseGet(() ->
                    ResponseEntity.notFound().build());
    }

    // DELETE: eliminar un material
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable Long id) {

        if (servicio.eliminarMaterial(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
