package com.gardc.articlesys.dto;

import com.gardc.articlesys.model.AccessRight;
import com.gardc.articlesys.model.AppUser;

import java.time.LocalDateTime;

public record UserResponse(Long id, String username, String email, AccessRight accessRight, LocalDateTime createdAt) {

    public static UserResponse from(AppUser user) {
        return new UserResponse(user.getId(), user.getUsername(), user.getEmail(), user.getAccessRight(), user.getCreatedAt());
    }
}
