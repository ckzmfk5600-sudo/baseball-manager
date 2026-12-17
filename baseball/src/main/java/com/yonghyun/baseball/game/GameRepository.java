package com.yonghyun.baseball.game;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface GameRepository extends JpaRepository<Game, Long> {
    List<Game> findByTeamIdOrderByGameDateAsc(Long teamId);
    List<Game> findByGameDateBetween(LocalDateTime start, LocalDateTime end);

    List<Game> findByDeadlineRemindedFalseAndVoteDeadlineBetween(LocalDateTime start, LocalDateTime end);
}