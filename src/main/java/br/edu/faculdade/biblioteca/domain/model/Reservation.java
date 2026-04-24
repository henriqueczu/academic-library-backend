package br.edu.faculdade.biblioteca.domain.model;

import java.time.Instant;
import java.util.UUID;

public class Reservation {
    private final UUID id;
    private final UUID bookId;
    private final UUID userId;
    private final Instant reservedAt;
    private final Instant expiresAt;
    private ReservationStatus status;

    public Reservation(UUID id, UUID bookId, UUID userId, Instant reservedAt, Instant expiresAt, ReservationStatus status) {
        this.id = id;
        this.bookId = bookId;
        this.userId = userId;
        this.reservedAt = reservedAt;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public UUID getBookId() {
        return bookId;
    }

    public UUID getUserId() {
        return userId;
    }

    public Instant getReservedAt() {
        return reservedAt;
    }

    public Instant getExpiresAt() {
        return expiresAt;
    }

    public ReservationStatus getStatus() {
        return status;
    }

    public boolean isActive() {
        return status == ReservationStatus.ACTIVE;
    }

    public boolean isExpired(Instant now) {
        return isActive() && expiresAt.isBefore(now);
    }

    public void cancel() {
        this.status = ReservationStatus.CANCELLED;
    }

    public void expire() {
        this.status = ReservationStatus.EXPIRED;
    }

    public void collect() {
        this.status = ReservationStatus.COLLECTED;
    }
}
