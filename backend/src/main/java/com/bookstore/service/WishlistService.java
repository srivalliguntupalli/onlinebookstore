package com.bookstore.service;

import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.WishlistResponse;

import java.util.List;

public interface WishlistService {

    List<WishlistResponse> getWishlist();

    WishlistResponse addToWishlist(Long bookId);

    ApiResponse removeFromWishlist(Long bookId);
}
