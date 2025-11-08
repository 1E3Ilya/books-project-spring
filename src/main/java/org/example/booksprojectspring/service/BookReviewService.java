package org.example.booksprojectspring.service;

import lombok.RequiredArgsConstructor;
import org.example.booksprojectspring.entity.Book;
import org.example.booksprojectspring.entity.BookReview;
import org.example.booksprojectspring.entity.User;
import org.example.booksprojectspring.repository.BookRepository;
import org.example.booksprojectspring.repository.BookReviewRepository;
import org.example.booksprojectspring.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class BookReviewService {

    private final BookReviewRepository reviewRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;

    public List<BookReview> getReviewsForBook(Long bookId) {
        return reviewRepository.findAllByBookId(bookId);
    }

    public BookReview addReview(Long bookId, Long userId, String text) {
        Book book = bookRepository.findById(bookId).orElseThrow();
        User user = userRepository.findById(userId).orElseThrow();

        BookReview review = new BookReview()
                .setBook(book)
                .setUser(user)
                .setText(text)
                .setCreatedAt(LocalDateTime.now());

        return reviewRepository.save(review);
    }

    public BookReview updateReview(Long reviewId, String newText) {
        BookReview review = reviewRepository.findById(reviewId).orElseThrow();
        review.setText(newText);
        return reviewRepository.save(review);
    }

    public void deleteReview(Long reviewId) {
        if (!reviewRepository.existsById(reviewId)) {
            System.out.println("Review with ID " + reviewId + " not found");
        } else {
            System.out.println("Deleting review with ID " + reviewId);
        }
        reviewRepository.deleteById(reviewId);
    }
}
