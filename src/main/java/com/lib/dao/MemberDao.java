package com.lib.dao;

import com.lib.model.Book;
import com.lib.model.Member;

import java.util.List;

public interface MemberDao {
    void save(Member member);
    Member findById(long mId);
    List<Member> findAll();
    void delete(long mId);
    Member update(Member member);
}
