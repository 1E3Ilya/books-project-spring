package org.example.booksprojectspring.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.dto.BookReviewDto;
import org.example.booksprojectspring.entity.BookReview;
import org.example.booksprojectspring.service.BookReviewService;
import org.example.booksprojectspring.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/books/{bookId}/reviews")
public class BookReviewRestController {

    private final BookReviewService reviewService;
    private final UserService userService;

    @GetMapping
    public List<BookReview> getReviews(@PathVariable Long bookId) {
        return reviewService.getReviewsForBook(bookId);
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> deleteReview(@PathVariable Long reviewId) {
        reviewService.deleteReview(reviewId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping
    public ResponseEntity<?> addReview(@PathVariable Long bookId,
                                       @Valid @RequestBody BookReviewDto dto) {
        return ResponseEntity.ok(reviewService.addReview(bookId, userService.getCurrentUser().getId() , dto.getText()));
    }

    @PutMapping("/{reviewId}")
    public ResponseEntity<?> updateReview(@PathVariable Long reviewId,
                                          @RequestBody @Valid BookReviewDto dto) {
        return ResponseEntity.ok(reviewService.updateReview(reviewId, dto.getText()));
    }
}