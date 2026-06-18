package com.blackboxai.librarymanagement.web;

import com.blackboxai.librarymanagement.domain.IssueTransaction;
import com.blackboxai.librarymanagement.service.LibraryService;
import com.blackboxai.librarymanagement.web.dto.IssueBookRequest;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final LibraryService libraryService;

    public IssueController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping("/issue")
    public IssueTransaction issue(@Valid @RequestBody IssueBookRequest req) {
        return libraryService.issueBook(req.bookId(), req.memberId(), req.dueDays());
    }

    @PostMapping("/return/{transactionId}")
    public IssueTransaction returnBook(@PathVariable Long transactionId) {
        return libraryService.returnBook(transactionId);
    }

    @GetMapping("/issued")
    public List<IssueTransaction> issuedBooks() {
        return libraryService.viewIssuedBooks();
    }

    @GetMapping("/overdue")
    public List<IssueTransaction> overdueReport(
            @RequestParam(name = "asOf", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate asOf) {
        return libraryService.overdueReport(asOf == null ? LocalDate.now() : asOf);
    }
}
