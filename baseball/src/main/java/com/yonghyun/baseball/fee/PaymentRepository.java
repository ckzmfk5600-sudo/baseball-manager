package com.yonghyun.baseball.fee;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByFeeId(Long feeId);
    Optional<Payment> findByFeeIdAndMemberId(Long feeId, Long memberId);
    boolean existsByFeeIdAndMemberId(Long feeId, Long memberId);
}