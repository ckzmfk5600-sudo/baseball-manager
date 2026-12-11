package com.yonghyun.baseball.attendance;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Optional<Attendance> findByGameIdAndMemberId(Long gameId, Long memberId);
    List<Attendance> findByGameId(Long gameId);
    void deleteByGameId(Long gameId);
}