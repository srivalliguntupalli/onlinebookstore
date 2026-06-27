package com.bookstore.dto.response;

import com.bookstore.model.OrderStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
public class OrderResponse {

    private Long orderId;
    private String orderNumber;
    private OrderStatus orderStatus;
    private BigDecimal subtotal;
    private BigDecimal taxAmount;
    private BigDecimal discountAmount;
    private BigDecimal shippingAmount;
    private BigDecimal grandTotal;
    private String shippingFullName;
    private String shippingPhoneNumber;
    private String shippingAddressLine1;
    private String shippingAddressLine2;
    private String shippingCity;
    private String shippingState;
    private String shippingCountry;
    private String shippingPincode;
    private String trackingNumber;
    private String orderNotes;
    private LocalDateTime placedAt;
    private List<OrderItemResponse> items;
    private PaymentResponse payment;
}
