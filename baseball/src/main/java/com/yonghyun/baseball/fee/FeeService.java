package com.yonghyun.baseball.fee;

import com.yonghyun.baseball.common.ForbiddenException;
import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.member.MemberRepository;
import com.yonghyun.baseball.team.Team;
import com.yonghyun.baseball.team.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import com.yonghyun.baseball.member.MemberResponse;
@Service
@RequiredArgsConstructor
public class FeeService {

    private final FeeRepository feeRepository;
    private final PaymentRepository paymentRepository;
    private final TeamRepository teamRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public FeeResponse create(Long teamId, FeeCreateRequest request) {
        Team team = teamRepository.findById(teamId)
                .orElseThrow(() -> new IllegalArgumentException("없는 팀입니다."));
        if (feeRepository.existsByTeamIdAndYearMonth(teamId, request.yearMonth())) {
            throw new IllegalStateException("이미 등록된 월입니다.");
        }
        Fee fee = feeRepository.save(new Fee(team, request.yearMonth(), request.amount()));
        return FeeResponse.from(fee);
    }

    @Transactional(readOnly = true)
    public List<FeeResponse> findByTeam(Long teamId) {
        return feeRepository.findByTeamIdOrderByYearMonthDesc(teamId).stream()
                .map(FeeResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public void checkManager(Long feeId, Member me) {
        Fee fee = feeRepository.findById(feeId)
                .orElseThrow(() -> new IllegalArgumentException("없는 회비입니다."));
        if (!me.isSameTeam(fee.getTeam().getId()) || !me.isManager()) {
            throw new ForbiddenException("총무만 납부 처리를 할 수 있어요.");
        }
    }

    @Transactional
    public void pay(Long feeId, PaymentRequest request) {
        Fee fee = feeRepository.findById(feeId)
                .orElseThrow(() -> new IllegalArgumentException("없는 회비입니다."));
        Member member = memberRepository.findById(request.memberId())
                .orElseThrow(() -> new IllegalArgumentException("없는 팀원입니다."));

        if (!member.getTeam().getId().equals(fee.getTeam().getId())) {
            throw new IllegalArgumentException("이 팀의 팀원이 아닙니다.");
        }
        if (paymentRepository.existsByFeeIdAndMemberId(feeId, member.getId())) {
            throw new IllegalStateException("이미 납부한 팀원입니다.");
        }
        paymentRepository.save(new Payment(fee, member, fee.getAmount()));
    }

    @Transactional
    public void cancelPayment(Long feeId, Long memberId) {
        Payment payment = paymentRepository.findByFeeIdAndMemberId(feeId, memberId)
                .orElseThrow(() -> new IllegalArgumentException("납부 기록이 없습니다."));
        paymentRepository.delete(payment);
    }

    @Transactional(readOnly = true)
    public FeeStatusResponse status(Long feeId) {
        Fee fee = feeRepository.findById(feeId)
                .orElseThrow(() -> new IllegalArgumentException("없는 회비입니다."));
        Long teamId = fee.getTeam().getId();

        List<Payment> payments = paymentRepository.findByFeeId(feeId);
        List<MemberResponse> paid = payments.stream()
                .map(p -> MemberResponse.from(p.getMember()))
                .toList();
        List<MemberResponse> unpaid = memberRepository.findUnpaidMembers(teamId, feeId).stream()
                .map(MemberResponse::from)
                .toList();

        int memberCount = paid.size() + unpaid.size();
        int collected = payments.stream().mapToInt(Payment::getPaidAmount).sum();

        return new FeeStatusResponse(fee.getYearMonth(), fee.getAmount(), memberCount,
                paid.size(), collected, fee.getAmount() * memberCount, paid, unpaid);
    }
}