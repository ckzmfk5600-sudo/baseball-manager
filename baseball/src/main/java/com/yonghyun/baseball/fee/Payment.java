package com.yonghyun.baseball.fee;

import com.yonghyun.baseball.member.Member;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"fee_id", "member_id"}))
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fee_id", nullable = false)
    private Fee fee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(nullable = false)
    private int paidAmount;

    private LocalDateTime paidAt;

    public Payment(Fee fee, Member member, int paidAmount) {
        this.fee = fee;
        this.member = member;
        this.paidAmount = paidAmount;
        this.paidAt = LocalDateTime.now();
    }
}