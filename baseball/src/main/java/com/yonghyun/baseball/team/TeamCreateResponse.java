package com.yonghyun.baseball.team;

import com.yonghyun.baseball.member.MemberResponse;

public record TeamCreateResponse(TeamResponse team, MemberResponse manager) {}