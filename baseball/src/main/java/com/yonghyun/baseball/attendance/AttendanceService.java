package com.yonghyun.baseball.attendance;

import com.yonghyun.baseball.game.Game;
import com.yonghyun.baseball.game.GameRepository;
import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.member.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final GameRepository gameRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public void vote(Long gameId, AttendanceVoteRequest request) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("없는 경기입니다."));
        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new IllegalArgumentException("없는 팀원입니다."));

        // 다른 팀 사람은 투표 불가
        if (!member.getTeam().getId().equals(game.getTeam().getId())) {
            throw new IllegalArgumentException("이 팀의 경기가 아닙니다.");
        }
        // 마감 시간 지나면 투표 불가
        if (game.getVoteDeadline() != null && LocalDateTime.now().isAfter(game.getVoteDeadline())) {
            throw new IllegalStateException("투표가 마감되었습니다.");
        }

        // 이미 투표했으면 변경, 아니면 새로 저장
        attendanceRepository.findByGameIdAndMemberId(gameId, member.getId())
                .ifPresentOrElse(
                        attendance -> attendance.changeStatus(request.status()),
                        () -> attendanceRepository.save(new Attendance(game, member, request.status()))
                );
    }

    @Transactional(readOnly = true)
    public AttendanceSummaryResponse summary(Long gameId) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("없는 경기입니다."));

        List<Attendance> attendances = attendanceRepository.findByGameId(gameId);

        // 상태별로 이름 묶기
        Map<AttendanceStatus, List<String>> byStatus = attendances.stream()
                .collect(Collectors.groupingBy(
                        Attendance::getStatus,
                        Collectors.mapping(a -> a.getMember().getName(), Collectors.toList())));

        // 투표 안 한 사람 = 팀원 전체 - 투표한 사람
        Set<Long> votedIds = attendances.stream()
                .map(a -> a.getMember().getId())
                .collect(Collectors.toSet());
        List<String> notVoted = memberRepository.findByTeamId(game.getTeam().getId()).stream()
                .filter(m -> !votedIds.contains(m.getId()))
                .map(Member::getName)
                .toList();

        List<String> attend = byStatus.getOrDefault(AttendanceStatus.ATTEND, List.of());
        List<String> absent = byStatus.getOrDefault(AttendanceStatus.ABSENT, List.of());
        List<String> undecided = byStatus.getOrDefault(AttendanceStatus.UNDECIDED, List.of());

        return new AttendanceSummaryResponse(attend.size(), absent.size(), undecided.size(),
                attend, absent, undecided, notVoted);
    }
}