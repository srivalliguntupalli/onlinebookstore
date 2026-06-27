package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class WishlistResponse {

    private Long wishlistId;
    private BookResponse book;
    private LocalDateTime createdAt;
}
