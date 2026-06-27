package com.bookstore.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookAssistantRequest {

    @NotBlank(message = "Tell the assistant what kind of book you want")
    @Size(max = 1000, message = "Preference must be 1000 characters or less")
    private String preference;
}
