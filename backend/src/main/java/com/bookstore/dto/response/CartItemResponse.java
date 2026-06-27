package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class CartItemResponse {

    private Long cartId;
    private Integer quantity;
    private BookResponse book;
    private BigDecimal lineTotal;
}
