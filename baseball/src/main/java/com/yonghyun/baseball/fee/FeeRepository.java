package com.yonghyun.baseball.fee;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FeeRepository extends JpaRepository<Fee, Long> {
    List<Fee> findByTeamIdOrderByYearMonthDesc(Long teamId);
    boolean existsByTeamIdAndYearMonth(Long teamId, String yearMonth);
}