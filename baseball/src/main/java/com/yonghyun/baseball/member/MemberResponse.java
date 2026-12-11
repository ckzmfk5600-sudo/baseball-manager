package com.yonghyun.baseball.member;



public record MemberResponse(Long id, String name, Integer backNumber, Role role, String position) {
    public static MemberResponse from(Member member) {
        return new MemberResponse(member.getId(), member.getName(),
                member.getBackNumber(), member.getRole(), member.getPosition());
    }
}