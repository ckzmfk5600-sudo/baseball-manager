package com.yonghyun.baseball.auth;

import com.yonghyun.baseball.common.ForbiddenException;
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

    @Transactional
    public void changePin(Member me, PinChangeRequest request) {
        // 트랜잭션 안에서 다시 조회해야 변경 감지로 저장돼요
        Member member = memberRepository.findById(me.getId())
                .orElseThrow(() -> new IllegalArgumentException("없는 팀원입니다."));

        if (member.getPinHash() == null
                || !passwordEncoder.matches(request.currentPin(), member.getPinHash())) {
            throw new IllegalArgumentException("현재 PIN이 맞지 않습니다.");
        }
        member.changePin(passwordEncoder.encode(request.newPin()));
    }

    @Transactional
    public void resetPin(Long memberId, Member me) {
        Member target = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("없는 팀원입니다."));

        if (!me.isManager() || !me.isSameTeam(target.getTeam().getId())) {
            throw new ForbiddenException("총무만 팀원 PIN을 초기화할 수 있어요.");
        }
        target.changePin(null);   // 비워두면 다음 로그인 때 새로 설정
    }
}