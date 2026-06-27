package com.bookstore.repository;

import com.bookstore.entity.Review;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.util.Optional;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    Page<Review> findByBookBookIdAndApprovedTrueOrderByCreatedAtDesc(Long bookId, Pageable pageable);

    Page<Review> findByApproved(Boolean approved, Pageable pageable);

    Optional<Review> findByUserUserIdAndBookBookId(Long userId, Long bookId);

    boolean existsByUserUserIdAndBookBookId(Long userId, Long bookId);

    @Query("select coalesce(avg(r.rating), 0) from Review r where r.book.bookId = :bookId and r.approved = true")
    BigDecimal calculateAverageRating(Long bookId);

    long countByBookBookIdAndApprovedTrue(Long bookId);
}
