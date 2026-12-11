package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record GameCreateRequest(
        @NotBlank(message = "El titulo es obligatorio")
        @Size(min = 5, max = 100, message = "Tiene que tener una longitud minima de 5 y maximo de 10")
        String title,
        @NotBlank(message = "El genero es obligatorio")
        @Size(min = 5, max = 100, message = "Tiene que tener una longitud minima de 5 y maximo de 10")
        String genre
) {
}
