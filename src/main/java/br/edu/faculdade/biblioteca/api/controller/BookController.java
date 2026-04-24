package br.edu.faculdade.biblioteca.api.controller;

import br.edu.faculdade.biblioteca.application.dto.BookResponse;
import br.edu.faculdade.biblioteca.application.service.BookService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<BookResponse> findBooks(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "false") boolean onlyAvailable
    ) {
        return bookService.findBooks(query, category, onlyAvailable);
    }

    @GetMapping("/{id}")
    public BookResponse findById(@PathVariable UUID id) {
        return bookService.findById(id);
    }

    @GetMapping("/categories")
    public List<String> findCategories() {
        return bookService.findCategories();
    }
}
