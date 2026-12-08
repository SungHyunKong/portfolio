package com.sunghyun.portfolio.member;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface MemberMapper {
    @Select("SELECT * FROM member WHERE member_id = #{memberId}")
    Member findById(String memberId);
}