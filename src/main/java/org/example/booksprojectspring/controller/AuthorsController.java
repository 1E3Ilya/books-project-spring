package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.service.AuthorService;
import org.example.booksprojectspring.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/authors")
@RequiredArgsConstructor
public class AuthorsController {

    private final AuthorService authorService;
    private final BookService bookService;

    @GetMapping
    public String getPage(Model model) {
        model.addAttribute("authors", authorService.getAllAuthors());
        return "authors";
    }
    
    @GetMapping("/{id}")
    public String getAuthorSinglePage(@PathVariable Long id, Model model){

        model.addAttribute("author", authorService.getAuthorById(id));
        model.addAttribute("books", bookService.getAllBooks());

        return "author";
    }
}