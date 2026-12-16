package com.yonghyun.baseball.member;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {
    List<Member> findByTeamId(Long teamId);
    // 팀원 중에서 해당 회비 납부 기록이 없는 사람
    @Query("""
            select m from Member m
            where m.team.id = :teamId
              and not exists (
                  select p from Payment p
                  where p.fee.id = :feeId and p.member = m 
              )
            """)
    List<Member> findUnpaidMembers(@Param("teamId") Long teamId, @Param("feeId") Long feeId);
    boolean existsByTeamIdAndName(Long teamId, String name);

    List<Member> findAllByFcmToken(String fcmToken);
}
