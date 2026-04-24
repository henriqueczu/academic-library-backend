package br.edu.faculdade.biblioteca.application.service;

import br.edu.faculdade.biblioteca.api.exception.ApiException;
import br.edu.faculdade.biblioteca.application.dto.AuthResponse;
import br.edu.faculdade.biblioteca.application.dto.LoginRequest;
import br.edu.faculdade.biblioteca.application.dto.UserResponse;
import br.edu.faculdade.biblioteca.application.mapper.LibraryMapper;
import br.edu.faculdade.biblioteca.application.security.SessionPrincipal;
import br.edu.faculdade.biblioteca.domain.model.UserAccount;
import br.edu.faculdade.biblioteca.infrastructure.persistence.InMemoryLibraryDatabase;
import br.edu.faculdade.biblioteca.infrastructure.security.SessionStore;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final InMemoryLibraryDatabase database;
    private final SessionStore sessionStore;

    public AuthService(InMemoryLibraryDatabase database, SessionStore sessionStore) {
        this.database = database;
        this.sessionStore = sessionStore;
    }

    public AuthResponse login(LoginRequest request) {
        UserAccount user = database.findUserByEmail(request.email().trim())
                .filter(UserAccount::isActive)
                .filter(candidate -> candidate.getPassword().equals(request.password()))
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "E-mail ou senha invalidos."));

        return new AuthResponse(sessionStore.createSession(user), LibraryMapper.toUserResponse(user));
    }

    public UserResponse me(String authorizationHeader) {
        SessionPrincipal principal = requireUser(authorizationHeader);
        UserAccount user = database.findUserById(principal.userId())
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Sessao invalida."));
        return LibraryMapper.toUserResponse(user);
    }

    public SessionPrincipal requireUser(String authorizationHeader) {
        return sessionStore.findByAuthorizationHeader(authorizationHeader)
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "Login obrigatorio."));
    }

    public SessionPrincipal requireAdmin(String authorizationHeader) {
        SessionPrincipal principal = requireUser(authorizationHeader);
        if (!principal.isAdmin()) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Acesso restrito a administradores.");
        }
        return principal;
    }
}
