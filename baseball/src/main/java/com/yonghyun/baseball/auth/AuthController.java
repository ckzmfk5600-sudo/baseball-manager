package com.yonghyun.baseball.auth;

import com.yonghyun.baseball.common.LoginMember;
import com.yonghyun.baseball.member.Member;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }

    @PutMapping("/pin")
    public void changePin(@Valid @RequestBody PinChangeRequest request,
                          @LoginMember Member me) {
        authService.changePin(me, request);
    }

    @DeleteMapping("/members/{memberId}/pin")
    public void resetPin(@PathVariable Long memberId, @LoginMember Member me) {
        authService.resetPin(memberId, me);
    }
}