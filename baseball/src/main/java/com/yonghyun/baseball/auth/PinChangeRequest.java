package com.yonghyun.baseball.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record PinChangeRequest(
        @NotBlank(message = "현재 PIN을 입력하세요") String currentPin,
        @Pattern(regexp = "\\d{4}", message = "새 PIN은 숫자 4자리예요") String newPin
) {}