package com.yonghyun.baseball.game;

import java.time.LocalDateTime;

public record GameResponse(Long id, String opponent, LocalDateTime gameDate,
                           String place, LocalDateTime voteDeadline) {
    public static GameResponse from(Game game) {
        return new GameResponse(game.getId(), game.getOpponent(), game.getGameDate(),
                game.getPlace(), game.getVoteDeadline());
    }
}