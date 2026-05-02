package com.library.service;

import com.library.dto.BookAuthorView;
import com.library.entity.Author;
import com.library.entity.Book;
import com.library.exception.ResourceNotFoundException;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional(readOnly = true)
    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Book findById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
    }

    /**
     * Inner join across Book + Author returned via DTO projection.
     */
    @Transactional(readOnly = true)
    public List<BookAuthorView> findAllBooksWithAuthor() {
        return bookRepository.findAllBooksWithAuthor();
    }

    @Transactional(readOnly = true)
    public List<BookAuthorView> findBooksByAuthorName(String authorName) {
        return bookRepository.findBooksByAuthorName(authorName);
    }

    public Book save(Book book, Long authorId) {
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + authorId));
        book.setAuthor(author);
        return bookRepository.save(book);
    }

    public Book update(Long id, Book updated, Long authorId) {
        Book existing = findById(id);
        Author author = authorRepository.findById(authorId)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + authorId));
        existing.setTitle(updated.getTitle());
        existing.setIsbn(updated.getIsbn());
        existing.setPublicationYear(updated.getPublicationYear());
        existing.setGenre(updated.getGenre());
        existing.setAuthor(author);
        return bookRepository.save(existing);
    }

    public void deleteById(Long id) {
        Book existing = findById(id);
        bookRepository.delete(existing);
    }
}
