package br.edu.faculdade.biblioteca.infrastructure.security;

import br.edu.faculdade.biblioteca.application.security.SessionPrincipal;
import br.edu.faculdade.biblioteca.domain.model.UserAccount;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SessionStore {
    private final Map<String, SessionPrincipal> sessions = new ConcurrentHashMap<>();

    public String createSession(UserAccount user) {
        String token = UUID.randomUUID().toString();
        sessions.put(token, new SessionPrincipal(user.getId(), user.getRole(), user.getName(), user.getEmail()));
        return token;
    }

    public Optional<SessionPrincipal> findByAuthorizationHeader(String authorizationHeader) {
        String token = extractToken(authorizationHeader);
        if (!StringUtils.hasText(token)) {
            return Optional.empty();
        }
        return Optional.ofNullable(sessions.get(token));
    }

    private String extractToken(String authorizationHeader) {
        if (!StringUtils.hasText(authorizationHeader)) {
            return "";
        }
        String value = authorizationHeader.trim();
        if (value.regionMatches(true, 0, "Bearer ", 0, 7)) {
            return value.substring(7).trim();
        }
        return value;
    }
}
