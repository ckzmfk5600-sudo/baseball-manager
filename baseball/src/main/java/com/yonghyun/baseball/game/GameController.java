package com.yonghyun.baseball.game;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/teams/{teamId}/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;

    @PostMapping
    public GameResponse create(@PathVariable Long teamId,
                               @RequestBody GameCreateRequest request) {
        return gameService.create(teamId, request);
    }

    @GetMapping
    public List<GameResponse> findByTeam(@PathVariable Long teamId) {
        return gameService.findByTeam(teamId);
    }
}