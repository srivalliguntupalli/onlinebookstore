package com.bookstore.service.impl;

import com.bookstore.dto.request.ChangePasswordRequest;
import com.bookstore.dto.request.UserProfileUpdateRequest;
import com.bookstore.dto.response.ApiResponse;
import com.bookstore.dto.response.UserResponse;
import com.bookstore.entity.User;
import com.bookstore.exception.BadRequestException;
import com.bookstore.exception.ResourceNotFoundException;
import com.bookstore.repository.UserRepository;
import com.bookstore.service.EntityMapper;
import com.bookstore.service.UserService;
import com.bookstore.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final EntityMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public UserResponse getCurrentUser() {
        return mapper.toUserResponse(getUser(SecurityUtil.currentUserId()));
    }

    @Override
    @Transactional
    public UserResponse updateProfile(UserProfileUpdateRequest request) {
        User user = getUser(SecurityUtil.currentUserId());
        user.setFullName(request.getFullName());
        user.setPhoneNumber(request.getPhoneNumber());
        return mapper.toUserResponse(user);
    }

    @Override
    @Transactional
    public ApiResponse changePassword(ChangePasswordRequest request) {
        User user = getUser(SecurityUtil.currentUserId());
        if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPasswordHash())) {
            throw new BadRequestException("Current password is incorrect");
        }
        user.setPasswordHash(passwordEncoder.encode(request.getNewPassword()));
        return new ApiResponse(true, "Password changed successfully");
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(mapper::toUserResponse);
    }

    @Override
    @Transactional
    public ApiResponse setUserEnabled(Long userId, boolean enabled) {
        User user = getUser(userId);
        user.setEnabled(enabled);
        return new ApiResponse(true, enabled ? "User enabled" : "User disabled");
    }

    private User getUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }
}
