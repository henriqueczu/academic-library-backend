package br.edu.faculdade.biblioteca.application.service;

import br.edu.faculdade.biblioteca.api.exception.ApiException;
import br.edu.faculdade.biblioteca.application.dto.BookRequest;
import br.edu.faculdade.biblioteca.application.dto.BookResponse;
import br.edu.faculdade.biblioteca.application.mapper.LibraryMapper;
import br.edu.faculdade.biblioteca.domain.model.Book;
import br.edu.faculdade.biblioteca.domain.model.BookStatus;
import br.edu.faculdade.biblioteca.infrastructure.persistence.InMemoryLibraryDatabase;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

@Service
public class BookService {
    private final InMemoryLibraryDatabase database;

    public BookService(InMemoryLibraryDatabase database) {
        this.database = database;
    }

    public List<BookResponse> findBooks(String query, String category, boolean onlyAvailable) {
        String normalizedQuery = normalize(query);
        String normalizedCategory = normalize(category);

        return database.findAllBooks().stream()
                .filter(Book::isActive)
                .filter(book -> !onlyAvailable || book.getAvailableCopies() > 0)
                .filter(book -> !StringUtils.hasText(normalizedCategory)
                        || normalize(book.getCategory()).equals(normalizedCategory))
                .filter(book -> !StringUtils.hasText(normalizedQuery) || matchesQuery(book, normalizedQuery))
                .sorted(Comparator.comparing(Book::getTitle, String.CASE_INSENSITIVE_ORDER))
                .map(LibraryMapper::toBookResponse)
                .toList();
    }

    public BookResponse findById(UUID id) {
        Book book = getActiveBook(id);
        return LibraryMapper.toBookResponse(book);
    }

    public List<String> findCategories() {
        return database.findAllBooks().stream()
                .filter(Book::isActive)
                .map(Book::getCategory)
                .distinct()
                .sorted(String.CASE_INSENSITIVE_ORDER)
                .toList();
    }

    public Book getActiveBook(UUID id) {
        return database.findBookById(id)
                .filter(Book::isActive)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Livro nao encontrado."));
    }

    public Book getBook(UUID id) {
        return database.findBookById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Livro nao encontrado."));
    }

    public BookResponse createBook(BookRequest request) {
        int availableCopies = resolveAvailableCopies(request.totalCopies(), request.availableCopies());
        Book book = new Book(
                UUID.randomUUID(),
                request.title().trim(),
                request.author().trim(),
                request.isbn().trim(),
                request.category().trim(),
                request.totalCopies(),
                availableCopies,
                request.shelfLocation().trim(),
                sanitizeDescription(request.description()),
                BookStatus.ACTIVE
        );
        database.saveBook(book);
        return LibraryMapper.toBookResponse(book);
    }

    public BookResponse updateBook(UUID id, BookRequest request) {
        Book book = getBook(id);
        int availableCopies = resolveAvailableCopies(request.totalCopies(), request.availableCopies());
        book.update(
                request.title().trim(),
                request.author().trim(),
                request.isbn().trim(),
                request.category().trim(),
                request.totalCopies(),
                availableCopies,
                request.shelfLocation().trim(),
                sanitizeDescription(request.description())
        );
        return LibraryMapper.toBookResponse(book);
    }

    public void deactivateBook(UUID id) {
        getBook(id).deactivate();
    }

    private boolean matchesQuery(Book book, String query) {
        return normalize(book.getTitle()).contains(query)
                || normalize(book.getAuthor()).contains(query)
                || normalize(book.getIsbn()).contains(query)
                || normalize(book.getCategory()).contains(query);
    }

    private int resolveAvailableCopies(int totalCopies, Integer availableCopies) {
        int resolved = availableCopies == null ? totalCopies : availableCopies;
        if (resolved > totalCopies) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Copias disponiveis nao pode exceder o total.");
        }
        return resolved;
    }

    private String sanitizeDescription(String description) {
        return description == null ? "" : description.trim();
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }
}
