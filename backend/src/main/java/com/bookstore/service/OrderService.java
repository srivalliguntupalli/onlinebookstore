package com.bookstore.service;

import com.bookstore.dto.request.CheckoutRequest;
import com.bookstore.dto.request.OrderStatusUpdateRequest;
import com.bookstore.dto.response.OrderResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {

    OrderResponse checkout(CheckoutRequest request);

    Page<OrderResponse> getCurrentUserOrders(Pageable pageable);

    OrderResponse getCurrentUserOrder(String orderNumber);

    String downloadInvoice(String orderNumber);

    Page<OrderResponse> getAllOrders(Pageable pageable);

    OrderResponse updateOrderStatus(Long orderId, OrderStatusUpdateRequest request);
}
