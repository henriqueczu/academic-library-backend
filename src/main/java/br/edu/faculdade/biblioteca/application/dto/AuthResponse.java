package br.edu.faculdade.biblioteca.application.dto;

public record AuthResponse(String token, UserResponse user) {
}
