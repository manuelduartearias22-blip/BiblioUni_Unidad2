
package com.bibliouni.servicio;

import com.bibliouni.modelo.Material;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class MaterialService {

    private final List<Material> catalogo = new ArrayList<>(
        List.of(
            new Material(1L, "Introducción a Java", true),
            new Material(2L, "Ingeniería de Software", false)
        )
    );

    // Listar todos los materiales
    public List<Material> listar() {
        return List.copyOf(catalogo);
    }

    // Buscar un material por identificador
    public Optional<Material> buscarPorId(Long id) {
        return catalogo.stream()
                .filter(m -> m.id().equals(id))
                .findFirst();
    }

    // Crear un material
    public Material crearMaterial(Material material) {
        if (material == null) {
            throw new IllegalArgumentException(
                "El material no puede ser nulo"
            );
        }

        if (buscarPorId(material.id()).isPresent()) {
            throw new IllegalArgumentException(
                "Ya existe un material con ese identificador"
            );
        }

        catalogo.add(material);
        return material;
    }

    // Actualizar un material existente
    public Optional<Material> actualizarMaterial(
            Long id, Material material) {

        for (int i = 0; i < catalogo.size(); i++) {

            if (catalogo.get(i).id().equals(id)) {

                Material actualizado = new Material(
                    id,
                    material.titulo(),
                    material.disponible()
                );

                catalogo.set(i, actualizado);

                return Optional.of(actualizado);
            }
        }

        return Optional.empty();
    }

    // Eliminar un material por identificador
    public boolean eliminarMaterial(Long id) {
        return catalogo.removeIf(
            material -> material.id().equals(id)
        );
    }

    // Contar materiales disponibles
    public long contarDisponibles() {
        return listar().stream()
                .filter(Material::disponible)
                .count();
    }

    // Buscar un material disponible
    public Optional<Material> buscarDisponiblePorId(Long id) {
        Optional<Material> materialEncontrado = buscarPorId(id);
        return materialEncontrado.filter(Material::disponible);
    }
}
