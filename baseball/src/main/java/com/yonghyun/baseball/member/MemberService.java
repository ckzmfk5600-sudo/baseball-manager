package com.yonghyun.baseball.member;

import com.yonghyun.baseball.team.Team;
import com.yonghyun.baseball.team.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
@RequiredArgsConstructor
public class MemberService {


    private final MemberRepository memberRepository;
    private final TeamRepository teamRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional
    public MemberResponse join(MemberJoinRequest request) {
        Team team = teamRepository.findByInviteCode(request.inviteCode())
                .orElseThrow(() -> new IllegalArgumentException("없는 초대 코드입니다."));

        if (memberRepository.existsByTeamIdAndName(team.getId(), request.name())) {
            throw new IllegalStateException("이미 같은 이름의 팀원이 있습니다.");
        }

        // 가입은 항상 일반 팀원
        Member member = memberRepository.save(new Member(team, request.name(),
                request.backNumber(), Role.MEMBER, request.position()));
        member.changePin(passwordEncoder.encode(request.pin()));
        return MemberResponse.from(member);

    }

    @Transactional(readOnly = true)
    public List<MemberResponse> findByTeam(Long teamId) {
        return memberRepository.findByTeamId(teamId).stream()
                .map(MemberResponse::from)
                .toList();



    }
    @Transactional
    public void delete(Long memberId) {
        memberRepository.deleteById(memberId);
    }
}