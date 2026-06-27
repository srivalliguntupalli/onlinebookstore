package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class AssistantBookResponse {

    private Long bookId;
    private String title;
    private String author;
    private String categoryName;
    private BigDecimal price;
    private BigDecimal discountedPrice;
    private String imageUrl;
    private String reason;
}
