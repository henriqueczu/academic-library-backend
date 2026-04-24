package br.edu.faculdade.biblioteca.application.dto;

import br.edu.faculdade.biblioteca.domain.model.ReservationStatus;

import java.time.Instant;
import java.util.UUID;

public record ReservationResponse(
        UUID id,
        BookResponse book,
        UserResponse user,
        Instant reservedAt,
        Instant expiresAt,
        ReservationStatus status
) {
}
