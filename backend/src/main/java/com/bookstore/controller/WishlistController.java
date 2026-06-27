package com.bookstore.controller;

import com.bookstore.constants.ApiConstants;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.WishlistResponse;
import com.bookstore.service.WishlistService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(ApiConstants.API_BASE_PATH + "/wishlist")
@RequiredArgsConstructor
public class WishlistController {

    private final WishlistService wishlistService;

    @GetMapping
    public ResponseEntity<List<WishlistResponse>> getWishlist() {
        return ResponseEntity.ok(wishlistService.getWishlist());
    }

    @PostMapping("/{bookId}")
    public ResponseEntity<WishlistResponse> addToWishlist(@PathVariable Long bookId) {
        return ResponseEntity.ok(wishlistService.addToWishlist(bookId));
    }

    @DeleteMapping("/{bookId}")
    public ResponseEntity<ApiResponse> removeFromWishlist(@PathVariable Long bookId) {
        return ResponseEntity.ok(wishlistService.removeFromWishlist(bookId));
    }
}
