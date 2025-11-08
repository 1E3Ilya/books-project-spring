package org.example.booksprojectspring.service;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dto.BookDto;
import org.example.booksprojectspring.entity.Book;
import org.example.booksprojectspring.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public List<Book> searchBooks(String query) {
        return bookRepository.searchBooks(query);
    }
    public List<BookDto> search(String query) {
        List<Book> books;

        if (query == null || query.isBlank()) {
            books = bookRepository.findAll();
        } else {
            books = bookRepository.searchBooks(query);
        }

        return books.stream()
                .map(BookDto::fromEntity)
                .toList();
    }
}
