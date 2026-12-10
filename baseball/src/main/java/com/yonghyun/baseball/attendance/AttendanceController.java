package com.yonghyun.baseball.attendance;

import com.yonghyun.baseball.common.ForbiddenException;
import com.yonghyun.baseball.common.LoginMember;
import com.yonghyun.baseball.member.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/games/{gameId}/attendances")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PutMapping
    public void vote(@PathVariable Long gameId, @RequestBody AttendanceVoteRequest request,
                     @LoginMember Member me) {
        if (!me.getId().equals(request.memberId())) {
            throw new ForbiddenException("본인 투표만 할 수 있어요.");
        }
        attendanceService.vote(gameId, request);
    }

    @GetMapping
    public AttendanceSummaryResponse summary(@PathVariable Long gameId) {
        return attendanceService.summary(gameId);
    }
}