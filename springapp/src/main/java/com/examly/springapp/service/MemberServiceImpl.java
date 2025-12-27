package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Member;
import com.examly.springapp.repository.MemberRepo;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepo memberRepo;

    @Override
    public Member addMember(Member member) {
        return memberRepo.save(member);
    }

    @Override
    public List<Member> getAllMembers() {
        return memberRepo.findAll();
    }

    @Override
    public Member getMemberById(long memberId) {
        return memberRepo.findById(memberId).orElse(null);
    }

    @Override
    public Member editMember(long memberId, Member newDetail) {

        Member existing = memberRepo.findById(memberId).orElse(null);

        if (existing == null) {
            return null;
        }

        existing.setName(newDetail.getName());
        existing.setPhone(newDetail.getPhone());
        existing.setEmail(newDetail.getEmail());

        return memberRepo.save(existing);
    }

    @Override
    public List<Member> getMembersByPhone(String phone) {
        return memberRepo.findByPhone(phone);
    }
    @Override
    public List<Member> getMembersByEmail(String email) {
        return memberRepo.findByEmail(email);
    }


}
