package com.yonghyun.baseball.game;

import com.yonghyun.baseball.common.ForbiddenException;
import com.yonghyun.baseball.common.LoginMember;
import com.yonghyun.baseball.member.Member;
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
                               @RequestBody GameCreateRequest request,
                               @LoginMember Member me) {
        if (!me.isSameTeam(teamId) || !me.isManager()) {
            throw new ForbiddenException("총무만 경기를 등록할 수 있어요.");
        }
        return gameService.create(teamId, request);
    }

    @GetMapping
    public List<GameResponse> findByTeam(@PathVariable Long teamId) {
        return gameService.findByTeam(teamId);
    }
}