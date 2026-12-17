package com.yonghyun.baseball;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import java.util.TimeZone;

@EnableScheduling
@SpringBootApplication
public class BaseballApplication {

	public static void main(String[] args) {
		// 서버가 어느 나라에 있든 한국 시간 기준으로 동작
		TimeZone.setDefault(TimeZone.getTimeZone("Asia/Seoul"));
		SpringApplication.run(BaseballApplication.class, args);
	}
}