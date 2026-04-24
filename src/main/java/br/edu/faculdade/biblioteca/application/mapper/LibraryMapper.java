package br.edu.faculdade.biblioteca.application.mapper;

import br.edu.faculdade.biblioteca.application.dto.BookResponse;
import br.edu.faculdade.biblioteca.application.dto.ReservationResponse;
import br.edu.faculdade.biblioteca.application.dto.UserResponse;
import br.edu.faculdade.biblioteca.domain.model.Book;
import br.edu.faculdade.biblioteca.domain.model.Reservation;
import br.edu.faculdade.biblioteca.domain.model.UserAccount;

public final class LibraryMapper {
    private LibraryMapper() {
    }

    public static UserResponse toUserResponse(UserAccount user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getCourse());
    }

    public static BookResponse toBookResponse(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getIsbn(),
                book.getCategory(),
                book.getTotalCopies(),
                book.getAvailableCopies(),
                book.getShelfLocation(),
                book.getDescription(),
                book.getStatus()
        );
    }

    public static ReservationResponse toReservationResponse(Reservation reservation, Book book, UserAccount user) {
        return new ReservationResponse(
                reservation.getId(),
                toBookResponse(book),
                toUserResponse(user),
                reservation.getReservedAt(),
                reservation.getExpiresAt(),
                reservation.getStatus()
        );
    }
}
