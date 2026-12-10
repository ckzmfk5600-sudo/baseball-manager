package com.yonghyun.baseball.common;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    public static final String MEMBER_ID = "loginMemberId";
    private final JwtProvider jwtProvider;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String method = request.getMethod();
        String uri = request.getRequestURI();

        // 로그인 없이 허용하는 요청
        if (method.equals("OPTIONS")) return true;
        if (method.equals("POST") && (uri.equals("/api/auth/login")
                || uri.equals("/api/teams") || uri.equals("/api/members"))) return true;
        if (method.equals("GET") && uri.matches("/api/teams/[A-Z0-9]{6}")) return true;
        if (method.equals("GET") && uri.matches("/api/teams/\\d+/members")) return true;

        String header = request.getHeader("Authorization");
        if (header == null || !header.startsWith("Bearer ")) {
            throw new UnauthorizedException("로그인이 필요합니다.");
        }
        try {
            Long memberId = jwtProvider.getMemberId(header.substring(7));
            request.setAttribute(MEMBER_ID, memberId);
            return true;
        } catch (Exception e) {
            throw new UnauthorizedException("로그인이 만료되었거나 올바르지 않습니다.");
        }
    }
}