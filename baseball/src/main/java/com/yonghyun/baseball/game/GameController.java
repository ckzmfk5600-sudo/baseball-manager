package com.yonghyun.baseball.game;

import com.yonghyun.baseball.common.LoginMember;
import com.yonghyun.baseball.member.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping("/teams/{teamId}/games")
    public GameResponse create(@PathVariable Long teamId,
                               @RequestBody GameCreateRequest request,
                               @LoginMember Member me) {
        return gameService.create(teamId, request, me);
    }

    @GetMapping("/teams/{teamId}/games")
    public List<GameResponse> findByTeam(@PathVariable Long teamId) {
        return gameService.findByTeam(teamId);
    }

    @PutMapping("/games/{gameId}")
    public GameResponse update(@PathVariable Long gameId,
                               @RequestBody GameCreateRequest request,
                               @LoginMember Member me) {
        return gameService.update(gameId, request, me);
    }

    @DeleteMapping("/games/{gameId}")
    public void delete(@PathVariable Long gameId, @LoginMember Member me) {
        gameService.delete(gameId, me);
    }
}