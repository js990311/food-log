package com.rejs.foodlog.domain.member.controller;

import com.rejs.foodlog.domain.member.dto.SignupRequest;
import com.rejs.foodlog.domain.member.exception.SignupException;
import com.rejs.foodlog.domain.member.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.security.SignatureException;

@RequiredArgsConstructor
@Controller
public class MemberController {
    private final MemberService memberService;

    @GetMapping("/login")
    public String getLogin(){
        return "login";
    }

    @GetMapping("/signup")
    public String getSignUp(){
        return "signup";
    }

    @PostMapping("/signup")
    public String postSignUp(@Valid @ModelAttribute SignupRequest request, BindingResult bindingResult){
        if (bindingResult.hasErrors()){
            return "signup";
        }
        try {
            memberService.signup(request);
        }catch (SignupException ex){
            bindingResult.reject("signupFailed", ex.getMessage());
            return "signup";
        }
        return "redirect:/login";
    }
}
