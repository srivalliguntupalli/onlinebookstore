package com.bookstore.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserProfileUpdateRequest {

    @NotBlank
    @Size(max = 120)
    private String fullName;

    @Pattern(regexp = "^[0-9+\\- ]{8,20}$", message = "Phone number must be valid")
    private String phoneNumber;
}
