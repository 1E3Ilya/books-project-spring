package org.example.booksprojectspring.service.unit;

import org.example.booksprojectspring.dto.BookDto;
import org.example.booksprojectspring.entity.Author;
import org.example.booksprojectspring.entity.Book;
import org.example.booksprojectspring.repository.BookRepository;
import org.example.booksprojectspring.service.BookService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BookServiceUnitTest {

    @Mock
    private BookRepository bookRepository;

    @InjectMocks
    private BookService bookService;

    @Test
    void getAllBooks_ShouldReturnAllBooks() {
        Book book1 = new Book()
                .setTitle("Book 1")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());

        Book book2 = new Book()
                .setTitle("Book 2")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());

        when(bookRepository.findAll()).thenReturn(List.of(book1, book2));

        List<Book> result = bookService.getAllBooks();

        assertEquals(2, result.size());
        assertEquals("Book 1", result.get(0).getTitle());
        assertEquals("Book 2", result.get(1).getTitle());
        assertEquals("John", result.get(0).getAuthor().getFirstName());
        verify(bookRepository).findAll();
    }

    @Test
    void getBookById_WithExistingId_ShouldReturnBook() {
        Long bookId = 1L;

        Book book = new Book()
                .setId(bookId)
                .setTitle("Test Book")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());

        when(bookRepository.findById(bookId)).thenReturn(Optional.of(book));

        Book result = bookService.getBookById(bookId);

        assertNotNull(result);
        assertEquals(bookId, result.getId());
        assertEquals("Test Book", result.getTitle());
        verify(bookRepository).findById(bookId);
    }

    @Test
    void getBookById_WithNonExistingId_ShouldReturnNull() {

        Long bookId = 999L;
        when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

        Book result = bookService.getBookById(bookId);

        assertNull(result);
        verify(bookRepository).findById(bookId);
    }

    @Test
    void searchBooks_WithQuery_ShouldReturnMatchingBooks() {

        String query = "test";

        Book book1 = new Book()
                .setTitle("Test Book 1")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());

        Book book2 = new Book()
                .setTitle("Test Book 2")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());
        when(bookRepository.searchBooks(query)).thenReturn(List.of(book1, book2));

        List<Book> result = bookService.searchBooks(query);

        assertEquals(2, result.size());
        assertTrue(result.stream().allMatch(b -> b.getTitle().contains("Test")));
        verify(bookRepository).searchBooks(query);
    }

    @Test
    void search_WithNullQuery_ShouldReturnAllBooks() {
        Book book1 = new Book()
                .setTitle("Book 1")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());

        Book book2 = new Book()
                .setTitle("Book 2")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());

        when(bookRepository.findAll()).thenReturn(List.of(book1, book2));

        List<BookDto> result = bookService.search(null);

        assertEquals(2, result.size());
        assertEquals("Book 1", result.get(0).getTitle());
        assertEquals("Book 2", result.get(1).getTitle());
        verify(bookRepository).findAll();
        verify(bookRepository, never()).searchBooks(any());
    }

    @Test
    void search_WithQuery_ShouldReturnMatchingBookDtos() {

        String query = "test";

        Book book1 = new Book()
                .setTitle("Test Book")
                .setAuthor(new Author()
                        .setFirstName("John")
                        .setLastName("Doe"))
                .setPublishDate(LocalDate.now());

        when(bookRepository.searchBooks(query)).thenReturn(List.of(book1));

        List<BookDto> result = bookService.search(query);

        assertEquals(1, result.size());
        assertEquals("Test Book", result.get(0).getTitle());
        assertEquals("John Doe", result.get(0).getAuthorName());

        verify(bookRepository).searchBooks(query);
        verify(bookRepository, never()).findAll();
    }
}