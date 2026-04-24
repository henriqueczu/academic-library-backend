package br.edu.faculdade.biblioteca.application.dto;

public record DashboardResponse(
        long totalTitles,
        long totalCopies,
        long availableCopies,
        long activeReservations,
        long expiredReservations,
        long registeredUsers
) {
}
