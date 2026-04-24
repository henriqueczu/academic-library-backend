package br.edu.faculdade.biblioteca.application.security;

import br.edu.faculdade.biblioteca.domain.model.Role;

import java.util.UUID;

public record SessionPrincipal(UUID userId, Role role, String name, String email) {
    public boolean isAdmin() {
        return role == Role.ADMIN;
    }
}
