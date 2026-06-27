package com.bookstore.repository;

import com.bookstore.entity.Order;
import com.bookstore.model.OrderStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Long> {

    Optional<Order> findByOrderNumber(String orderNumber);

    Page<Order> findByUserUserIdOrderByPlacedAtDesc(Long userId, Pageable pageable);

    Page<Order> findByOrderStatus(OrderStatus orderStatus, Pageable pageable);

    boolean existsByOrderNumber(String orderNumber);

    @Query("select coalesce(sum(o.grandTotal), 0) from Order o where o.orderStatus <> 'CANCELLED'")
    BigDecimal calculateTotalSales();

    @Query("select count(o) from Order o where o.placedAt >= :start")
    long countOrdersFrom(LocalDateTime start);
}
