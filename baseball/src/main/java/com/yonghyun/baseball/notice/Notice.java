package com.yonghyun.baseball.notice;

import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.team.Team;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Notice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Member author;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String content;

    private boolean pinned;   // 상단 고정

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public Notice(Team team, Member author, String title, String content, boolean pinned) {
        this.team = team;
        this.author = author;
        this.title = title;
        this.content = content;
        this.pinned = pinned;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = this.createdAt;
    }

    public void update(String title, String content, boolean pinned) {
        this.title = title;
        this.content = content;
        this.pinned = pinned;
        this.updatedAt = LocalDateTime.now();
    }
}