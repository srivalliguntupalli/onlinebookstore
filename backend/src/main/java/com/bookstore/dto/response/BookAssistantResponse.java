package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class BookAssistantResponse {

    private String message;
    private boolean aiPowered;
    private List<AssistantBookResponse> recommendations;
}
