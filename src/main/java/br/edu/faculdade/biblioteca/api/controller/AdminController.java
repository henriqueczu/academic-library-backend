package br.edu.faculdade.biblioteca.api.controller;

import br.edu.faculdade.biblioteca.application.dto.BookRequest;
import br.edu.faculdade.biblioteca.application.dto.BookResponse;
import br.edu.faculdade.biblioteca.application.dto.DashboardResponse;
import br.edu.faculdade.biblioteca.application.dto.ReservationResponse;
import br.edu.faculdade.biblioteca.application.dto.UserResponse;
import br.edu.faculdade.biblioteca.application.mapper.LibraryMapper;
import br.edu.faculdade.biblioteca.application.service.AuthService;
import br.edu.faculdade.biblioteca.application.service.BookService;
import br.edu.faculdade.biblioteca.application.service.DashboardService;
import br.edu.faculdade.biblioteca.application.service.ReservationService;
import br.edu.faculdade.biblioteca.infrastructure.persistence.InMemoryLibraryDatabase;
import jakarta.validation.Valid;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Comparator;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    private final AuthService authService;
    private final DashboardService dashboardService;
    private final ReservationService reservationService;
    private final BookService bookService;
    private final InMemoryLibraryDatabase database;

    public AdminController(
            AuthService authService,
            DashboardService dashboardService,
            ReservationService reservationService,
            BookService bookService,
            InMemoryLibraryDatabase database
    ) {
        this.authService = authService;
        this.dashboardService = dashboardService;
        this.reservationService = reservationService;
        this.bookService = bookService;
        this.database = database;
    }

    @GetMapping("/dashboard")
    public DashboardResponse dashboard(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {
        authService.requireAdmin(authorizationHeader);
        return dashboardService.getDashboard();
    }

    @GetMapping("/users")
    public List<UserResponse> users(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {
        authService.requireAdmin(authorizationHeader);
        return database.findAllUsers().stream()
                .sorted(Comparator.comparing(user -> user.getName().toLowerCase()))
                .map(LibraryMapper::toUserResponse)
                .toList();
    }

    @GetMapping("/reservations")
    public List<ReservationResponse> reservations(@RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader) {
        authService.requireAdmin(authorizationHeader);
        return reservationService.findAllReservations();
    }

    @PostMapping("/books")
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse createBook(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader,
            @Valid @RequestBody BookRequest request
    ) {
        authService.requireAdmin(authorizationHeader);
        return bookService.createBook(request);
    }

    @PutMapping("/books/{id}")
    public BookResponse updateBook(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader,
            @PathVariable UUID id,
            @Valid @RequestBody BookRequest request
    ) {
        authService.requireAdmin(authorizationHeader);
        return bookService.updateBook(id, request);
    }

    @DeleteMapping("/books/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBook(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String authorizationHeader,
            @PathVariable UUID id
    ) {
        authService.requireAdmin(authorizationHeader);
        bookService.deactivateBook(id);
    }
}
