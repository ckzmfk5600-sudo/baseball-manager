package com.yonghyun.baseball.notice;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NoticeRepository extends JpaRepository<Notice, Long> {
    // 고정 공지 먼저, 그다음 최신순
    List<Notice> findByTeamIdOrderByPinnedDescCreatedAtDesc(Long teamId);
}