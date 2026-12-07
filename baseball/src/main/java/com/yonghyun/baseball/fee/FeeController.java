package com.yonghyun.baseball.fee;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class FeeController {

    private final FeeService feeService;

    @PostMapping("/teams/{teamId}/fees")
    public FeeResponse create(@PathVariable Long teamId, @RequestBody FeeCreateRequest request) {
        return feeService.create(teamId, request);
    }

    @GetMapping("/teams/{teamId}/fees")
    public List<FeeResponse> findByTeam(@PathVariable Long teamId) {
        return feeService.findByTeam(teamId);
    }

    @PostMapping("/fees/{feeId}/payments")
    public void pay(@PathVariable Long feeId, @RequestBody PaymentRequest request) {
        feeService.pay(feeId, request);
    }

    @DeleteMapping("/fees/{feeId}/payments/{memberId}")
    public void cancel(@PathVariable Long feeId, @PathVariable Long memberId) {
        feeService.cancelPayment(feeId, memberId);
    }

    @GetMapping("/fees/{feeId}/status")
    public FeeStatusResponse status(@PathVariable Long feeId) {
        return feeService.status(feeId);
    }
}