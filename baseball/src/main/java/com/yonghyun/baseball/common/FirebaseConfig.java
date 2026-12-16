package com.yonghyun.baseball.common;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import java.io.FileInputStream;

@Slf4j
@Configuration
public class FirebaseConfig {

    @Value("${firebase.key-path}")
    private String keyPath;

    @PostConstruct
    public void init() {
        if (keyPath == null || keyPath.isBlank()) {
            log.warn("FIREBASE_KEY_PATH가 없어서 푸시 알림을 끈 상태로 시작합니다.");
            return;
        }
        if (!FirebaseApp.getApps().isEmpty()) return;   // 이미 켜져 있으면 패스
        try (FileInputStream key = new FileInputStream(keyPath)) {
            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(GoogleCredentials.fromStream(key))
                    .build();
            FirebaseApp.initializeApp(options);
            log.info("Firebase 연결 완료");
        } catch (Exception e) {
            log.error("Firebase 연결 실패: {}", e.getMessage());
        }
    }
}