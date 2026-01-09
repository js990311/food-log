package com.rejs.foodlog.domain.member.controller;

import com.rejs.foodlog.domain.member.service.MemberService;
import com.rejs.foodlog.global.security.config.SecurityConfig;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(MemberController.class)
@ActiveProfiles("test")
@Import(SecurityConfig.class)
class MemberControllerTest {
    private MockMvc mockMvc;

    @MockitoBean
    private MemberService memberService;

    @BeforeEach
    void setup(WebApplicationContext webApplicationContext) {
        this.mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext)
                .apply(springSecurity()) // 시큐리티 적용
                .build();
    }

    @Test
    @DisplayName("회원가입 폼 요청 테스트")
    void getSignUp_test() throws Exception {
        mockMvc.perform(get("/signup"))
                .andExpect(status().isOk())
                .andExpect(view().name("signup"));
    }

    @Test
    @DisplayName("회원가입 성공 시 로그인 페이지로 리다이렉트")
    void postSignUp_success() throws Exception {
        mockMvc.perform(post("/signup")
                        .param("email", "test@test.com")
                        .param("password", "1234")
                        .with(csrf())) // CSRF 토큰 필수
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/login"));
    }

    @Test
    @DisplayName("입력 값 검증 실패 시 다시 가입 폼으로")
    void postSignUp_validation_fail() throws Exception {
        // @NotBlank 등이 걸리도록 파라미터를 비워서 전송
        mockMvc.perform(post("/signup")
                        .param("email", "")
                        .with(csrf()))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(view().name("signup"));
    }
}