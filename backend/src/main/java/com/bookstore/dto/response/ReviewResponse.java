package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class ReviewResponse {

    private Long reviewId;
    private Long userId;
    private String userFullName;
    private Long bookId;
    private String bookTitle;
    private Integer rating;
    private String reviewTitle;
    private String reviewComment;
    private Boolean approved;
    private LocalDateTime createdAt;
}
