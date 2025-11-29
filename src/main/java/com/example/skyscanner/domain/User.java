package com.example.skyscanner.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor
@Table(name = "users")
@Builder
@AllArgsConstructor
public class User extends BaseTimeEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    private String nickname;

    @Email(message = "올바른 이메일 형식 입력해라")
    private String email;

    private String role = "USER";
}
