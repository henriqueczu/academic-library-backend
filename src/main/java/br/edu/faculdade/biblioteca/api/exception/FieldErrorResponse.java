package br.edu.faculdade.biblioteca.api.exception;

public record FieldErrorResponse(String field, String message) {
}
