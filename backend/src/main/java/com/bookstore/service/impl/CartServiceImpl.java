package com.bookstore.service.impl;

import com.bookstore.dto.request.CartItemRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.CartItemResponse;
import com.bookstore.dto.response.CartSummaryResponse;
import com.bookstore.entity.Book;
import com.bookstore.entity.Cart;
import com.bookstore.entity.User;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.CartRepository;
import com.bookstore.repository.UserRepository;
import com.bookstore.service.CartService;
import com.bookstore.service.EntityMapper;
import com.bookstore.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private static final BigDecimal TAX_RATE = BigDecimal.valueOf(0.05);

    private final CartRepository cartRepository;
    private final BookRepository bookRepository;
    private final UserRepository userRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public CartSummaryResponse getCart() {
        return buildSummary(SecurityUtil.currentUserId());
    }

    @Override
    @Transactional
    public CartSummaryResponse addToCart(CartItemRequest request) {
        Long userId = SecurityUtil.currentUserId();
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Book book = bookRepository.findById(request.getBookId()).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        validateStock(book, request.getQuantity());
        Cart cart = cartRepository.findByUserUserIdAndBookBookId(userId, request.getBookId()).orElseGet(Cart::new);
        cart.setUser(user);
        cart.setBook(book);
        cart.setQuantity(cart.getCartId() == null ? request.getQuantity() : cart.getQuantity() + request.getQuantity());
        validateStock(book, cart.getQuantity());
        cartRepository.save(cart);
        return buildSummary(userId);
    }

    @Override
    @Transactional
    public CartSummaryResponse updateQuantity(CartItemRequest request) {
        Long userId = SecurityUtil.currentUserId();
        Cart cart = cartRepository.findByUserUserIdAndBookBookId(userId, request.getBookId())
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        validateStock(cart.getBook(), request.getQuantity());
        cart.setQuantity(request.getQuantity());
        return buildSummary(userId);
    }

    @Override
    @Transactional
    public ApiResponse removeFromCart(Long bookId) {
        cartRepository.deleteByUserUserIdAndBookBookId(SecurityUtil.currentUserId(), bookId);
        return new ApiResponse(true, "Book removed from cart");
    }

    @Override
    @Transactional
    public ApiResponse clearCart() {
        cartRepository.deleteByUserUserId(SecurityUtil.currentUserId());
        return new ApiResponse(true, "Cart cleared");
    }

    private CartSummaryResponse buildSummary(Long userId) {
        List<CartItemResponse> items = cartRepository.findByUserUserIdOrderByCreatedAtDesc(userId).stream()
                .map(mapper::toCartItemResponse)
                .toList();
        BigDecimal subtotal = items.stream().map(CartItemResponse::getLineTotal).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal tax = subtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal discount = BigDecimal.ZERO;
        return CartSummaryResponse.builder()
                .items(items)
                .subtotal(subtotal)
                .tax(tax)
                .discount(discount)
                .grandTotal(subtotal.add(tax).subtract(discount))
                .build();
    }

    private void validateStock(Book book, int quantity) {
        if (!Boolean.TRUE.equals(book.getActive()) || quantity > book.getStockQuantity()) {
            throw new BadRequestException("Requested quantity is not available");
        }
    }
}
