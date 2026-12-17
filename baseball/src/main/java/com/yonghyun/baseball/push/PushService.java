package com.yonghyun.baseball.push;

import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.*;
import com.yonghyun.baseball.member.Member;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;

@Slf4j
@Service
public class PushService {

    // 한 명에게 보내기. 실패해도 본 기능(납부 처리 등)은 계속 진행되게 예외를 밖으로 안 던져요
    public void send(Member member, String title, String body) {
        if (member.getFcmToken() == null || FirebaseApp.getApps().isEmpty()) return;

        Message message = Message.builder()
                .setToken(member.getFcmToken())
                .setNotification(Notification.builder().setTitle(title).setBody(body).build())
                .setAndroidConfig(AndroidConfig.builder()
                        .setPriority(AndroidConfig.Priority.HIGH)
                        .setNotification(AndroidNotification.builder()
                                .setChannelId("baseball_alerts")   // 앱에서 만들 "중요 알림" 채널
                                .build())
                        .build())
                .build();
        try {
            FirebaseMessaging.getInstance().send(message);
        } catch (Exception e) {
            log.warn("푸시 실패 memberId={}: {}", member.getId(), e.getMessage());
        }
    }

    public void sendAll(List<Member> members, String title, String body) {
        members.forEach(m -> send(m, title, body));
    }
}