package com.bookstore.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class RegisterRequest {

    @NotBlank
    @Size(max = 120)
    private String fullName;

    @NotBlank
    @Email(message = "Enter a valid email address")
    @Pattern(
            regexp = "^[A-Za-z0-9][A-Za-z0-9._%+-]{0,63}@[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?(?:\\.[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?)+$",
            message = "Enter a valid email address"
    )
    @Size(max = 150)
    private String email;

    @Pattern(regexp = "^[0-9+\\- ]{8,20}$", message = "Phone number must be valid")
    private String phoneNumber;

    @NotBlank
    @Size(min = 8, max = 80)
    private String password;
}
