package com.bookstore.service.impl;

import com.bookstore.dto.request.CategoryRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.CategoryResponse;
import com.bookstore.entity.Category;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.CategoryRepository;
import com.bookstore.service.CategoryService;
import com.bookstore.service.EntityMapper;
import com.bookstore.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getActiveCategories() {
        return categoryRepository.findByActiveTrueOrderByCategoryNameAsc().stream().map(mapper::toCategoryResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getAllCategories() {
        return categoryRepository.findAll().stream().map(mapper::toCategoryResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getCategory(Long categoryId) {
        return mapper.toCategoryResponse(findCategory(categoryId));
    }

    @Override
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request) {
        String slug = SlugUtil.toSlug(request.getCategoryName());
        if (categoryRepository.existsBySlug(slug)) {
            throw new BadRequestException("Category already exists");
        }
        Category category = new Category();
        applyRequest(category, request);
        category.setSlug(slug);
        return mapper.toCategoryResponse(categoryRepository.save(category));
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long categoryId, CategoryRequest request) {
        Category category = findCategory(categoryId);
        applyRequest(category, request);
        category.setSlug(SlugUtil.toSlug(request.getCategoryName()));
        return mapper.toCategoryResponse(category);
    }

    @Override
    @Transactional
    public ApiResponse deleteCategory(Long categoryId) {
        Category category = findCategory(categoryId);
        category.setActive(false);
        return new ApiResponse(true, "Category disabled");
    }

    private void applyRequest(Category category, CategoryRequest request) {
        category.setCategoryName(request.getCategoryName());
        category.setDescription(request.getDescription());
        category.setActive(request.getActive());
        category.setParentCategory(request.getParentCategoryId() == null ? null : findCategory(request.getParentCategoryId()));
    }

    private Category findCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
    }
}
