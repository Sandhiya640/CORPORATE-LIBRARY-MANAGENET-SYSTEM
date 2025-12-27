package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Member;
import com.examly.springapp.service.MemberService;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping
    public ResponseEntity<Member> addMember(@RequestBody Member member) {
        Member saved = memberService.addMember(member);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        return new ResponseEntity<>(memberService.getAllMembers(), HttpStatus.OK);
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<Member> getMemberById(@PathVariable long memberId) {
        Member member = memberService.getMemberById(memberId);
        if (member == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(member, HttpStatus.OK);
    }

    @PutMapping("/{memberId}")
    public ResponseEntity<Member> editMember(
            @PathVariable long memberId,
            @RequestBody Member member) {

        Member updated = memberService.editMember(memberId, member);
        if (updated == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getMembersByPhone(@PathVariable String phone) {

        List<Member> members = memberService.getMembersByPhone(phone);

        if (members.isEmpty()) {
            return new ResponseEntity<>(
                "No member found with phone: " + phone,
                HttpStatus.NO_CONTENT
        );
    }
        return new ResponseEntity<>(members, HttpStatus.OK);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getMembersByEmail(@PathVariable String email) {

    List<Member> members = memberService.getMembersByEmail(email);

    if (members.isEmpty()) {
        return new ResponseEntity<>(
            "No member found with email: " + email,
            HttpStatus.NO_CONTENT
        );
    }

    return new ResponseEntity<>(members, HttpStatus.OK);
    }

}
