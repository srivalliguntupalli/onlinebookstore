package com.bookstore.repository;

import com.bookstore.entity.Wishlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

    List<Wishlist> findByUserUserIdOrderByCreatedAtDesc(Long userId);

    Optional<Wishlist> findByUserUserIdAndBookBookId(Long userId, Long bookId);

    boolean existsByUserUserIdAndBookBookId(Long userId, Long bookId);

    void deleteByUserUserIdAndBookBookId(Long userId, Long bookId);
}
