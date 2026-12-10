package com.yonghyun.baseball.member;

import jakarta.validation.constraints.NotBlank;

public record MemberJoinRequest(
        @NotBlank(message = "초대 코드를 입력하세요") String inviteCode,
        @NotBlank(message = "이름을 입력하세요") String name,
        Integer backNumber,
        String position
) {}