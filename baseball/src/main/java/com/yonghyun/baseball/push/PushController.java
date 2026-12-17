package com.yonghyun.baseball.push;

import com.yonghyun.baseball.common.ForbiddenException;
import com.yonghyun.baseball.common.LoginMember;
import com.yonghyun.baseball.member.Member;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/push")
@RequiredArgsConstructor
public class PushController {

    private final PushService pushService;

    // 나에게 테스트 알림 보내기
    @PostMapping("/test")
    public void test(@LoginMember Member me) {
        pushService.send(me, "우리 야구단", me.getName() + "님, 알림 테스트예요 ⚾");
    }

    private final NotificationScheduler scheduler;

    @PostMapping("/test-monday")
    public void testMonday(@LoginMember Member me) {
        if (!me.isManager()) throw new ForbiddenException("총무만 실행할 수 있어요.");
        scheduler.mondayVoteReminder();
    }
}