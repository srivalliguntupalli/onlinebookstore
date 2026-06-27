package com.bookstore.service;

import com.bookstore.dto.request.ChangePasswordRequest;
import com.bookstore.dto.request.UserProfileUpdateRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.UserResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface UserService {

    UserResponse getCurrentUser();

    UserResponse updateProfile(UserProfileUpdateRequest request);

    ApiResponse changePassword(ChangePasswordRequest request);

    Page<UserResponse> getAllUsers(Pageable pageable);

    ApiResponse setUserEnabled(Long userId, boolean enabled);
}
