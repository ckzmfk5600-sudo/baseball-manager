package com.yonghyun.baseball.game;

import com.yonghyun.baseball.team.Team;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean deadlineReminded;   // 마감 3시간 전 알림을 보냈는지

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(nullable = false)
    private String opponent;          // 상대팀

    @Column(nullable = false)
    private LocalDateTime gameDate;   // 경기 날짜와 시간

    private String place;             // 경기장

    private LocalDateTime voteDeadline;  // 참석 투표 마감

    public Game(Team team, String opponent, LocalDateTime gameDate,
                String place, LocalDateTime voteDeadline) {
        this.team = team;
        this.opponent = opponent;
        this.gameDate = gameDate;
        this.place = place;
        this.voteDeadline = voteDeadline;


    }
    public void update(String opponent, LocalDateTime gameDate,
                       String place, LocalDateTime voteDeadline) {
        this.opponent = opponent;
        this.gameDate = gameDate;
        this.place = place;
        this.voteDeadline = voteDeadline;
        this.deadlineReminded = false;
    }

    public void markDeadlineReminded() {
        this.deadlineReminded = true;
    }
}