package com.yonghyun.baseball.member;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/members")
    public MemberResponse join(@RequestBody MemberJoinRequest request) {
        return memberService.join(request);
    }

    @GetMapping("/teams/{teamId}/members")
    public List<MemberResponse> findByTeam(@PathVariable Long teamId) {
        return memberService.findByTeam(teamId);
    }

    @DeleteMapping("/members/{memberId}")
    public void delete(@PathVariable Long memberId) {
        memberService.delete(memberId);
    }
}