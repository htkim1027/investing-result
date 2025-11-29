//package com.example.skyscanner;
//
//import com.example.skyscanner.domain.User;
//import com.example.skyscanner.repository.LoginRepository;
//import jakarta.annotation.PostConstruct;
//import lombok.RequiredArgsConstructor;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//@Component
//@RequiredArgsConstructor
//public class DataInitializer {
//
//    private final LoginRepository loginRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    @PostConstruct
//    public void init(){
//        if(loginRepository.findByUsername("admin").isEmpty()){
//            User admin = new User();
//            admin.setUsername("admin");
//            admin.setPassword(passwordEncoder.encode("1234"));
//            admin.setNickname("최고관리자");
//            admin.setRole("ADMIN");
//            loginRepository.save(admin);
//            System.out.println("테스트용 계정 생성 완료");
//
//        }
//    }
//}
