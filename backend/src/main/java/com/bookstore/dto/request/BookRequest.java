package com.bookstore.dto.request;

import com.bookstore.model.AvailabilityStatus;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class BookRequest {

    @NotNull
    private Long categoryId;

    @NotBlank
    @Size(max = 200)
    private String title;

    @NotBlank
    @Size(max = 150)
    private String author;

    @NotBlank
    @Size(max = 20)
    private String isbn;

    @Size(max = 150)
    private String publisher;

    @NotNull
    @DecimalMin("0.00")
    private BigDecimal price;

    @DecimalMin("0.00")
    @DecimalMax("100.00")
    private BigDecimal discountPercent = BigDecimal.ZERO;

    @Min(0)
    private Integer stockQuantity = 0;

    @NotBlank
    @Size(max = 60)
    private String language;

    private String description;

    @Size(max = 500)
    private String imageUrl;

    private AvailabilityStatus availability = AvailabilityStatus.IN_STOCK;

    private LocalDate publicationDate;

    private Boolean active = true;
}
