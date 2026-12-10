package com.yonghyun.baseball.team;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teamService;

    @PostMapping
    public TeamCreateResponse create(@Valid @RequestBody TeamCreateRequest request) {
        return teamService.create(request);
    }

    @GetMapping("/{inviteCode}")
    public TeamResponse find(@PathVariable String inviteCode) {
        return teamService.findByInviteCode(inviteCode);
    }
}