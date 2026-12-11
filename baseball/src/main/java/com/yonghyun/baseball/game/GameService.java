package com.yonghyun.baseball.game;

import com.yonghyun.baseball.attendance.AttendanceRepository;
import com.yonghyun.baseball.common.ForbiddenException;
import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.team.Team;
import com.yonghyun.baseball.team.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;
    private final TeamRepository teamRepository;
    private final AttendanceRepository attendanceRepository;

    @Transactional
    public GameResponse create(Long teamId, GameCreateRequest request, Member me) {
        if (!me.isSameTeam(teamId) || !me.isManager()) {
            throw new ForbiddenException("총무만 경기를 등록할 수 있어요.");
        }
        validateDates(request);
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new IllegalArgumentException("없는 팀입니다."));
        Game game = gameRepository.save(new Game(team, request.opponent(),
                request.gameDate(), request.place(), request.voteDeadline()));
        return GameResponse.from(game);
    }

    @Transactional(readOnly = true)
    public List<GameResponse> findByTeam(Long teamId) {
        return gameRepository.findByTeamIdOrderByGameDateAsc(teamId).stream()
                .map(GameResponse::from)
                .toList();
    }

    @Transactional
    public GameResponse update(Long gameId, GameCreateRequest request, Member me) {
        Game game = findForManager(gameId, me);
        validateDates(request);
        game.update(request.opponent(), request.gameDate(),
                request.place(), request.voteDeadline());   // 변경 감지로 자동 저장
        return GameResponse.from(game);
    }

    @Transactional
    public void delete(Long gameId, Member me) {
        Game game = findForManager(gameId, me);
        attendanceRepository.deleteByGameId(gameId);   // 투표 먼저
        gameRepository.delete(game);                   // 그다음 경기
    }

    // 경기를 찾고, 요청한 사람이 그 팀 총무인지 확인
    private Game findForManager(Long gameId, Member me) {
        Game game = gameRepository.findById(gameId)
                .orElseThrow(() -> new IllegalArgumentException("없는 경기입니다."));
        if (!me.isSameTeam(game.getTeam().getId()) || !me.isManager()) {
            throw new ForbiddenException("총무만 경기를 수정·삭제할 수 있어요.");
        }
        return game;
    }

    // 앱에서도 막지만, 서버에서도 한 번 더 확인
    private void validateDates(GameCreateRequest request) {
        if (request.opponent() == null || request.opponent().isBlank()) {
            throw new IllegalArgumentException("상대팀을 입력하세요");
        }
        if (request.gameDate() == null) {
            throw new IllegalArgumentException("경기 날짜를 입력하세요");
        }
        if (request.voteDeadline() != null && request.voteDeadline().isAfter(request.gameDate())) {
            throw new IllegalArgumentException("투표 마감은 경기 시작 전이어야 해요");
        }
    }
}