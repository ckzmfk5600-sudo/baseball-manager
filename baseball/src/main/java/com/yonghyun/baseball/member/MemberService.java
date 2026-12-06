package com.yonghyun.baseball.member;

import com.yonghyun.baseball.team.Team;
import com.yonghyun.baseball.team.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final TeamRepository teamRepository;

    @Transactional
    public MemberResponse join(MemberJoinRequest request) {
        Team team = teamRepository.findByInviteCode(request.inviteCode())
                .orElseThrow(() -> new IllegalArgumentException("없는 초대 코드입니다."));

        Role role = (request.role() == null) ? Role.MEMBER : request.role();
        Member member = memberRepository.save(
                new Member(team, request.name(), request.backNumber(), role, request.position()));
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