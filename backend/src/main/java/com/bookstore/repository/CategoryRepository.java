package com.bookstore.repository;

import com.bookstore.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    List<Category> findByActiveTrueOrderByCategoryNameAsc();

    Optional<Category> findBySlug(String slug);

    boolean existsByCategoryNameIgnoreCase(String categoryName);

    boolean existsBySlug(String slug);
}
