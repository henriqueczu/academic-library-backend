package br.edu.faculdade.biblioteca.domain.model;

import java.util.UUID;

public class Book {
    private final UUID id;
    private String title;
    private String author;
    private String isbn;
    private String category;
    private int totalCopies;
    private int availableCopies;
    private String shelfLocation;
    private String description;
    private BookStatus status;

    public Book(
            UUID id,
            String title,
            String author,
            String isbn,
            String category,
            int totalCopies,
            int availableCopies,
            String shelfLocation,
            String description,
            BookStatus status
    ) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.shelfLocation = shelfLocation;
        this.description = description;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getCategory() {
        return category;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public String getShelfLocation() {
        return shelfLocation;
    }

    public String getDescription() {
        return description;
    }

    public BookStatus getStatus() {
        return status;
    }

    public boolean isActive() {
        return status == BookStatus.ACTIVE;
    }

    public boolean hasAvailableCopy() {
        return availableCopies > 0 && isActive();
    }

    public void reserveCopy() {
        if (!hasAvailableCopy()) {
            throw new IllegalStateException("Livro sem exemplares disponiveis.");
        }
        availableCopies--;
    }

    public void releaseCopy() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        }
    }

    public void update(
            String title,
            String author,
            String isbn,
            String category,
            int totalCopies,
            int availableCopies,
            String shelfLocation,
            String description
    ) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.category = category;
        this.totalCopies = totalCopies;
        this.availableCopies = availableCopies;
        this.shelfLocation = shelfLocation;
        this.description = description;
        this.status = BookStatus.ACTIVE;
    }

    public void deactivate() {
        this.status = BookStatus.INACTIVE;
    }
}
