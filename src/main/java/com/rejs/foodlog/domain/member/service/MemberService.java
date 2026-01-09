package com.rejs.foodlog.domain.member.service;

import com.rejs.foodlog.domain.member.dto.SignupRequest;
import com.rejs.foodlog.domain.member.entity.Member;
import com.rejs.foodlog.domain.member.entity.MemberRole;
import com.rejs.foodlog.domain.member.exception.SignupException;
import com.rejs.foodlog.domain.member.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class MemberService {
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    // Create
    @Transactional
    public Long signup(SignupRequest request){
        if(memberRepository.existsByEmail(request.getEmail())){
            throw new SignupException("이미 가입된 email입니다");
        }
        Member member = Member.builder()
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(MemberRole.ROLE_MEMBER)
                .build();
        member = memberRepository.save(member);
        return member.getId();
    }
}
