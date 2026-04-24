package br.edu.faculdade.biblioteca.application.service;

import br.edu.faculdade.biblioteca.api.exception.ApiException;
import br.edu.faculdade.biblioteca.application.dto.ReservationRequest;
import br.edu.faculdade.biblioteca.application.dto.ReservationResponse;
import br.edu.faculdade.biblioteca.application.mapper.LibraryMapper;
import br.edu.faculdade.biblioteca.application.security.SessionPrincipal;
import br.edu.faculdade.biblioteca.domain.model.Book;
import br.edu.faculdade.biblioteca.domain.model.Reservation;
import br.edu.faculdade.biblioteca.domain.model.ReservationStatus;
import br.edu.faculdade.biblioteca.domain.model.UserAccount;
import br.edu.faculdade.biblioteca.infrastructure.persistence.InMemoryLibraryDatabase;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@Service
public class ReservationService {
    private final InMemoryLibraryDatabase database;
    private final BookService bookService;

    public ReservationService(InMemoryLibraryDatabase database, BookService bookService) {
        this.database = database;
        this.bookService = bookService;
    }

    public synchronized ReservationResponse reserveBook(SessionPrincipal principal, ReservationRequest request) {
        expireOverdueReservations();
        UserAccount user = getUser(principal.userId());
        Book book = bookService.getActiveBook(request.bookId());

        boolean alreadyReserved = database.findAllReservations().stream()
                .anyMatch(reservation -> reservation.isActive()
                        && reservation.getUserId().equals(user.getId())
                        && reservation.getBookId().equals(book.getId()));

        if (alreadyReserved) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Voce ja possui uma reserva ativa para este livro.");
        }
        if (!book.hasAvailableCopy()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Livro sem exemplares disponiveis.");
        }

        book.reserveCopy();
        Instant now = Instant.now();
        Reservation reservation = new Reservation(
                UUID.randomUUID(),
                book.getId(),
                user.getId(),
                now,
                now.plus(3, ChronoUnit.DAYS),
                ReservationStatus.ACTIVE
        );
        database.saveReservation(reservation);
        return toResponse(reservation);
    }

    public List<ReservationResponse> findMyReservations(SessionPrincipal principal) {
        expireOverdueReservations();
        return database.findAllReservations().stream()
                .filter(reservation -> reservation.getUserId().equals(principal.userId()))
                .sorted(Comparator.comparing(Reservation::getReservedAt).reversed())
                .map(this::toResponse)
                .toList();
    }

    public List<ReservationResponse> findAllReservations() {
        expireOverdueReservations();
        return database.findAllReservations().stream()
                .sorted(Comparator.comparing(Reservation::getReservedAt).reversed())
                .map(this::toResponse)
                .toList();
    }

    public synchronized ReservationResponse cancelReservation(UUID reservationId, SessionPrincipal principal) {
        expireOverdueReservations();
        Reservation reservation = database.findReservationById(reservationId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Reserva nao encontrada."));

        if (!principal.isAdmin() && !reservation.getUserId().equals(principal.userId())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Voce nao pode alterar esta reserva.");
        }
        if (!reservation.isActive()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Apenas reservas ativas podem ser canceladas.");
        }

        reservation.cancel();
        bookService.getBook(reservation.getBookId()).releaseCopy();
        return toResponse(reservation);
    }

    public synchronized void expireOverdueReservations() {
        Instant now = Instant.now();
        database.findAllReservations().stream()
                .filter(reservation -> reservation.isExpired(now))
                .forEach(reservation -> {
                    reservation.expire();
                    bookService.getBook(reservation.getBookId()).releaseCopy();
                });
    }

    private ReservationResponse toResponse(Reservation reservation) {
        Book book = bookService.getBook(reservation.getBookId());
        UserAccount user = getUser(reservation.getUserId());
        return LibraryMapper.toReservationResponse(reservation, book, user);
    }

    private UserAccount getUser(UUID userId) {
        return database.findUserById(userId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Usuario nao encontrado."));
    }
}
