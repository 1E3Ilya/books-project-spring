package org.example.booksprojectspring.controller;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dto.BookDto;
import org.example.booksprojectspring.service.BookReviewService;
import org.example.booksprojectspring.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
@RequestMapping("/books")
@RequiredArgsConstructor
public class BooksController {

    private final BookService bookService;
    private final BookReviewService bookReviewService;

    @GetMapping
    public String getPage(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    @GetMapping("/{id}")
    public String getBookSinglePage(@PathVariable Long id, Model model) {

        model.addAttribute("reviews", bookReviewService.getReviewsForBook(id));
        model.addAttribute("book", bookService.getBookById(id));
        return "book";
    }

    @GetMapping("/api")
    @ResponseBody
    public ResponseEntity<List<BookDto>> getBooksApi(@RequestParam(required = false) String query) {
        List<BookDto> books = bookService.search(query);
        return ResponseEntity.ok(books);
    }
}
