package org.example.booksprojectspring.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.example.booksprojectspring.dictionary.BookGenre;
import org.example.booksprojectspring.entity.Book;

@Data
@AllArgsConstructor
public class BookDto {
    private Long id;
    private String title;
    private BookGenre genre;
    private String authorName;

    public static BookDto fromEntity(Book book) {
        return new BookDto(
                book.getId(),
                book.getTitle(),
                book.getGenre(),
                book.getAuthor().getFullName()
        );
    }
}