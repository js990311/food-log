package com.rejs.foodlog.domain.member.service;

import com.rejs.foodlog.domain.member.dto.SignupRequest;
import com.rejs.foodlog.domain.member.entity.Member;
import com.rejs.foodlog.domain.member.entity.MemberRole;
import com.rejs.foodlog.domain.member.exception.SignupException;
import com.rejs.foodlog.domain.member.repository.MemberRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@ActiveProfiles("test")
class MemberServiceTest {

    @InjectMocks
    private MemberService memberService;

    @Mock
    private MemberRepository memberRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Test
    @DisplayName("회원가입 성공 테스트")
    void signup_success() {
        // given
        SignupRequest request = SignupRequest.builder()
                .email("test@email.com")
                .password("password123")
                .build();

        String encodedPassword = "encoded_password";
        Member member = Member.builder()
                .id(1L)
                .email(request.getEmail())
                .password(encodedPassword)
                .role(MemberRole.ROLE_MEMBER)
                .build();

        // stubbing (가짜 객체 행동 정의)
        when(passwordEncoder.encode(anyString())).thenReturn(encodedPassword);
        when(memberRepository.save(any(Member.class))).thenReturn(member);

        // when
        Long savedId = memberService.signup(request);

        // then
        assertEquals(1L, member.getId());
        verify(memberRepository, times(1)).save(any(Member.class));
        verify(passwordEncoder, times(1)).encode(request.getPassword());
    }

    @Test
    @DisplayName("중복 이메일 가입 시 예외 발생 테스트")
    void signup_duplicate_email() {
        // given
        SignupRequest request = SignupRequest.builder()
                .email("duplicate@email.com")
                .password("password")
                .build();

        // 이메일 중복 체크 로직이 서비스에 있다는 가정하에 stubbing
        // 만약 서비스에 중복체크 로직을 아직 안 넣었다면 이 테스트를 통해 로직을 보완하게 됩니다.
        when(memberRepository.existsByEmail(request.getEmail())).thenReturn(true);

        // when & then
        assertThrows(SignupException.class, () -> memberService.signup(request));
    }}