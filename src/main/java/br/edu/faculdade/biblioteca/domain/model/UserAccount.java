package br.edu.faculdade.biblioteca.domain.model;

import java.util.UUID;

public class UserAccount {
    private final UUID id;
    private final String name;
    private final String email;
    private final String password;
    private final Role role;
    private final String course;
    private final boolean active;

    public UserAccount(UUID id, String name, String email, String password, Role role, String course, boolean active) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.course = course;
        this.active = active;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Role getRole() {
        return role;
    }

    public String getCourse() {
        return course;
    }

    public boolean isActive() {
        return active;
    }
}
