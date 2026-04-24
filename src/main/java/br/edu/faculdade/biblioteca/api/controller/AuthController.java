package br.edu.faculdade.biblioteca.api.controller;

import br.edu.faculdade.biblioteca.application.dto.AuthResponse;
import br.edu.faculdade.biblioteca.application.dto.LoginRequest;
import br.edu.faculdade.biblioteca.application.dto.UserResponse;
import br.edu.faculdade.biblioteca.application.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @GetMapping("/me")
    public UserResponse me(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {
        return authService.me(authorizationHeader);
    }
}
