package com.yonghyun.baseball.notice;

import com.yonghyun.baseball.common.LoginMember;
import com.yonghyun.baseball.member.Member;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class NoticeController {

    private final NoticeService noticeService;

    @GetMapping("/teams/{teamId}/notices")
    public List<NoticeResponse> findByTeam(@PathVariable Long teamId, @LoginMember Member me) {
        return noticeService.findByTeam(teamId, me);
    }

    @PostMapping("/teams/{teamId}/notices")
    public NoticeResponse create(@PathVariable Long teamId,
                                 @Valid @RequestBody NoticeRequest request,
                                 @LoginMember Member me) {
        return noticeService.create(teamId, request, me);
    }

    @PutMapping("/notices/{noticeId}")
    public NoticeResponse update(@PathVariable Long noticeId,
                                 @Valid @RequestBody NoticeRequest request,
                                 @LoginMember Member me) {
        return noticeService.update(noticeId, request, me);
    }

    @DeleteMapping("/notices/{noticeId}")
    public void delete(@PathVariable Long noticeId, @LoginMember Member me) {
        noticeService.delete(noticeId, me);
    }
}