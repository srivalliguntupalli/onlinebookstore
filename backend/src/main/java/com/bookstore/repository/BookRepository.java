package com.bookstore.repository;

import com.bookstore.entity.Book;
import com.bookstore.model.AvailabilityStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long>, JpaSpecificationExecutor<Book> {

    Optional<Book> findByIsbn(String isbn);

    boolean existsByIsbn(String isbn);

    Page<Book> findByActiveTrue(Pageable pageable);

    Page<Book> findByCategoryCategoryIdAndActiveTrue(Long categoryId, Pageable pageable);

    List<Book> findTop8ByActiveTrueOrderByAverageRatingDescReviewCountDesc();

    List<Book> findTop8ByActiveTrueOrderByCreatedAtDesc();

    @Query("""
            select b from Book b
            where b.active = true
              and (:keyword is null or lower(b.title) like lower(concat('%', :keyword, '%'))
                   or lower(b.author) like lower(concat('%', :keyword, '%'))
                   or lower(b.publisher) like lower(concat('%', :keyword, '%'))
                   or lower(b.isbn) like lower(concat('%', :keyword, '%')))
              and (:categoryId is null or b.category.categoryId = :categoryId)
              and (:language is null or lower(b.language) = lower(:language))
              and (:availability is null or b.availability = :availability)
              and (:minPrice is null or b.price >= :minPrice)
              and (:maxPrice is null or b.price <= :maxPrice)
            """)
    Page<Book> searchBooks(
            @Param("keyword") String keyword,
            @Param("categoryId") Long categoryId,
            @Param("language") String language,
            @Param("availability") AvailabilityStatus availability,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            Pageable pageable
    );

    @Query("select count(b) from Book b where b.active = true")
    long countActiveBooks();

    @Query("select coalesce(sum(b.stockQuantity), 0) from Book b where b.active = true")
    long countInventoryUnits();
}
