package com.bookstore.dto.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Builder
public class UserResponse {

    private Long userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Boolean enabled;
    private Boolean accountNonLocked;
    private LocalDateTime lastLoginAt;
    private Set<String> roles;
}
