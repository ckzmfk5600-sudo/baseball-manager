package com.yonghyun.baseball.notice;

import java.time.LocalDateTime;

public record NoticeResponse(Long id, String title, String content, boolean pinned,
                             String authorName, LocalDateTime createdAt, LocalDateTime updatedAt) {
    public static NoticeResponse from(Notice n) {
        return new NoticeResponse(n.getId(), n.getTitle(), n.getContent(), n.isPinned(),
                n.getAuthor().getName(), n.getCreatedAt(), n.getUpdatedAt());
    }
}