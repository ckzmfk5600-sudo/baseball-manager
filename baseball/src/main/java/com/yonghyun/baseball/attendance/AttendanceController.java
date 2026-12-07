package com.yonghyun.baseball.attendance;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games/{gameId}/attendances")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PutMapping
    public void vote(@PathVariable Long gameId, @RequestBody AttendanceVoteRequest request) {
        attendanceService.vote(gameId, request);
    }

    @GetMapping
    public AttendanceSummaryResponse summary(@PathVariable Long gameId) {
        return attendanceService.summary(gameId);
    }
}