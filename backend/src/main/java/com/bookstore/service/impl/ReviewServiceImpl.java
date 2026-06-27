package com.bookstore.service.impl;

import com.bookstore.dto.request.ReviewRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.ReviewResponse;
import com.bookstore.entity.Book;
import com.bookstore.entity.OrderItem;
import com.bookstore.entity.Review;
import com.bookstore.entity.User;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.OrderItemRepository;
import com.bookstore.repository.ReviewRepository;
import com.bookstore.repository.UserRepository;
import com.bookstore.service.EntityMapper;
import com.bookstore.service.ReviewService;
import com.bookstore.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final OrderItemRepository orderItemRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Page<ReviewResponse> getBookReviews(Long bookId, Pageable pageable) {
        return reviewRepository.findByBookBookIdAndApprovedTrueOrderByCreatedAtDesc(bookId, pageable).map(mapper::toReviewResponse);
    }

    @Override
    @Transactional
    public ReviewResponse createOrUpdateReview(ReviewRequest request) {
        Long userId = SecurityUtil.currentUserId();
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Book book = bookRepository.findById(request.getBookId()).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        Review review = reviewRepository.findByUserUserIdAndBookBookId(userId, request.getBookId()).orElseGet(Review::new);
        review.setUser(user);
        review.setBook(book);
        review.setRating(request.getRating());
        review.setReviewTitle(request.getReviewTitle());
        review.setReviewComment(request.getReviewComment());
        review.setOrderItem(request.getOrderItemId() == null ? null : findOrderItem(request.getOrderItemId()));
        Review saved = reviewRepository.save(review);
        refreshBookRating(book.getBookId());
        return mapper.toReviewResponse(saved);
    }

    @Override
    @Transactional
    public ApiResponse deleteReview(Long reviewId) {
        Review review = reviewRepository.findById(reviewId).orElseThrow(() -> new ResourceNotFoundException("Review not found"));
        Long bookId = review.getBook().getBookId();
        reviewRepository.delete(review);
        refreshBookRating(bookId);
        return new ApiResponse(true, "Review deleted");
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ReviewResponse> getAllReviews(Boolean approved, Pageable pageable) {
        Page<Review> reviews = approved == null ? reviewRepository.findAll(pageable) : reviewRepository.findByApproved(approved, pageable);
        return reviews.map(mapper::toReviewResponse);
    }

    @Override
    @Transactional
    public ReviewResponse approveReview(Long reviewId, boolean approved) {
        Review review = reviewRepository.findById(reviewId).orElseThrow(() -> new ResourceNotFoundException("Review not found"));
        review.setApproved(approved);
        refreshBookRating(review.getBook().getBookId());
        return mapper.toReviewResponse(review);
    }

    private OrderItem findOrderItem(Long orderItemId) {
        return orderItemRepository.findById(orderItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Order item not found"));
    }

    private void refreshBookRating(Long bookId) {
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        BigDecimal rating = reviewRepository.calculateAverageRating(bookId).setScale(2, RoundingMode.HALF_UP);
        book.setAverageRating(rating);
        book.setReviewCount((int) reviewRepository.countByBookBookIdAndApprovedTrue(bookId));
    }
}
