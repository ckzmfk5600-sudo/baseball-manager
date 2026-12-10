package com.yonghyun.baseball.team;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record TeamCreateRequest(
        @NotBlank(message = "팀 이름을 입력하세요") String name,
        @NotBlank(message = "이름을 입력하세요") String managerName,
        Integer backNumber,
        String position,
        @Pattern(regexp = "\\d{4}", message = "PIN은 숫자 4자리예요") String pin
) {}