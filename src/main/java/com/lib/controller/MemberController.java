package com.lib.controller;

import com.lib.model.Member;
import com.lib.service.MemberService;

import java.util.List;

public class MemberController {
    MemberService memberService = new MemberService();
    public void save(Member member) {
        memberService.save(member);
    }
    public Member findById(long aId) {
        return memberService.findById(aId);
    }
    public List<Member> findAll() {
        return memberService.findAll();
    }

    public void delete(long id) {
        memberService.delete(id);
    }

    public Member update(Member member) {
        return memberService.update(member);
    }
}
