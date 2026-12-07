package com.yonghyun.baseball.attendance;

public record AttendanceVoteRequest(Long memberId, AttendanceStatus status) {}