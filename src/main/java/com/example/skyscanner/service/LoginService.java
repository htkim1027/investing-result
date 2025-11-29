//package com.example.skyscanner.service;
//
//import com.example.skyscanner.domain.User;
//import com.example.skyscanner.dto.LoginResponse;
//import com.example.skyscanner.repository.LoginRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//@Service
//@RequiredArgsConstructor
//public class LoginService {
//
//    private final LoginRepository loginRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    public User login(String username, String password){
//        return loginRepository.findByUsername(username)
//                .filter(user -> passwordEncoder.matches(password,user.getPassword()))
//                .orElse(null);
//    }
//
//}
