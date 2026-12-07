package com.yonghyun.baseball.fee;

import java.util.List;

public record FeeStatusResponse(
        String yearMonth,
        int amount,
        int memberCount,
        int paidCount,
        int collectedAmount,   // 걷힌 금액
        int expectedAmount,    // 다 걷으면 되는 금액
        List<String> paid,
        List<String> unpaid
) {}