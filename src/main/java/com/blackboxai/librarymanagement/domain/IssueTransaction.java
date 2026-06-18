package com.blackboxai.librarymanagement.domain;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.Objects;

@Entity
@Table(name = "issue_transactions", indexes = {
        @Index(name = "idx_issues_member_returned", columnList = "member_id,returned"),
        @Index(name = "idx_issues_due_date", columnList = "dueDate"),
        @Index(name = "idx_issues_book_returned", columnList = "book_id,returned")
})
public class IssueTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false)
    private LocalDate issuedAt;

    @Column(nullable = false)
    private LocalDate dueDate;

    @Column(nullable = false)
    private boolean returned = false;

    private LocalDate returnedAt;

    protected IssueTransaction() {
    }

    public IssueTransaction(Book book, Member member, LocalDate issuedAt, LocalDate dueDate) {
        this.book = book;
        this.member = member;
        this.issuedAt = issuedAt;
        this.dueDate = dueDate;
        this.returned = false;
        this.returnedAt = null;
    }

    public void markReturned(LocalDate returnedAt) {
        if (this.returned)
            return;
        this.returned = true;
        this.returnedAt = returnedAt;
    }

    public Long getId() {
        return id;
    }

    public Book getBook() {
        return book;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getIssuedAt() {
        return issuedAt;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isReturned() {
        return returned;
    }

    public LocalDate getReturnedAt() {
        return returnedAt;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof IssueTransaction that))
            return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
