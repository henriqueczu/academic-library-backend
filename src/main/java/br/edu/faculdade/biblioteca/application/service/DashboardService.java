package br.edu.faculdade.biblioteca.application.service;

import br.edu.faculdade.biblioteca.application.dto.DashboardResponse;
import br.edu.faculdade.biblioteca.domain.model.Book;
import br.edu.faculdade.biblioteca.domain.model.Reservation;
import br.edu.faculdade.biblioteca.domain.model.ReservationStatus;
import br.edu.faculdade.biblioteca.infrastructure.persistence.InMemoryLibraryDatabase;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {
    private final InMemoryLibraryDatabase database;
    private final ReservationService reservationService;

    public DashboardService(InMemoryLibraryDatabase database, ReservationService reservationService) {
        this.database = database;
        this.reservationService = reservationService;
    }

    public DashboardResponse getDashboard() {
        reservationService.expireOverdueReservations();

        long totalTitles = database.findAllBooks().stream()
                .filter(Book::isActive)
                .count();
        long totalCopies = database.findAllBooks().stream()
                .filter(Book::isActive)
                .mapToLong(Book::getTotalCopies)
                .sum();
        long availableCopies = database.findAllBooks().stream()
                .filter(Book::isActive)
                .mapToLong(Book::getAvailableCopies)
                .sum();
        long activeReservations = database.findAllReservations().stream()
                .filter(Reservation::isActive)
                .count();
        long expiredReservations = database.findAllReservations().stream()
                .filter(reservation -> reservation.getStatus() == ReservationStatus.EXPIRED)
                .count();

        return new DashboardResponse(
                totalTitles,
                totalCopies,
                availableCopies,
                activeReservations,
                expiredReservations,
                database.findAllUsers().size()
        );
    }
}
