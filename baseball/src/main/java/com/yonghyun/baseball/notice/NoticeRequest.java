package com.yonghyun.baseball.notice;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record NoticeRequest(
        @NotBlank(message = "제목을 입력하세요") @Size(max = 100, message = "제목은 100자까지예요") String title,
        @NotBlank(message = "내용을 입력하세요") String content,
        boolean pinned
) {}