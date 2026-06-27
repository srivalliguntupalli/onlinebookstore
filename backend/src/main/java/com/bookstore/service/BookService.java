package com.bookstore.service;

import com.bookstore.dto.request.BookRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.BookResponse;
import com.bookstore.model.AvailabilityStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface BookService {

    Page<BookResponse> searchBooks(String keyword, Long categoryId, String language, AvailabilityStatus availability, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable);

    BookResponse getBook(Long bookId);

    List<BookResponse> getFeaturedBooks();

    List<BookResponse> getNewestBooks();

    BookResponse createBook(BookRequest request);

    BookResponse updateBook(Long bookId, BookRequest request);

    ApiResponse deleteBook(Long bookId);
}
