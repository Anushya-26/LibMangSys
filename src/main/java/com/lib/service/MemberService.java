package com.lib.service;

import com.lib.dao.MemberDao;
import com.lib.dao.impl.MemberDaoImpl;
import com.lib.model.Author;
import com.lib.model.Member;

import java.util.List;

public class MemberService {
    MemberDao memberDao = new MemberDaoImpl();

    public void save(Member member) {
        memberDao.save(member);
    }

    public Member findById(long mId) {
        return memberDao.findById(mId);
    }

    public List<Member> findAll() {
        return memberDao.findAll();
    }


    public void delete(long id) {
        memberDao.delete(id);
    }

    public Member update(Member member) {
        return memberDao.update(member);
    }
}
