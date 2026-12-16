package com.yonghyun.baseball.member;

import com.yonghyun.baseball.common.LoginMember;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping("/members")
    public MemberResponse join(@Valid @RequestBody MemberJoinRequest request) {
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

    @PutMapping("/members/{memberId}/role")
    public MemberResponse changeRole(@PathVariable Long memberId,
                                     @RequestBody RoleChangeRequest request,
                                     @LoginMember Member me) {
        return memberService.changeRole(memberId, request, me);
    }

    @PutMapping("/members/me/fcm-token")
    public void updateFcmToken(@RequestBody FcmTokenRequest request, @LoginMember Member me) {
        memberService.updateFcmToken(me, request.token());
    }
}