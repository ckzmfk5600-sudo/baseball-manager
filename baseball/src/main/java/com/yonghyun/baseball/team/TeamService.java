package com.yonghyun.baseball.team;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;

    @Transactional
    public TeamResponse create(TeamCreateRequest request) {
        String code;
        do {
            code = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        } while (teamRepository.existsByInviteCode(code));   // 중복이면 다시 생성

        Team team = teamRepository.save(new Team(request.name(), code));
        return TeamResponse.from(team);
    }

    @Transactional(readOnly = true)
    public TeamResponse findByInviteCode(String inviteCode) {
        Team team = teamRepository.findByInviteCode(inviteCode)
                .orElseThrow(() -> new IllegalArgumentException("없는 초대 코드입니다."));
        return TeamResponse.from(team);
    }
}