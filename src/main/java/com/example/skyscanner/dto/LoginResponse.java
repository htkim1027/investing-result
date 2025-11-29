package com.example.skyscanner.dto;

import com.example.skyscanner.domain.User;

import java.time.LocalDateTime;

public record LoginResponse(
        Long id, String username, String password, String role,
        LocalDateTime createdAt, LocalDateTime modifiedAt
) {
    public static LoginResponse from(User user){
        return new LoginResponse(
        user.getId(), user.getUsername(), user.getPassword(), user.getRole(),
                user.getCreatedAt(), user.getModifiedAt()
        );
    }
}
