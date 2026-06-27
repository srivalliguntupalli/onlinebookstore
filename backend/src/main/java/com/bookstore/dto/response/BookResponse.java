package com.bookstore.dto.response;

import com.bookstore.model.AvailabilityStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Builder
public class BookResponse {

    private Long bookId;
    private Long categoryId;
    private String categoryName;
    private String title;
    private String author;
    private String isbn;
    private String publisher;
    private BigDecimal price;
    private BigDecimal discountPercent;
    private BigDecimal discountedPrice;
    private Integer stockQuantity;
    private String language;
    private String description;
    private String imageUrl;
    private BigDecimal averageRating;
    private Integer reviewCount;
    private AvailabilityStatus availability;
    private LocalDate publicationDate;
    private Boolean active;
}
