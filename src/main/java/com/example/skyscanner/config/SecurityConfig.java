// 파일 경로: src/main/java/com/example/skyscanner/config/SecurityConfig.java
package com.example.skyscanner.config;

import com.example.skyscanner.service.CustomUserDetailService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

    @Controller
    static class LoginViewController {
//        @GetMapping("/join")
//        public String joinForm(){
//            return "join";
//        }
        @GetMapping("/login")
        public String login() {
            return "login";
        }
    }

    private final CustomUserDetailService userDetailService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                        // 1. 로그인 페이지 + 정적 리소스 + sky 게시판은 로그인 안 해도 OK
                        .requestMatchers("/", "/api/auth", "/join", "/login", "/logout", "/css/**", "/js/**", "/h2-console/**", "/sky/**", "/api/sky/**").permitAll()
                        // 2. 나머지는 나중에 필요하면 authenticated로 바꾸면 됨
                        .anyRequest().permitAll()
                )
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/sky", true)
                        .permitAll()
                )
                .logout(logout -> logout
                        .logoutSuccessUrl("/sky")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
