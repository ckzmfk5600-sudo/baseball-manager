package com.yonghyun.baseball.notice;

import com.yonghyun.baseball.common.ForbiddenException;
import com.yonghyun.baseball.member.Member;
import com.yonghyun.baseball.member.MemberRepository;
import com.yonghyun.baseball.team.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoticeService {

    private final NoticeRepository noticeRepository;
    private final TeamRepository teamRepository;
    private final MemberRepository memberRepository;

    @Transactional(readOnly = true)
    public List<NoticeResponse> findByTeam(Long teamId, Member me) {
        if (!me.isSameTeam(teamId)) {
            throw new ForbiddenException("우리 팀 공지만 볼 수 있어요.");
        }
        return noticeRepository.findByTeamIdOrderByPinnedDescCreatedAtDesc(teamId).stream()
                .map(NoticeResponse::from)
                .toList();
    }

    @Transactional
    public NoticeResponse create(Long teamId, NoticeRequest request, Member me) {
        if (!me.isSameTeam(teamId) || !me.isManager()) {
            throw new ForbiddenException("총무만 공지를 쓸 수 있어요.");
        }
        Notice notice = noticeRepository.save(new Notice(
                teamRepository.getReferenceById(teamId),
                memberRepository.getReferenceById(me.getId()),
                request.title(), request.content(), request.pinned()));
        return NoticeResponse.from(notice);
    }

    @Transactional
    public NoticeResponse update(Long noticeId, NoticeRequest request, Member me) {
        Notice notice = findForManager(noticeId, me);
        notice.update(request.title(), request.content(), request.pinned());
        return NoticeResponse.from(notice);
    }

    @Transactional
    public void delete(Long noticeId, Member me) {
        noticeRepository.delete(findForManager(noticeId, me));
    }

    private Notice findForManager(Long noticeId, Member me) {
        Notice notice = noticeRepository.findById(noticeId)
                .orElseThrow(() -> new IllegalArgumentException("없는 공지입니다."));
        if (!me.isSameTeam(notice.getTeam().getId()) || !me.isManager()) {
            throw new ForbiddenException("총무만 공지를 수정·삭제할 수 있어요.");
        }
        return notice;
    }
}