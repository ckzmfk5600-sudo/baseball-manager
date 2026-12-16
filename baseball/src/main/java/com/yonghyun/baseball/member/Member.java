package com.yonghyun.baseball.member;

import com.yonghyun.baseball.team.Team;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;



@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Member {

    private String pinHash;   // 암호화된 PIN

    private String fcmToken;   // 이 팀원 폰의 알림 주소

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "team_id", nullable = false)
    private Team team;

    @Column(nullable = false)
    private String name;

    private Integer backNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, columnDefinition = "varchar(20)")
    private Role role;

    private String position;

    public Member(Team team, String name, Integer backNumber, Role role, String position) {
        this.team = team;
        this.name = name;
        this.backNumber = backNumber;
        this.role = role;
        this.position = position;
    }
    public void changePin(String pinHash) {
        this.pinHash = pinHash;
    }

    public boolean isManager() {
        return role == Role.MANAGER;
    }

    public boolean isSameTeam(Long teamId) {
        return team.getId().equals(teamId);
    }

    public void changeRole(Role role) {
        this.role = role;
    }

    public void updateFcmToken(String fcmToken) {
        this.fcmToken = fcmToken;
    }
}