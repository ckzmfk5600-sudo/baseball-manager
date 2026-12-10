package com.yonghyun.baseball.auth;

import com.yonghyun.baseball.common.JwtProvider;
import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.member.MemberRepository;
import com.yonghyun.baseball.member.MemberResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;

    @Transactional
    public LoginResponse login(LoginRequest request) {
        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new IllegalArgumentException("없는 팀원입니다."));

        if (request.pin() == null || !request.pin().matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN은 숫자 4자리예요");
        }

        if (member.getPinHash() == null) {
            // 기존 팀원(PIN 없음)은 첫 로그인 때 입력한 PIN으로 설정
            member.changePin(passwordEncoder.encode(request.pin()));
        } else if (!passwordEncoder.matches(request.pin(), member.getPinHash())) {
            throw new IllegalArgumentException("PIN이 맞지 않습니다.");
        }

        String token = jwtProvider.createToken(member.getId());
        return new LoginResponse(token, MemberResponse.from(member));
    }
}