package com.bookstore.service.impl;

import com.bookstore.dto.request.CheckoutRequest;
import com.bookstore.dto.request.OrderStatusUpdateRequest;
import com.bookstore.dto.response.OrderResponse;
import com.bookstore.entity.Book;
import com.bookstore.entity.Cart;
import com.bookstore.entity.Order;
import com.bookstore.entity.OrderItem;
import com.bookstore.entity.Payment;
import com.bookstore.entity.User;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.model.AvailabilityStatus;
import com.bookstore.model.PaymentStatus;
import com.bookstore.repository.CartRepository;
import com.bookstore.repository.OrderRepository;
import com.bookstore.repository.UserRepository;
import com.bookstore.service.EntityMapper;
import com.bookstore.service.OrderService;
import com.bookstore.util.InvoiceGenerator;
import com.bookstore.util.OrderNumberGenerator;
import com.bookstore.util.PriceUtil;
import com.bookstore.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {

    private static final BigDecimal TAX_RATE = BigDecimal.valueOf(0.05);

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional
    public OrderResponse checkout(CheckoutRequest request) {
        Long userId = SecurityUtil.currentUserId();
        User user = userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        List<Cart> cartItems = cartRepository.findByUserUserIdOrderByCreatedAtDesc(userId);
        if (cartItems.isEmpty()) {
            throw new BadRequestException("Cart is empty");
        }

        Order order = new Order();
        order.setUser(user);
        order.setOrderNumber(OrderNumberGenerator.generate());
        order.setShippingFullName(request.getShippingFullName());
        order.setShippingPhoneNumber(request.getShippingPhoneNumber());
        order.setShippingAddressLine1(request.getShippingAddressLine1());
        order.setShippingAddressLine2(request.getShippingAddressLine2());
        order.setShippingCity(request.getShippingCity());
        order.setShippingState(request.getShippingState());
        order.setShippingCountry(request.getShippingCountry());
        order.setShippingPincode(request.getShippingPincode());
        order.setOrderNotes(request.getOrderNotes());
        order.setPlacedAt(LocalDateTime.now());

        BigDecimal subtotal = BigDecimal.ZERO;
        for (Cart cart : cartItems) {
            Book book = cart.getBook();
            if (!Boolean.TRUE.equals(book.getActive()) || cart.getQuantity() > book.getStockQuantity()) {
                throw new BadRequestException("Book is out of stock: " + book.getTitle());
            }
            BigDecimal unitPrice = PriceUtil.discountedPrice(book.getPrice(), book.getDiscountPercent());
            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(cart.getQuantity())).setScale(2, RoundingMode.HALF_UP);
            subtotal = subtotal.add(lineTotal);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setBook(book);
            item.setBookTitle(book.getTitle());
            item.setBookAuthor(book.getAuthor());
            item.setIsbn(book.getIsbn());
            item.setQuantity(cart.getQuantity());
            item.setUnitPrice(unitPrice);
            item.setDiscountPercent(book.getDiscountPercent());
            item.setLineTotal(lineTotal);
            order.getOrderItems().add(item);

            book.setStockQuantity(book.getStockQuantity() - cart.getQuantity());
            if (book.getStockQuantity() == 0) {
                book.setAvailability(AvailabilityStatus.OUT_OF_STOCK);
            }
        }

        BigDecimal tax = subtotal.multiply(TAX_RATE).setScale(2, RoundingMode.HALF_UP);
        BigDecimal shipping = subtotal.compareTo(BigDecimal.valueOf(1000)) >= 0 ? BigDecimal.ZERO : BigDecimal.valueOf(49);
        order.setSubtotal(subtotal);
        order.setTaxAmount(tax);
        order.setDiscountAmount(BigDecimal.ZERO);
        order.setShippingAmount(shipping);
        order.setGrandTotal(subtotal.add(tax).add(shipping));

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setUser(user);
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setPaymentStatus(request.getPaymentMethod().name().equals("CASH_ON_DELIVERY") ? PaymentStatus.PENDING : PaymentStatus.PAID);
        payment.setTransactionId("TXN-" + UUID.randomUUID());
        payment.setAmount(order.getGrandTotal());
        payment.setPaidAt(payment.getPaymentStatus() == PaymentStatus.PAID ? LocalDateTime.now() : null);
        order.setPayment(payment);

        Order saved = orderRepository.save(order);
        cartRepository.deleteByUserUserId(userId);
        return mapper.toOrderResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderResponse> getCurrentUserOrders(Pageable pageable) {
        return orderRepository.findByUserUserIdOrderByPlacedAtDesc(SecurityUtil.currentUserId(), pageable).map(mapper::toOrderResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public OrderResponse getCurrentUserOrder(String orderNumber) {
        Order order = findOrder(orderNumber);
        if (!order.getUser().getUserId().equals(SecurityUtil.currentUserId())) {
            throw new ResourceNotFoundException("Order not found");
        }
        return mapper.toOrderResponse(order);
    }

    @Override
    @Transactional(readOnly = true)
    public String downloadInvoice(String orderNumber) {
        Order order = findOrder(orderNumber);
        if (!order.getUser().getUserId().equals(SecurityUtil.currentUserId())) {
            throw new ResourceNotFoundException("Order not found");
        }
        return InvoiceGenerator.generateTextInvoice(order);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<OrderResponse> getAllOrders(Pageable pageable) {
        return orderRepository.findAll(pageable).map(mapper::toOrderResponse);
    }

    @Override
    @Transactional
    public OrderResponse updateOrderStatus(Long orderId, OrderStatusUpdateRequest request) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new ResourceNotFoundException("Order not found"));
        order.setOrderStatus(request.getOrderStatus());
        order.setTrackingNumber(request.getTrackingNumber());
        return mapper.toOrderResponse(order);
    }

    private Order findOrder(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found"));
    }
}
