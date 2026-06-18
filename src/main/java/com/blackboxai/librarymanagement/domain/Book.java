package com.blackboxai.librarymanagement.domain;

import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(
    name = "books",
    indexes = {
        @Index(name = "idx_books_title", columnList = "title"),
        @Index(name = "idx_books_author", columnList = "author"),
        @Index(name = "idx_books_isbn", columnList = "isbn")
    }
)
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Column(nullable = false, length = 200)
    private String author;

    @Column(nullable = false, length = 13, unique = true)
    private String isbn;

    @Column(nullable = false)
    private Integer totalCopies;

    @Column(nullable = false)
    private Integer availableCopies;

    protected Book() {
    }

    public Book(String title, String author, String isbn, Integer totalCopies) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public void addCopies(int copies) {
        if (copies <= 0) return;
        this.totalCopies += copies;
        this.availableCopies += copies;
    }

    public void issueOne() {
        if (availableCopies <= 0) {
            throw new IllegalStateException("No available copies for book: " + isbn);
        }
        availableCopies -= 1;
    }

    public void returnOne() {
        if (availableCopies >= totalCopies) {
            // defensive: shouldn't happen unless data is inconsistent
            return;
        }
        availableCopies += 1;
    }

    public Long getId() {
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

    public Integer getTotalCopies() {
        return totalCopies;
    }

    public Integer getAvailableCopies() {
        return availableCopies;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}

