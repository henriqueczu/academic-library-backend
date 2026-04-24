package br.edu.faculdade.biblioteca.application.dto;

import br.edu.faculdade.biblioteca.domain.model.BookStatus;

import java.util.UUID;

public record BookResponse(
        UUID id,
        String title,
        String author,
        String isbn,
        String category,
        int totalCopies,
        int availableCopies,
        String shelfLocation,
        String description,
        BookStatus status
) {
}
