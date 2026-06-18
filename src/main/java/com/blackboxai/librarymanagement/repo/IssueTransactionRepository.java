package com.blackboxai.librarymanagement.repo;

import com.blackboxai.librarymanagement.domain.IssueTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IssueTransactionRepository extends JpaRepository<IssueTransaction, Long> {

    @Query("""
                select it from IssueTransaction it
                where it.returned = false
                order by it.dueDate
            """)
    List<IssueTransaction> findAllIssuedBooks();

    @Query("""
                select it from IssueTransaction it
                where it.returned = false
                  and it.dueDate < :asOf
                order by it.dueDate
            """)
    List<IssueTransaction> findOverdue(@Param("asOf") LocalDate asOf);

    @Query("""
                select it from IssueTransaction it
                where it.book.id = :bookId and it.member.id = :memberId and it.returned = false
                order by it.issuedAt desc
            """)
    List<IssueTransaction> findActiveForBookAndMember(
            @Param("bookId") Long bookId,
            @Param("memberId") Long memberId);
}
