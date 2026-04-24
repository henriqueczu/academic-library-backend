package br.edu.faculdade.biblioteca.application.dto;

import br.edu.faculdade.biblioteca.domain.model.Role;

import java.util.UUID;

public record UserResponse(UUID id, String name, String email, Role role, String course) {
}
