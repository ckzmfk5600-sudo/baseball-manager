package com.yonghyun.baseball.push;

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
}