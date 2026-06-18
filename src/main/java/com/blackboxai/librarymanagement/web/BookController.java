package com.blackboxai.librarymanagement.web;

import com.blackboxai.librarymanagement.domain.Book;
import com.blackboxai.librarymanagement.service.LibraryService;
import com.blackboxai.librarymanagement.web.dto.AddBookRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final LibraryService libraryService;

    public BookController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping
    public Book addBook(@Valid @RequestBody AddBookRequest req) {
        return libraryService.addBook(req.title(), req.author(), req.isbn(), req.copies());
    }

    @GetMapping("/search")
    public List<Book> search(@RequestParam(name = "q", required = false) String q) {
        return libraryService.searchBooks(q);
    }
}
