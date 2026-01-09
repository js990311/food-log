package com.rejs.foodlog.global.security.service;

import com.rejs.foodlog.domain.member.entity.Member;
import com.rejs.foodlog.domain.member.entity.MemberRole;
import com.rejs.foodlog.domain.member.repository.MemberRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MemberDetailServiceTest {
    @Mock
    private MemberRepository memberRepository;

    @InjectMocks
    private MemberDetailService memberDetailService;

    @Test
    @DisplayName("이메일로 사용자를 찾으면 UserDetails 객체를 반환한다")
    void loadUserByUsername_success() {
        // given
        Member member = Member.builder()
                .email("test@test.com")
                .password("encoded_password")
                .role(MemberRole.ROLE_MEMBER)
                .build();

        when(memberRepository.findByEmail("test@test.com"))
                .thenReturn(Optional.of(member));

        // when
        UserDetails userDetails = memberDetailService.loadUserByUsername("test@test.com");

        // then
        assertEquals("test@test.com", userDetails.getUsername(), "이메일이 일치해야 합니다.");
        assertEquals("encoded_password", userDetails.getPassword(), "비밀번호가 일치해야 합니다.");

        String authority = userDetails.getAuthorities().iterator().next().getAuthority();
        assertEquals(MemberRole.ROLE_MEMBER.name(), authority, "권한에 ROLE_ 접두사가 붙어야 합니다.");
    }

    @Test
    @DisplayName("존재하지 않는 이메일이면 예외가 발생한다")
    void loadUserByUsername_fail() {
        // given
        when(memberRepository.findByEmail("none@test.com")).thenReturn(Optional.empty());

        // when & then
        assertThrows(UsernameNotFoundException.class,() -> memberDetailService.loadUserByUsername("none@test.com"));
    }}