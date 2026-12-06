package com.yonghyun.baseball.member;

public record MemberJoinRequest(String inviteCode, String name, Integer backNumber, Role role, String position) {}