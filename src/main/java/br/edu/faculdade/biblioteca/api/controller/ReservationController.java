package br.edu.faculdade.biblioteca.api.controller;

import br.edu.faculdade.biblioteca.application.dto.ReservationRequest;
import br.edu.faculdade.biblioteca.application.dto.ReservationResponse;
import br.edu.faculdade.biblioteca.application.security.SessionPrincipal;
import br.edu.faculdade.biblioteca.application.service.AuthService;
import br.edu.faculdade.biblioteca.application.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {
    private final AuthService authService;
    private final ReservationService reservationService;

    public ReservationController(AuthService authService, ReservationService reservationService) {
        this.authService = authService;
        this.reservationService = reservationService;
    }

    @GetMapping("/my")
    public List<ReservationResponse> findMyReservations(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader
    ) {
        SessionPrincipal principal = authService.requireUser(authorizationHeader);
        return reservationService.findMyReservations(principal);
    }

    @PostMapping
    public ReservationResponse reserveBook(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader,
            @Valid @RequestBody ReservationRequest request
    ) {
        SessionPrincipal principal = authService.requireUser(authorizationHeader);
        return reservationService.reserveBook(principal, request);
    }

    @PatchMapping("/{id}/cancel")
    public ReservationResponse cancelReservation(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader,
            @PathVariable UUID id
    ) {
        SessionPrincipal principal = authService.requireUser(authorizationHeader);
        return reservationService.cancelReservation(id, principal);
    }
}
