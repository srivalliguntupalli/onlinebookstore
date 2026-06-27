package com.bookstore.service;

import com.bookstore.dto.response.BookResponse;
import com.bookstore.dto.response.CartItemResponse;
import com.bookstore.dto.response.CategoryResponse;
import com.bookstore.dto.response.OrderItemResponse;
import com.bookstore.dto.response.OrderResponse;
import com.bookstore.dto.response.PaymentResponse;
import com.bookstore.dto.response.ReviewResponse;
import com.bookstore.dto.response.UserResponse;
import com.bookstore.dto.response.WishlistResponse;
import com.bookstore.entity.Book;
import com.bookstore.entity.Cart;
import com.bookstore.entity.Category;
import com.bookstore.entity.Order;
import com.bookstore.entity.OrderItem;
import com.bookstore.entity.Payment;
import com.bookstore.entity.Review;
import com.bookstore.entity.User;
import com.bookstore.entity.Wishlist;
import com.bookstore.util.PriceUtil;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.Set;
import java.util.stream.Collectors;

@Component
public class EntityMapper {

    public UserResponse toUserResponse(User user) {
        Set<String> roles = user.getUserRoles().stream()
                .map(userRole -> userRole.getRole().getRoleName())
                .collect(Collectors.toSet());
        return UserResponse.builder()
                .userId(user.getUserId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .enabled(user.getEnabled())
                .accountNonLocked(user.getAccountNonLocked())
                .lastLoginAt(user.getLastLoginAt())
                .roles(roles)
                .build();
    }

    public CategoryResponse toCategoryResponse(Category category) {
        return CategoryResponse.builder()
                .categoryId(category.getCategoryId())
                .parentCategoryId(category.getParentCategory() == null ? null : category.getParentCategory().getCategoryId())
                .categoryName(category.getCategoryName())
                .slug(category.getSlug())
                .description(category.getDescription())
                .active(category.getActive())
                .build();
    }

    public BookResponse toBookResponse(Book book) {
        BigDecimal discountedPrice = PriceUtil.discountedPrice(book.getPrice(), book.getDiscountPercent());
        return BookResponse.builder()
                .bookId(book.getBookId())
                .categoryId(book.getCategory().getCategoryId())
                .categoryName(book.getCategory().getCategoryName())
                .title(book.getTitle())
                .author(book.getAuthor())
                .isbn(book.getIsbn())
                .publisher(book.getPublisher())
                .price(book.getPrice())
                .discountPercent(book.getDiscountPercent())
                .discountedPrice(discountedPrice)
                .stockQuantity(book.getStockQuantity())
                .language(book.getLanguage())
                .description(book.getDescription())
                .imageUrl(book.getImageUrl())
                .averageRating(book.getAverageRating())
                .reviewCount(book.getReviewCount())
                .availability(book.getAvailability())
                .publicationDate(book.getPublicationDate())
                .active(book.getActive())
                .build();
    }

    public CartItemResponse toCartItemResponse(Cart cart) {
        BigDecimal lineTotal = PriceUtil.discountedPrice(cart.getBook().getPrice(), cart.getBook().getDiscountPercent())
                .multiply(BigDecimal.valueOf(cart.getQuantity()));
        return CartItemResponse.builder()
                .cartId(cart.getCartId())
                .quantity(cart.getQuantity())
                .book(toBookResponse(cart.getBook()))
                .lineTotal(lineTotal)
                .build();
    }

    public WishlistResponse toWishlistResponse(Wishlist wishlist) {
        return WishlistResponse.builder()
                .wishlistId(wishlist.getWishlistId())
                .book(toBookResponse(wishlist.getBook()))
                .createdAt(wishlist.getCreatedAt())
                .build();
    }

    public OrderResponse toOrderResponse(Order order) {
        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .orderNumber(order.getOrderNumber())
                .orderStatus(order.getOrderStatus())
                .subtotal(order.getSubtotal())
                .taxAmount(order.getTaxAmount())
                .discountAmount(order.getDiscountAmount())
                .shippingAmount(order.getShippingAmount())
                .grandTotal(order.getGrandTotal())
                .shippingFullName(order.getShippingFullName())
                .shippingPhoneNumber(order.getShippingPhoneNumber())
                .shippingAddressLine1(order.getShippingAddressLine1())
                .shippingAddressLine2(order.getShippingAddressLine2())
                .shippingCity(order.getShippingCity())
                .shippingState(order.getShippingState())
                .shippingCountry(order.getShippingCountry())
                .shippingPincode(order.getShippingPincode())
                .trackingNumber(order.getTrackingNumber())
                .orderNotes(order.getOrderNotes())
                .placedAt(order.getPlacedAt())
                .items(order.getOrderItems().stream()
                        .sorted(Comparator.comparing(OrderItem::getOrderItemId, Comparator.nullsLast(Long::compareTo)))
                        .map(this::toOrderItemResponse)
                        .toList())
                .payment(order.getPayment() == null ? null : toPaymentResponse(order.getPayment()))
                .build();
    }

    public OrderItemResponse toOrderItemResponse(OrderItem item) {
        return OrderItemResponse.builder()
                .orderItemId(item.getOrderItemId())
                .bookId(item.getBook() == null ? null : item.getBook().getBookId())
                .bookTitle(item.getBookTitle())
                .bookAuthor(item.getBookAuthor())
                .isbn(item.getIsbn())
                .quantity(item.getQuantity())
                .unitPrice(item.getUnitPrice())
                .discountPercent(item.getDiscountPercent())
                .lineTotal(item.getLineTotal())
                .build();
    }

    public PaymentResponse toPaymentResponse(Payment payment) {
        return PaymentResponse.builder()
                .paymentId(payment.getPaymentId())
                .paymentMethod(payment.getPaymentMethod())
                .paymentStatus(payment.getPaymentStatus())
                .transactionId(payment.getTransactionId())
                .amount(payment.getAmount())
                .paidAt(payment.getPaidAt())
                .build();
    }

    public ReviewResponse toReviewResponse(Review review) {
        return ReviewResponse.builder()
                .reviewId(review.getReviewId())
                .userId(review.getUser().getUserId())
                .userFullName(review.getUser().getFullName())
                .bookId(review.getBook().getBookId())
                .bookTitle(review.getBook().getTitle())
                .rating(review.getRating())
                .reviewTitle(review.getReviewTitle())
                .reviewComment(review.getReviewComment())
                .approved(review.getApproved())
                .createdAt(review.getCreatedAt())
                .build();
    }
}
