package com.yonghyun.baseball.attendance;

import java.util.List;

public record AttendanceSummaryResponse(
        int attendCount,
        int absentCount,
        int undecidedCount,
        List<String> attend,
        List<String> absent,
        List<String> undecided,
        List<String> notVoted
) {}