package com.yonghyun.baseball.fee;

import com.yonghyun.baseball.member.MemberResponse;
import java.util.List;

public record FeeStatusResponse(
        String yearMonth,
        int amount,
        int memberCount,
        int paidCount,
        int collectedAmount,
        int expectedAmount,
        List<MemberResponse> paid,
        List<MemberResponse> unpaid
) {}