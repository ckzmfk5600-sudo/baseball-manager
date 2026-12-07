package com.yonghyun.baseball.fee;

public record FeeResponse(Long id, String yearMonth, int amount) {
    public static FeeResponse from(Fee fee) {
        return new FeeResponse(fee.getId(), fee.getYearMonth(), fee.getAmount());
    }
}