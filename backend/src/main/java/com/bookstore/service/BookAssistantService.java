package com.bookstore.service;

import com.bookstore.dto.request.BookAssistantRequest;
import com.bookstore.dto.response.BookAssistantResponse;

public interface BookAssistantService {

    BookAssistantResponse recommend(BookAssistantRequest request);
}
