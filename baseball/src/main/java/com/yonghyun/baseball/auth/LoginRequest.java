package com.yonghyun.baseball.auth;

public record LoginRequest(Long memberId, String pin) {}