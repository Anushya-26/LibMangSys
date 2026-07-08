package com.lib.dao;

import com.lib.model.Author;
import com.lib.model.Book;

import java.util.List;

public interface AuthorDao {
    void save(Author author);
    Author findById(long  aId);
    List<Author> findAll();
    void delete(long  aId);

    Author update(Author author);
}
