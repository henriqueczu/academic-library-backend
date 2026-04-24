package br.edu.faculdade.biblioteca.application.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @Email(message = "E-mail invalido.")
        @NotBlank(message = "E-mail e obrigatorio.")
        String email,

        @NotBlank(message = "Senha e obrigatoria.")
        String password
) {
}
