package com.library.controller;

import com.library.entity.Author;
import com.library.service.AuthorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Controller
@RequestMapping("/authors")
public class AuthorController {

    private final AuthorService authorService;

    public AuthorController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("authors", authorService.findAll());
        return "authors/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("author", new Author());
        model.addAttribute("formAction", "/authors");
        model.addAttribute("formTitle", "Add Author");
        return "authors/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("author") Author author,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("formAction", "/authors");
            model.addAttribute("formTitle", "Add Author");
            return "authors/form";
        }
        authorService.save(author);
        return "redirect:/authors";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("author", authorService.findById(id));
        model.addAttribute("formAction", "/authors/" + id);
        model.addAttribute("formTitle", "Edit Author");
        return "authors/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("author") Author author,
                         BindingResult result,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("formAction", "/authors/" + id);
            model.addAttribute("formTitle", "Edit Author");
            return "authors/form";
        }
        authorService.update(id, author);
        return "redirect:/authors";
    }
}
