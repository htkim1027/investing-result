package com.example.skyscanner.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record JoinRequest(
        @NotBlank(message = "아이디 입력해라")
        @Size(min =4, max= 20)
        String username,

        @NotBlank(message = "비번 입력해라")
        @Size(min =4)
        String password,

        @NotBlank(message = "닉네임 입력해라")
        String nickname,

        String email) {

}
