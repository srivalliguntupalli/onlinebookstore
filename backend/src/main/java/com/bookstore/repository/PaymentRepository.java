package com.bookstore.repository;

import com.bookstore.entity.Payment;
import com.bookstore.model.PaymentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByOrderOrderId(Long orderId);

    Optional<Payment> findByTransactionId(String transactionId);

    Page<Payment> findByPaymentStatus(PaymentStatus paymentStatus, Pageable pageable);
}
