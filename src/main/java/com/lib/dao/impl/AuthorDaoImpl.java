package com.lib.dao.impl;

import com.lib.config.HbmConfig;
import com.lib.dao.AuthorDao;
import com.lib.model.Author;
import com.lib.model.Book;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class AuthorDaoImpl implements AuthorDao {
    private final SessionFactory sessionFactory;

    public AuthorDaoImpl() {
        sessionFactory = HbmConfig.getSessionFactory();
    }

    @Override
    public void save(Author author) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(author);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Author findById(long aId) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Author author = session.find(Author.class, aId);
            transaction.commit();
            return author;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Author with id: " + aId + " not found.");
        }
    }

    @Override
    public List<Author> findAll() {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Query<Author> query = session.createQuery("from Author", Author.class);
            List<Author> authors = query.list();
            transaction.commit();
            return authors;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void delete(long aId) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Author author = session.find(Author.class, aId);
            if (author != null) {
                session.remove(author);
                transaction.commit();
                return;
            }
            transaction.rollback();
            throw new RuntimeException("Invalid id");
        }
    }

    @Override
    public Author update(Author author) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.merge(author);
            transaction.commit();
        }
        return author;
    }
}
