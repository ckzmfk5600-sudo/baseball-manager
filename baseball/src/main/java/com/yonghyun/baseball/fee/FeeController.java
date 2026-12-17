package com.yonghyun.baseball.fee;

import com.yonghyun.baseball.common.ForbiddenException;
import com.yonghyun.baseball.common.LoginMember;
import com.yonghyun.baseball.member.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FeeController {

    private final FeeService feeService;

    @PostMapping("/teams/{teamId}/fees")
    public FeeResponse create(@PathVariable Long teamId, @RequestBody FeeCreateRequest request,
                              @LoginMember Member me) {
        if (!me.isSameTeam(teamId) || !me.isManager()) {
            throw new ForbiddenException("총무만 회비를 등록할 수 있어요.");
        }
        return feeService.create(teamId, request);
    }

    @PostMapping("/fees/{feeId}/remind")
    public int remindUnpaid(@PathVariable Long feeId, @LoginMember Member me) {
        return feeService.remindUnpaid(feeId, me);   // 몇 명에게 보냈는지 돌려줌
    }

    @GetMapping("/teams/{teamId}/fees")
    public List<FeeResponse> findByTeam(@PathVariable Long teamId) {
        return feeService.findByTeam(teamId);
    }

    @PostMapping("/fees/{feeId}/payments")
    public void pay(@PathVariable Long feeId, @RequestBody PaymentRequest request,
                    @LoginMember Member me) {
        feeService.checkManager(feeId, me);
        feeService.pay(feeId, request);
    }
    @DeleteMapping("/fees/{feeId}/payments/{memberId}")
    public void cancel(@PathVariable Long feeId, @PathVariable Long memberId,
                       @LoginMember Member me) {
        feeService.checkManager(feeId, me);
        feeService.cancelPayment(feeId, memberId);
    }
    @GetMapping("/fees/{feeId}/status")
    public FeeStatusResponse status(@PathVariable Long feeId) {
        return feeService.status(feeId);
    }
}