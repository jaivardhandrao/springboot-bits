package com.library.repository;

import com.library.dto.BookAuthorView;
import com.library.entity.Author;
import com.library.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class BookRepositoryTest {

    @Autowired private TestEntityManager em;
    @Autowired private BookRepository bookRepository;

    @Test
    void innerJoinReturnsAllBooksWithAuthorDetails() {
        Author austen = new Author("Jane Austen", "British");
        Author orwell = new Author("George Orwell", "British");
        em.persist(austen);
        em.persist(orwell);

        em.persist(new Book("Pride and Prejudice", "isbn-1", 1813, "Romance", austen));
        em.persist(new Book("Emma", "isbn-2", 1815, "Romance", austen));
        em.persist(new Book("1984", "isbn-3", 1949, "Dystopian", orwell));
        em.flush();

        List<BookAuthorView> rows = bookRepository.findAllBooksWithAuthor();

        assertThat(rows).hasSize(3);
        assertThat(rows).extracting(BookAuthorView::getAuthorName)
                .containsExactly("George Orwell", "Jane Austen", "Jane Austen");
    }

    @Test
    void findBooksByAuthorNameFilters() {
        Author austen = new Author("Jane Austen", "British");
        em.persist(austen);
        em.persist(new Book("Pride and Prejudice", "isbn-1", 1813, "Romance", austen));
        em.persist(new Book("Emma", "isbn-2", 1815, "Romance", austen));
        em.flush();

        List<BookAuthorView> rows = bookRepository.findBooksByAuthorName("austen");
        assertThat(rows).hasSize(2);
        assertThat(rows).allMatch(r -> r.getAuthorName().equals("Jane Austen"));
    }

    @Test
    void duplicateIsbnIsRejected() {
        Author a = new Author("Test", "Country");
        em.persist(a);
        em.persist(new Book("Book A", "shared-isbn", 2000, "Fic", a));
        em.flush();

        try {
            em.persistAndFlush(new Book("Book B", "shared-isbn", 2001, "Fic", a));
        } catch (Exception ex) {
            // expected: unique constraint violation
            return;
        }
        throw new AssertionError("Expected duplicate ISBN to be rejected");
    }
}
