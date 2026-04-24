package br.edu.faculdade.biblioteca.application.dto;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ReservationRequest(
        @NotNull(message = "Livro e obrigatorio.")
        UUID bookId
) {
}
