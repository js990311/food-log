package com.rejs.foodlog.global.security.service;

import com.rejs.foodlog.domain.member.entity.Member;
import com.rejs.foodlog.domain.member.repository.MemberRepository;
import com.rejs.foodlog.global.security.details.MemberDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Service
public class MemberDetailService implements UserDetailsService {
    private final MemberRepository memberRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("호출됨");
        Member member = memberRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException(username + "을 찾을 수 없습니다."));
        return MemberDetails.builder()
                .username(member.getEmail())
                .password(member.getPassword())
                .authorities(Collections.singleton(new SimpleGrantedAuthority(member.getRole().name())))
                .build();
    }
}
