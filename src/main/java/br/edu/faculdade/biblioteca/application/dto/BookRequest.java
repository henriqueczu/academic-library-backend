package br.edu.faculdade.biblioteca.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

public record BookRequest(
        @NotBlank(message = "Titulo e obrigatorio.")
        String title,

        @NotBlank(message = "Autor e obrigatorio.")
        String author,

        @NotBlank(message = "ISBN e obrigatorio.")
        String isbn,

        @NotBlank(message = "Categoria e obrigatoria.")
        String category,

        @NotNull(message = "Total de copias e obrigatorio.")
        @Positive(message = "Total de copias deve ser maior que zero.")
        Integer totalCopies,

        @PositiveOrZero(message = "Copias disponiveis nao pode ser negativo.")
        Integer availableCopies,

        @NotBlank(message = "Localizacao e obrigatoria.")
        String shelfLocation,

        String description
) {
}
