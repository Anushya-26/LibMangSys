package com.lib.dao.impl;

import com.lib.config.HbmConfig;
import com.lib.dao.BookDao;
import com.lib.enums.BookStatus;
import com.lib.enums.Genre;
import com.lib.model.Author;
import com.lib.model.Book;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {
    private final SessionFactory sessionFactory;
    public BookDaoImpl() {
        sessionFactory = HbmConfig.getSessionFactory();
    }

    @Override
    public void save(Book book) {
        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(book);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null)
                transaction.rollback();
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public Book findById(long id) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Book book = session.find(Book.class, id);
            transaction.commit();
            return book;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException("Book with id " + id + " not found");
        }
    }

    @Override
    public List<Book> findAll() {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Query<Book> query =session.createQuery("from Book", Book.class);
            List<Book> books = query.list();
            transaction.commit();
            return books;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void delete(long id) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Book book = session.find(Book.class, id);
            if (book != null) {
                session.remove(book);
                transaction.commit();
                return;
            }
            transaction.rollback();
            throw new RuntimeException("Invalid id");
        }
    }

    @Override
    public Book update(Book book) {
            Transaction transaction = null;
            try(Session session = sessionFactory.openSession()) {
                transaction = session.beginTransaction();
                session.merge(book);
                transaction.commit();
            }
            return book;

    }

    @Override
    public List<Book> findBooksByAuthor(long id) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Query<Book> query = session.createQuery("from Book b where b.author.id = :id", Book.class);
            query.setParameter("id", id);
            List<Book> books = query.list();
            transaction.commit();
            return books;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Book> findBooksBorrowedByMember(long id) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            Query<Book> query = session.createQuery("from Book b where b.borrowedBy.id = :id", Book.class);
            query.setParameter("id", id);
            List<Book> books = query.list();
            transaction.commit();
            return books;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<Book> filterBookByGenreOrStatus(Genre genre, BookStatus bookStatus) {
        try(Session session = sessionFactory.openSession()) {
            CriteriaBuilder criteriaBuilder = session.getCriteriaBuilder();
            CriteriaQuery<Book> criteriaQuery = criteriaBuilder.createQuery(Book.class);
            Root<Book> root = criteriaQuery.from(Book.class);
            List<Predicate> predicates = new ArrayList<>();
            if(genre != null)
                predicates.add(criteriaBuilder.equal(root.get("genre"), genre));
            if(bookStatus != null)
                predicates.add(criteriaBuilder.equal(root.get("bookStatus"), bookStatus));
            criteriaQuery.where(predicates.toArray(Predicate[]::new));
            Query<Book> query = session.createQuery(criteriaQuery);
            List<Book> list = query.list();
            return list;
        }
    }


}
