package com.yonghyun.baseball.member;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record MemberJoinRequest(
        @NotBlank(message = "초대 코드를 입력하세요") String inviteCode,
        @NotBlank(message = "이름을 입력하세요") String name,
        Integer backNumber,
        String position,
        @Pattern(regexp = "\\d{4}", message = "PIN은 숫자 4자리예요") String pin
) {}