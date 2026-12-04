
package com.bibliouni.modelo;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record Material(

    @NotNull(message = "El identificador es obligatorio")
    @Positive(message = "El identificador debe ser positivo")
    Long id,

    @NotBlank(message = "El titulo es obligatorio")
    @Size(max = 200, message = "El titulo no puede superar 200 caracteres")
    String titulo,

    boolean disponible

) {}
