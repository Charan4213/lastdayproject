package com.blackboxai.librarymanagement.service;

import com.blackboxai.librarymanagement.domain.Book;
import com.blackboxai.librarymanagement.domain.IssueTransaction;
import com.blackboxai.librarymanagement.domain.Member;
import com.blackboxai.librarymanagement.repo.BookRepository;
import com.blackboxai.librarymanagement.repo.IssueTransactionRepository;
import com.blackboxai.librarymanagement.repo.MemberRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LibraryService {

    private final BookRepository bookRepository;
    private final MemberRepository memberRepository;
    private final IssueTransactionRepository issueTransactionRepository;

    public LibraryService(BookRepository bookRepository,
            MemberRepository memberRepository,
            IssueTransactionRepository issueTransactionRepository) {
        this.bookRepository = bookRepository;
        this.memberRepository = memberRepository;
        this.issueTransactionRepository = issueTransactionRepository;
    }

    @Transactional
    public Book addBook(String title, String author, String isbn, int copies) {
        return bookRepository.findByIsbn(isbn)
                .map(b -> {
                    b.addCopies(copies);
                    return bookRepository.save(b);
                })
                .orElseGet(() -> bookRepository.save(new Book(title, author, isbn, copies)));
    }

    @Transactional
    public Member registerMember(String name, String email, String phone) {
        return memberRepository.findByEmail(email)
                .map(m -> {
                    // keep it simple: update phone/name if re-register
                    // (name is not unique; email is)
                    // Since Member has no setters, we would rather re-use by returning existing.
                    return m;
                })
                .orElseGet(() -> memberRepository.save(new Member(name, email, phone)));
    }

    @Transactional
    public IssueTransaction issueBook(Long bookId, Long memberId, int dueDays) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + bookId));
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("Member not found: " + memberId));

        // optional business rule: allow multiple active issues for same book+member
        // by not blocking; just issue.
        book.issueOne();
        IssueTransaction tx = new IssueTransaction(book, member, LocalDate.now(), LocalDate.now().plusDays(dueDays));
        return issueTransactionRepository.save(tx);
    }

    @Transactional
    public IssueTransaction returnBook(Long transactionId) {
        IssueTransaction tx = issueTransactionRepository.findById(transactionId)
                .orElseThrow(() -> new IllegalArgumentException("Issue transaction not found: " + transactionId));

        if (!tx.isReturned()) {
            tx.markReturned(LocalDate.now());
            tx.getBook().returnOne();
        }
        return issueTransactionRepository.save(tx);
    }

    @Transactional(readOnly = true)
    public List<Book> searchBooks(String q) {
        return bookRepository.search((q == null || q.isBlank()) ? null : q);
    }

    @Transactional(readOnly = true)
    public List<IssueTransaction> viewIssuedBooks() {
        return issueTransactionRepository.findAllIssuedBooks();
    }

    @Transactional(readOnly = true)
    public List<IssueTransaction> overdueReport(LocalDate asOf) {
        return issueTransactionRepository.findOverdue(asOf);
    }
}
