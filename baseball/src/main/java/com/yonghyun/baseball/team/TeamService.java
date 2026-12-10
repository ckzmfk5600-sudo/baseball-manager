package com.yonghyun.baseball.team;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.member.MemberRepository;
import com.yonghyun.baseball.member.MemberResponse;
import com.yonghyun.baseball.member.Role;
import org.springframework.security.crypto.password.PasswordEncoder;
@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teamRepository;
    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public TeamCreateResponse create(TeamCreateRequest request) {
        String code;
        do {
            code = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        } while (teamRepository.existsByInviteCode(code));

        Team team = teamRepository.save(new Team(request.name(), code));
        // 팀을 만든 사람은 자동으로 총무
        Member manager = memberRepository.save(new Member(team, request.managerName(),
                request.backNumber(), Role.MANAGER, request.position()));
        manager.changePin(passwordEncoder.encode(request.pin()));

        return new TeamCreateResponse(TeamResponse.from(team), MemberResponse.from(manager));
    }


    @Transactional(readOnly = true)
    public TeamResponse findByInviteCode(String inviteCode) {
        Team team = teamRepository.findByInviteCode(inviteCode)
                .orElseThrow(() -> new IllegalArgumentException("없는 초대 코드입니다."));
        return TeamResponse.from(team);
    }
}