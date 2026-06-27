package com.bookstore.service;

import com.bookstore.dto.request.ReviewRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.ReviewResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ReviewService {

    Page<ReviewResponse> getBookReviews(Long bookId, Pageable pageable);

    ReviewResponse createOrUpdateReview(ReviewRequest request);

    ApiResponse deleteReview(Long reviewId);

    Page<ReviewResponse> getAllReviews(Boolean approved, Pageable pageable);

    ReviewResponse approveReview(Long reviewId, boolean approved);
}
