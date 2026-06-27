package com.bookstore.controller;

import com.bookstore.constants.ApiConstants;
import com.bookstore.dto.request.BookAssistantRequest;
import com.bookstore.dto.response.BookAssistantResponse;
import com.bookstore.service.BookAssistantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(ApiConstants.API_BASE_PATH + "/assistant")
@RequiredArgsConstructor
public class BookAssistantController {

    private final BookAssistantService assistantService;

    @PostMapping("/books")
    public ResponseEntity<BookAssistantResponse> recommend(@Valid @RequestBody BookAssistantRequest request) {
        return ResponseEntity.ok(assistantService.recommend(request));
    }
}
