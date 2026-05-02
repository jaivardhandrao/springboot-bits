package com.library.config;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

/**
 * Loads 10 authors and 10 books on startup. Runs only when both tables
 * are empty so it doesn't duplicate sample rows on a hot reload.
 */
@Configuration
public class DataInitializer {

    private static final Logger log = LoggerFactory.getLogger(DataInitializer.class);

    @Bean
    public CommandLineRunner seed(AuthorRepository authorRepo, BookRepository bookRepo) {
        return args -> {
            if (authorRepo.count() > 0 || bookRepo.count() > 0) {
                log.info("Sample data already present. Skipping initialization.");
                return;
            }

            List<Author> authors = List.of(
                    new Author("Jane Austen", "British"),
                    new Author("Leo Tolstoy", "Russian"),
                    new Author("Gabriel Garcia Marquez", "Colombian"),
                    new Author("Chinua Achebe", "Nigerian"),
                    new Author("Haruki Murakami", "Japanese"),
                    new Author("Arundhati Roy", "Indian"),
                    new Author("George Orwell", "British"),
                    new Author("Toni Morrison", "American"),
                    new Author("Yuval Noah Harari", "Israeli"),
                    new Author("Ruskin Bond", "Indian")
            );
            authorRepo.saveAll(authors);

            List<Book> books = List.of(
                    new Book("Pride and Prejudice", "9780141439518", 1813, "Romance", authors.get(0)),
                    new Book("War and Peace", "9780199232765", 1869, "Historical Fiction", authors.get(1)),
                    new Book("One Hundred Years of Solitude", "9780060883287", 1967, "Magical Realism", authors.get(2)),
                    new Book("Things Fall Apart", "9780385474542", 1958, "Historical Fiction", authors.get(3)),
                    new Book("Norwegian Wood", "9780375704024", 1987, "Literary Fiction", authors.get(4)),
                    new Book("The God of Small Things", "9780006550686", 1997, "Literary Fiction", authors.get(5)),
                    new Book("1984", "9780451524935", 1949, "Dystopian", authors.get(6)),
                    new Book("Beloved", "9781400033416", 1987, "Historical Fiction", authors.get(7)),
                    new Book("Sapiens: A Brief History of Humankind", "9780062316097", 2011, "Non-fiction", authors.get(8)),
                    new Book("The Blue Umbrella", "9780143335993", 1980, "Children's Fiction", authors.get(9))
            );
            bookRepo.saveAll(books);

            log.info("Seeded {} authors and {} books.", authors.size(), books.size());
        };
    }
}
