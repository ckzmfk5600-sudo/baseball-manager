package com.yonghyun.baseball.fee;

import com.yonghyun.baseball.team.Team;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"team_id", "fee_month"}))
public class Fee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(name = "fee_month", nullable = false)
    private String yearMonth;   // 예: "2026-12"

    @Column(nullable = false)
    private int amount;         // 1인당 회비

    public Fee(Team team, String yearMonth, int amount) {
        this.team = team;
        this.yearMonth = yearMonth;
        this.amount = amount;
    }
}