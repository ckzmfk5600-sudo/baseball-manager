package com.yonghyun.baseball.team;

import jakarta.validation.constraints.NotBlank;

public record TeamCreateRequest(
        @NotBlank(message = "팀 이름을 입력하세요") String name,
        @NotBlank(message = "이름을 입력하세요") String managerName,
        Integer backNumber,
        String position
) {}