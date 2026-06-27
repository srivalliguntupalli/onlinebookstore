package com.bookstore.service;

import com.bookstore.dto.request.CartItemRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.CartSummaryResponse;

public interface CartService {

    CartSummaryResponse getCart();

    CartSummaryResponse addToCart(CartItemRequest request);

    CartSummaryResponse updateQuantity(CartItemRequest request);

    ApiResponse removeFromCart(Long bookId);

    ApiResponse clearCart();
}
