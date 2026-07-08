package com.lib.service;

import com.lib.dao.AuthorDao;
import com.lib.dao.impl.AuthorDaoImpl;
import com.lib.model.Author;

import java.util.List;

public class AuthorService {
    AuthorDao authorDao = new AuthorDaoImpl();
    public void save(Author author) {
        authorDao.save(author);
    }
    public Author findById(long aId) {
        return authorDao.findById(aId);
    }
    public List<Author> findAll() {
        return authorDao.findAll();
    }

    public void delete(long id) {
        authorDao.delete(id);
    }

    public Author update(Author author) {
        return authorDao.update(author);
    }
}
