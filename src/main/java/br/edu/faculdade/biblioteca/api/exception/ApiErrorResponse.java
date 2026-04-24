package br.edu.faculdade.biblioteca.api.exception;

import java.time.Instant;
import java.util.List;

public record ApiErrorResponse(
        Instant timestamp,
        int status,
        String message,
        String path,
        List<FieldErrorResponse> errors
) {
}
