package com.yonghyun.baseball.game;

import java.time.LocalDateTime;

public record GameCreateRequest(String opponent, LocalDateTime gameDate,
                                String place, LocalDateTime voteDeadline) {}