package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Member;

public interface MemberService {

    Member addMember(Member member);

    List<Member> getAllMembers();

    Member getMemberById(long memberId);

    Member editMember(long memberId, Member newDetail);

    List<Member> getMembersByPhone(String phone);

    List<Member> getMembersByEmail(String email);
}
