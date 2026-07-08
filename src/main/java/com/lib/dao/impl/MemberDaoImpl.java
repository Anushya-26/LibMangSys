package com.lib.dao.impl;

import com.lib.config.HbmConfig;
import com.lib.dao.MemberDao;
import com.lib.model.Author;
import com.lib.model.Member;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class MemberDaoImpl implements MemberDao {
    private final SessionFactory sessionFactory;

    public MemberDaoImpl() {
        sessionFactory = HbmConfig.getSessionFactory();
    }

    @Override
    public void save(Member member) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(member);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Member findById(long mId) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Member member = session.find(Member.class, mId);
            transaction.commit();
            return member;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Member with id " + mId + " not found");
        }
    }

    @Override
    public List<Member> findAll() {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Query<Member> query = session.createQuery("from Member", Member.class);
            List<Member> members = query.list();
            transaction.commit();
            return members;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void delete(long mId) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Member member = session.find(Member.class, mId);
            if (member != null) {
                session.remove(member);
                transaction.commit();
                return;
            }
            transaction.rollback();
            throw new RuntimeException("Invalid id");
        }
    }

    @Override
    public Member update(Member member) {
            Transaction transaction = null;
            try(Session session = sessionFactory.openSession()) {
                transaction = session.beginTransaction();
                session.merge(member);
                transaction.commit();
            }
            return member;
    }
}
