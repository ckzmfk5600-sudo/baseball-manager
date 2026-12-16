package com.yonghyun.baseball.member;

import com.yonghyun.baseball.common.ForbiddenException;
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

    @Transactional
    public MemberResponse changeRole(Long memberId, RoleChangeRequest request, Member me) {
        Member target = memberRepository.findById(memberId)
                .orElseThrow(() -> new IllegalArgumentException("없는 팀원입니다."));

        if (!me.isManager() || !me.isSameTeam(target.getTeam().getId())) {
            throw new ForbiddenException("총무만 역할을 바꿀 수 있어요.");
        }
        if (target.isManager() || request.role() == Role.MANAGER) {
            throw new IllegalStateException("총무 역할은 바꿀 수 없어요.");
        }
        target.changeRole(request.role());
        return MemberResponse.from(target);
    }

    @Transactional
    public void updateFcmToken(Member me, String token) {
        // 같은 폰으로 다른 팀원 로그인했던 기록이 있으면 그쪽 토큰은 지우기
        memberRepository.findAllByFcmToken(token).forEach(m -> m.updateFcmToken(null));
        Member member = memberRepository.findById(me.getId())
                .orElseThrow(() -> new IllegalArgumentException("없는 팀원입니다."));
        member.updateFcmToken(token);
    }
}