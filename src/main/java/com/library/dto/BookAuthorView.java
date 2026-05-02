package com.library.dto;

/**
 * Projection DTO returned by the inner-join query in BookRepository.
 * Pairs each book with its author's display fields without forcing lazy loads.
 */
public class BookAuthorView {

    private final Long bookId;
    private final String title;
    private final String isbn;
    private final Integer publicationYear;
    private final String genre;
    private final Long authorId;
    private final String authorName;
    private final String nationality;

    public BookAuthorView(Long bookId, String title, String isbn, Integer publicationYear, String genre,
                          Long authorId, String authorName, String nationality) {
        this.bookId = bookId;
        this.title = title;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.genre = genre;
        this.authorId = authorId;
        this.authorName = authorName;
        this.nationality = nationality;
    }

    public Long getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getIsbn() { return isbn; }
    public Integer getPublicationYear() { return publicationYear; }
    public String getGenre() { return genre; }
    public Long getAuthorId() { return authorId; }
    public String getAuthorName() { return authorName; }
    public String getNationality() { return nationality; }
}
