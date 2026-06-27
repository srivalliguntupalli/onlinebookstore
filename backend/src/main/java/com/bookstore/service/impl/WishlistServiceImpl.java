package com.bookstore.service.impl;

import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.WishlistResponse;
import com.bookstore.entity.Book;
import com.bookstore.entity.User;
import com.bookstore.entity.Wishlist;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.UserRepository;
import com.bookstore.repository.WishlistRepository;
import com.bookstore.service.EntityMapper;
import com.bookstore.service.WishlistService;
import com.bookstore.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WishlistServiceImpl implements WishlistService {

    private final WishlistRepository wishlistRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<WishlistResponse> getWishlist() {
        return wishlistRepository.findByUserUserIdOrderByCreatedAtDesc(SecurityUtil.currentUserId()).stream()
                .map(mapper::toWishlistResponse)
                .toList();
    }

    @Override
    @Transactional
    public WishlistResponse addToWishlist(Long bookId) {
        Long userId = SecurityUtil.currentUserId();
        if (wishlistRepository.existsByUserUserIdAndBookBookId(userId, bookId)) {
            throw new BadRequestException("Book is already in wishlist");
        }
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        Wishlist wishlist = new Wishlist();
        wishlist.setUser(user);
        wishlist.setBook(book);
        return mapper.toWishlistResponse(wishlistRepository.save(wishlist));
    }

    @Override
    @Transactional
    public ApiResponse removeFromWishlist(Long bookId) {
        wishlistRepository.deleteByUserUserIdAndBookBookId(SecurityUtil.currentUserId(), bookId);
        return new ApiResponse(true, "Book removed from wishlist");
    }
}
