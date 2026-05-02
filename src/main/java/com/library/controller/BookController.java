package com.library.controller;

import com.library.entity.Book;
import com.library.service.AuthorService;
import com.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Controller
@RequestMapping("/books")
public class BookController {

    private final BookService bookService;
    private final AuthorService authorService;

    public BookController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    /** READ — list all books with author info via inner-join custom query. */
    @GetMapping
    public String list(@RequestParam(value = "authorName", required = false) String authorName,
                       Model model) {
        if (authorName != null && !authorName.isBlank()) {
            model.addAttribute("rows", bookService.findBooksByAuthorName(authorName));
            model.addAttribute("filter", authorName);
        } else {
            model.addAttribute("rows", bookService.findAllBooksWithAuthor());
            model.addAttribute("filter", "");
        }
        return "books/list";
    }

    /** CREATE form. */
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("book", new Book());
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("selectedAuthorId", null);
        model.addAttribute("formAction", "/books");
        model.addAttribute("formTitle", "Add Book");
        return "books/form";
    }

    /** CREATE submit. */
    @PostMapping
    public String create(@Valid @ModelAttribute("book") Book book,
                         BindingResult result,
                         @RequestParam("authorId") Long authorId,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("formAction", "/books");
            model.addAttribute("formTitle", "Add Book");
            return "books/form";
        }
        bookService.save(book, authorId);
        return "redirect:/books";
    }

    /** UPDATE form. */
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.findById(id);
        model.addAttribute("book", book);
        model.addAttribute("authors", authorService.findAll());
        model.addAttribute("selectedAuthorId", book.getAuthor().getId());
        model.addAttribute("formAction", "/books/" + id);
        model.addAttribute("formTitle", "Edit Book");
        return "books/form";
    }

    /** UPDATE submit. */
    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("book") Book book,
                         BindingResult result,
                         @RequestParam("authorId") Long authorId,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("authors", authorService.findAll());
            model.addAttribute("selectedAuthorId", authorId);
            model.addAttribute("formAction", "/books/" + id);
            model.addAttribute("formTitle", "Edit Book");
            return "books/form";
        }
        bookService.update(id, book, authorId);
        return "redirect:/books";
    }
}
