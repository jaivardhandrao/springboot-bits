package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.exception.ResourceNotFoundException;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock private BookRepository bookRepository;
    @Mock private AuthorRepository authorRepository;
    @InjectMocks private BookService bookService;

    private Author author;
    private Book book;

    @BeforeEach
    void setUp() {
        author = new Author("Jane Austen", "British");
        author.setId(1L);
        book = new Book("Emma", "9780141439587", 1815, "Romance", author);
        book.setId(10L);
    }

    @Test
    void findAllReturnsBooks() {
        when(bookRepository.findAll()).thenReturn(List.of(book));
        assertThat(bookService.findAll()).hasSize(1);
        verify(bookRepository).findAll();
    }

    @Test
    void findByIdMissingThrows() {
        when(bookRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> bookService.findById(99L))
                .isInstanceOf(ResourceNotFoundException.class)
                .hasMessageContaining("99");
    }

    @Test
    void saveAttachesAuthor() {
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book newBook = new Book("Persuasion", "9780141439686", 1817, "Romance", null);
        Book saved = bookService.save(newBook, 1L);

        ArgumentCaptor<Book> captor = ArgumentCaptor.forClass(Book.class);
        verify(bookRepository).save(captor.capture());
        assertThat(captor.getValue().getAuthor()).isEqualTo(author);
        assertThat(saved.getTitle()).isEqualTo("Persuasion");
    }

    @Test
    void updateAppliesAllFields() {
        when(bookRepository.findById(10L)).thenReturn(Optional.of(book));
        when(authorRepository.findById(1L)).thenReturn(Optional.of(author));
        when(bookRepository.save(any(Book.class))).thenAnswer(inv -> inv.getArgument(0));

        Book updated = new Book("Emma (Revised)", "9780141439587", 1816, "Classic", null);
        Book result = bookService.update(10L, updated, 1L);

        assertThat(result.getTitle()).isEqualTo("Emma (Revised)");
        assertThat(result.getPublicationYear()).isEqualTo(1816);
        assertThat(result.getGenre()).isEqualTo("Classic");
        assertThat(result.getAuthor()).isEqualTo(author);
    }

    @Test
    void saveWithMissingAuthorThrows() {
        when(authorRepository.findById(42L)).thenReturn(Optional.empty());
        Book newBook = new Book("Mystery", "isbn", 2020, "Fiction", null);
        assertThatThrownBy(() -> bookService.save(newBook, 42L))
                .isInstanceOf(ResourceNotFoundException.class);
        verify(bookRepository, never()).save(any());
    }
}
