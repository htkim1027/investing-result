package com.example.skyscanner.service;

import com.example.skyscanner.domain.User;
import com.example.skyscanner.dto.JoinRequest;
import com.example.skyscanner.dto.JoinResponse;
import com.example.skyscanner.repository.LoginRepository;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.hibernate.mapping.Join;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class JoinService {

    private final LoginRepository loginRepository;
    private final PasswordEncoder passwordEncoder;

    public JoinResponse join(JoinRequest request) {

        if (loginRepository.existsByUsername(request.username())) {
            throw new IllegalArgumentException("이미 사용중임.");
        }

        com.example.skyscanner.domain.User user = com.example.skyscanner.domain.User.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .nickname(request.nickname())
                .email(request.email())
                .build();

        User saved = loginRepository.save(user);

        return JoinResponse.from(saved);
    }
}
