package com.bookstore.service.impl;

import com.bookstore.dto.request.BookRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.BookResponse;
import com.bookstore.entity.Book;
import com.bookstore.entity.Category;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.model.AvailabilityStatus;
import com.bookstore.repository.BookRepository;
import com.bookstore.repository.CategoryRepository;
import com.bookstore.service.BookService;
import com.bookstore.service.EntityMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final CategoryRepository categoryRepository;
    private final EntityMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public Page<BookResponse> searchBooks(String keyword, Long categoryId, String language, AvailabilityStatus availability, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return bookRepository.searchBooks(keyword, categoryId, language, availability, minPrice, maxPrice, pageable).map(mapper::toBookResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getBook(Long bookId) {
        return mapper.toBookResponse(findBook(bookId));
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getFeaturedBooks() {
        return bookRepository.findTop8ByActiveTrueOrderByAverageRatingDescReviewCountDesc().stream().map(mapper::toBookResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getNewestBooks() {
        return bookRepository.findTop8ByActiveTrueOrderByCreatedAtDesc().stream().map(mapper::toBookResponse).toList();
    }

    @Override
    @Transactional
    public BookResponse createBook(BookRequest request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BadRequestException("ISBN already exists");
        }
        Book book = new Book();
        applyRequest(book, request);
        return mapper.toBookResponse(bookRepository.save(book));
    }

    @Override
    @Transactional
    public BookResponse updateBook(Long bookId, BookRequest request) {
        Book book = findBook(bookId);
        applyRequest(book, request);
        return mapper.toBookResponse(book);
    }

    @Override
    @Transactional
    public ApiResponse deleteBook(Long bookId) {
        Book book = findBook(bookId);
        book.setActive(false);
        book.setAvailability(AvailabilityStatus.DISCONTINUED);
        return new ApiResponse(true, "Book disabled");
    }

    private void applyRequest(Book book, BookRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        book.setCategory(category);
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setIsbn(request.getIsbn());
        book.setPublisher(request.getPublisher());
        book.setPrice(request.getPrice());
        book.setDiscountPercent(request.getDiscountPercent());
        book.setStockQuantity(request.getStockQuantity());
        book.setLanguage(request.getLanguage());
        book.setDescription(request.getDescription());
        book.setImageUrl(request.getImageUrl());
        book.setAvailability(request.getAvailability());
        book.setPublicationDate(request.getPublicationDate());
        book.setActive(request.getActive());
    }

    private Book findBook(Long bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found"));
    }
}
