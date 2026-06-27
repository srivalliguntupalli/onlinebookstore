package com.bookstore.repository;

import com.bookstore.entity.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart, Long> {

    List<Cart> findByUserUserIdOrderByCreatedAtDesc(Long userId);

    Optional<Cart> findByUserUserIdAndBookBookId(Long userId, Long bookId);

    void deleteByUserUserIdAndBookBookId(Long userId, Long bookId);

    void deleteByUserUserId(Long userId);
}
