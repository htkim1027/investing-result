package com.example.skyscanner.controller;

import com.example.skyscanner.dto.JoinRequest;
import com.example.skyscanner.dto.JoinResponse;
import com.example.skyscanner.repository.LoginRepository;
import com.example.skyscanner.service.JoinService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final JoinService joinService;
    private final LoginRepository loginRepository;

    @GetMapping("/join")
    public String joinForm(Model model) {
        model.addAttribute("joinRequest", new JoinRequest("", "", "", ""));
        return "join";
    }

    @PostMapping("/join")
    public String join(@Valid JoinRequest request, BindingResult result, Model model){
        if (result.hasErrors()){
            return "join";
        }

        if(loginRepository.existsByUsername(request.username())){
            result.rejectValue("username", "duplicate", "이미 사용중임");
            return "join";
        }
        joinService.join(request);
        return "redirect:/login?success";
    }

}
