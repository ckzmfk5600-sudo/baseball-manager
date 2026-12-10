package com.yonghyun.baseball.auth;

import com.yonghyun.baseball.member.MemberResponse;

public record LoginResponse(String token, MemberResponse member) {}