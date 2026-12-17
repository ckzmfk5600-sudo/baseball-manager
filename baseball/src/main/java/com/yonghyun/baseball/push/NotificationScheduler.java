package com.yonghyun.baseball.push;

import com.yonghyun.baseball.attendance.AttendanceRepository;
import com.yonghyun.baseball.game.Game;
import com.yonghyun.baseball.game.GameRepository;
import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.member.MemberRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificationScheduler {

    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("M/d(E) HH:mm", Locale.KOREAN);
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("a h:mm", Locale.KOREAN);

    private final GameRepository gameRepository;
    private final AttendanceRepository attendanceRepository;
    private final MemberRepository memberRepository;
    private final PushService pushService;

    // 매주 월요일 오전 10시: 이번 주 경기에 아직 투표 안 한 사람에게
    @Scheduled(cron = "0 0 10 * * MON", zone = "Asia/Seoul")
    @Transactional(readOnly = true)
    public void mondayVoteReminder() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime weekEnd = now.toLocalDate().plusDays(7).atStartOfDay();

        for (Game game : gameRepository.findByGameDateBetween(now, weekEnd)) {
            if (game.getVoteDeadline() != null && now.isAfter(game.getVoteDeadline())) continue;
            List<Member> targets = notVoted(game);
            pushService.sendAll(targets, "이번 주 경기 참석 투표 ⚾",
                    game.getGameDate().format(DAY) + " vs " + game.getOpponent() + " 참석 여부를 알려주세요");
            log.info("월요일 투표 알림: gameId={}, {}명", game.getId(), targets.size());
        }
    }

    // 10분마다 확인: 마감이 3시간 안으로 남은 경기 (경기당 한 번만)
    @Scheduled(cron = "0 */10 * * * *", zone = "Asia/Seoul")
    @Transactional
    public void deadlineReminder() {
        LocalDateTime now = LocalDateTime.now();

        for (Game game : gameRepository.findByDeadlineRemindedFalseAndVoteDeadlineBetween(now, now.plusHours(3))) {
            List<Member> targets = notVoted(game);
            pushService.sendAll(targets, "참석 투표가 곧 마감돼요 ⏰",
                    "vs " + game.getOpponent() + " 투표 마감 " + game.getVoteDeadline().format(TIME) + "까지예요");
            game.markDeadlineReminded();   // 다시 안 보내게 표시
            log.info("마감 알림: gameId={}, {}명", game.getId(), targets.size());
        }
    }

    // 그 경기 팀원 중 아직 투표 안 한 사람
    private List<Member> notVoted(Game game) {
        Set<Long> voted = attendanceRepository.findByGameId(game.getId()).stream()
                .map(a -> a.getMember().getId())
                .collect(Collectors.toSet());
        return memberRepository.findByTeamId(game.getTeam().getId()).stream()
                .filter(m -> !voted.contains(m.getId()))
                .toList();
    }
}