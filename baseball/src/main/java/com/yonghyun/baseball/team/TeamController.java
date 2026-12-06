package com.yonghyun.baseball.team;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping
    public TeamResponse create(@RequestBody TeamCreateRequest request) {
        return teamService.create(request);
    }

    @GetMapping("/{inviteCode}")
    public TeamResponse find(@PathVariable String inviteCode) {
        return teamService.findByInviteCode(inviteCode);
    }
}