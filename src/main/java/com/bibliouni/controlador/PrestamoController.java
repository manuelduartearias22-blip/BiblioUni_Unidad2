
package com.bibliouni.controlador;

import com.bibliouni.servicio.PrestamoService;
import com.bibliouni.servicio.MaterialService;
import com.bibliouni.modelo.Material;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;
    private final MaterialService materialService;

    public PrestamoController(
            PrestamoService prestamoService,
            MaterialService materialService) {

        this.prestamoService = prestamoService;
        this.materialService = materialService;
    }

    // Modelo de solicitud de prestamo
    public record SolicitudPrestamo(

        @NotNull(message = "El materialId es obligatorio")
        @Positive(message = "El materialId debe ser positivo")
        Long materialId

    ) {}

    // POST: procesar solicitud de prestamo
    @PostMapping
    public ResponseEntity<?> prestar(
            @Valid @RequestBody SolicitudPrestamo solicitud) {

        Optional<Material> material =
                materialService.buscarPorId(solicitud.materialId());

        if (material.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of(
                        "mensaje", "Material no encontrado"
                    ));
        }

        if (!prestamoService.prestar(solicitud.materialId())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of(
                        "mensaje", "Material no disponible"
                    ));
        }

        return ResponseEntity.ok(
                Map.of(
                    "aprobado", true,
                    "mensaje", "Solicitud de prestamo aprobada",
                    "material", material.get()
                )
        );
    }

    // GET: calcular multa por dias de retraso
    @GetMapping("/multa")
    public ResponseEntity<?> calcularMulta(
            @RequestParam int diasRetraso) {

        if (diasRetraso < 0) {
            return ResponseEntity.badRequest()
                    .body(Map.of(
                        "mensaje", "Los dias de retraso no pueden ser negativos"
                    ));
        }

        long multa = prestamoService.calcularMulta(diasRetraso);

        return ResponseEntity.ok(
                Map.of(
                    "diasRetraso", diasRetraso,
                    "multa", multa,
                    "moneda", "COP"
                )
        );
    }
}
