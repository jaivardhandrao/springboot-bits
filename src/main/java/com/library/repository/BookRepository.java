package com.library.repository;

import com.library.dto.BookAuthorView;
import com.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    /**
     * Custom inner-join query: returns each book together with its author's
     * details using an explicit INNER JOIN. Demonstrates a JPQL custom query
     * across both entities, returned as a DTO projection.
     */
    @Query("SELECT new com.library.dto.BookAuthorView(" +
           "b.id, b.title, b.isbn, b.publicationYear, b.genre, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "ORDER BY a.name ASC, b.title ASC")
    List<BookAuthorView> findAllBooksWithAuthor();

    /**
     * Inner join filtered by author name (case-insensitive contains).
     */
    @Query("SELECT new com.library.dto.BookAuthorView(" +
           "b.id, b.title, b.isbn, b.publicationYear, b.genre, " +
           "a.id, a.name, a.nationality) " +
           "FROM Book b INNER JOIN b.author a " +
           "WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :authorName, '%')) " +
           "ORDER BY b.title ASC")
    List<BookAuthorView> findBooksByAuthorName(@Param("authorName") String authorName);
}
