# Library Management — Spring Boot CRUD

A Spring Boot application that manages two entities, **Author** and **Book**, with a
**One-to-Many** relationship. Implements **Create, Read, Update** operations through
JSP views, Spring MVC controllers, a service layer, and a JPA repository layer with
a custom **INNER JOIN** query across the two entities.

## Tech stack

- Java 11
- Spring Boot 2.7.18 (Spring MVC, Spring Data JPA, Validation)
- JSP + JSTL views (rendered by embedded Tomcat with `tomcat-embed-jasper`)
- H2 in-memory database (development)
- JUnit 5 + Mockito + `@DataJpaTest`
- CSS for styling

## Entity model (ER design)

```
Author (1) ────< has (N) ──── Book

authors                        books
-------                        -----
id           PK                id              PK
name         NOT NULL          title           NOT NULL
nationality                    isbn            NOT NULL UNIQUE
                                publication_year NOT NULL
                                genre
                                author_id       FK → authors.id NOT NULL
```

- An `Author` can have many `Book`s.
- A `Book` always belongs to exactly one `Author`.
- `Book.isbn` is unique. `Book.publication_year` is validated to be ≥ 1450.

## Run

```bash
cd library-management
mvn spring-boot:run
```

Then open:

- http://localhost:8080/ — Dashboard with the inner-join view
- http://localhost:8080/books — list / search / create / edit books
- http://localhost:8080/authors — list / create / edit authors
- http://localhost:8080/h2-console — JDBC URL `jdbc:h2:mem:librarydb`, user `sa`, no password

The application seeds **10 authors and 10 books** on startup via `DataInitializer`.

## Operations implemented

| Operation | Endpoint                    | View                        |
|-----------|-----------------------------|-----------------------------|
| Create    | `POST /books`, `POST /authors` | `books/form.jsp`, `authors/form.jsp` |
| Read      | `GET /books`, `GET /authors`, `GET /` (joined) | `books/list.jsp`, `authors/list.jsp`, `index.jsp` |
| Update    | `POST /books/{id}`, `POST /authors/{id}` | reuses the form JSPs       |

### Custom inner-join query

`BookRepository.findAllBooksWithAuthor()`:

```java
@Query("SELECT new com.library.dto.BookAuthorView(" +
       "b.id, b.title, b.isbn, b.publicationYear, b.genre, " +
       "a.id, a.name, a.nationality) " +
       "FROM Book b INNER JOIN b.author a " +
       "ORDER BY a.name ASC, b.title ASC")
List<BookAuthorView> findAllBooksWithAuthor();
```

The result is projected into a `BookAuthorView` DTO so the JSP layer never
triggers lazy loads.

### Exception handling

`GlobalExceptionHandler` (a `@ControllerAdvice`) maps:

- `ResourceNotFoundException` → friendly 404 view
- `DataIntegrityViolationException` → message-based view explaining the violation
  (e.g. duplicate ISBN, missing author, null required field)
- generic `Exception` → fallback page

All errors render `error.jsp`.

## Testing

```bash
mvn test
```

- `BookServiceTest` — unit tests with Mockito for the service layer
- `BookRepositoryTest` — `@DataJpaTest` integration tests for the inner-join query
  and the unique-ISBN constraint
