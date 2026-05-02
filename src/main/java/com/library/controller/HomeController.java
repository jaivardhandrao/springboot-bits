package com.library.controller;

import com.library.service.AuthorService;
import com.library.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final BookService bookService;
    private final AuthorService authorService;

    public HomeController(BookService bookService, AuthorService authorService) {
        this.bookService = bookService;
        this.authorService = authorService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalBooks", bookService.findAll().size());
        model.addAttribute("totalAuthors", authorService.findAll().size());
        model.addAttribute("joined", bookService.findAllBooksWithAuthor());
        return "index";
    }
}
