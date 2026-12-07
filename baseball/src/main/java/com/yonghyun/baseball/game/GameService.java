package com.yonghyun.baseball.game;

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

    @Transactional
    public GameResponse create(Long teamId, GameCreateRequest request) {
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
}