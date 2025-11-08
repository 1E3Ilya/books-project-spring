package org.example.booksprojectspring.repository;

import org.example.booksprojectspring.entity.BookReview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookReviewRepository extends JpaRepository<BookReview, Long> {
    List<BookReview> findAllByBookId(Long bookId);
}