package com.bookstore.controller;

import com.bookstore.constants.ApiConstants;
import com.bookstore.dto.request.ReviewRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.ReviewResponse;
import com.bookstore.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiConstants.API_BASE_PATH + "/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping("/books/{bookId}")
    public ResponseEntity<Page<ReviewResponse>> getBookReviews(@PathVariable Long bookId, @PageableDefault(size = 10) Pageable pageable) {
        return ResponseEntity.ok(reviewService.getBookReviews(bookId, pageable));
    }

    @PostMapping
    public ResponseEntity<ReviewResponse> createOrUpdateReview(@Valid @RequestBody ReviewRequest request) {
        return ResponseEntity.ok(reviewService.createOrUpdateReview(request));
    }

    @DeleteMapping("/{reviewId}")
    public ResponseEntity<ApiResponse> deleteReview(@PathVariable Long reviewId) {
        return ResponseEntity.ok(reviewService.deleteReview(reviewId));
    }
}
