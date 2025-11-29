//package com.example.skyscanner.controller;
//
//import com.example.skyscanner.domain.User;
//import com.example.skyscanner.service.CustomUserDetailService;
//import com.example.skyscanner.service.LoginService;
//import jakarta.servlet.http.HttpSession;
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//
//@Controller
//@RequiredArgsConstructor
//@RequestMapping("/sky")
//public class LoginViewController {
//
//    private final CustomUserDetailService loginService;
//
//    @GetMapping("/login")
//    public String loginForm(){
//        return "login";
//    }
//
//    @PostMapping("/login")
//    public String login(@RequestParam String username,
//                        @RequestParam String password,
//                        HttpSession session){
//        User loginUser = loginService.loadUserByUsername(username);
//        if (loginUser != null){
//            session.setAttribute("loginUser", loginUser);
//            System.out.println("로그인 성공! 사용자: " + loginUser.getUsername());
//            return "redirect:/sky";
//        } else {
//            System.out.println("로그인 실패: 아이디나 비번 틀렸음");
//            return "redirect:/login?error";
//        }
//
//
//    }
//
//    @GetMapping("/logout")
//    public String logout(HttpSession session){
//        session.invalidate();
//        return "redirect:/sky";
//    }
//
//}
