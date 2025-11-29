package com.example.skyscanner.dto;

import com.example.skyscanner.domain.User;

public record JoinResponse(
        Long id,
        String username,
        String nickname,
        String message
) {
    public static JoinResponse from(User user){
        return new JoinResponse(
                user.getId(),
                user.getUsername(),
                user.getNickname(),
                "회원가입 성공!"
        );
    }

}
