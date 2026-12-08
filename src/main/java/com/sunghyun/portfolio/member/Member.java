package com.sunghyun.portfolio.member;

import lombok.Data;

@Data
public class Member {
    private String memberId;
    private String memberPw;
    private String memberName;
    private String memberRole;   // USER / ADMIN

    public boolean isAdmin() { return "ADMIN".equals(memberRole); }
}
