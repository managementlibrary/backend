package com.app.repository;

import com.app.entity.Book;
import com.app.payload.dto.BookDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    // book -java programing
    //
    @Query("""
            SELECT b FROM Book b
            WHERE b.active = true
              AND (
                    :searchTerm IS NULL
                    OR LOWER(b.title)  LIKE LOWER(CONCAT('%', :searchTerm, '%'))
                    OR LOWER(b.author) LIKE LOWER(CONCAT('%', :searchTerm, '%'))
                    OR LOWER(b.isbn)   LIKE LOWER(CONCAT('%', :searchTerm, '%'))
                  )
              AND (:genreId IS NULL OR b.genre.id = :genreId)
              AND (:availableOnly = false OR b.availableCopies > 0)
            """)
    Page<BookDTO> searchBooksWithFilters(
            @Param("searchTerm") String searchTerm,
            @Param("genreId") Long genreId,
            @Param("availableOnly") boolean availableOnly,
            Pageable pageable
    );

    long countByActiveTrue();

    @Query("""
            SELECT COUNT(b) FROM Book b WHERE b.avallableCopies>0 AND b.active=true
            """)
    long countAvailableBooks();
}
