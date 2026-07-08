package com.lib.controller;

import com.lib.model.Author;
import com.lib.service.AuthorService;

import java.util.List;

public class AuthorController {
    AuthorService authorService = new AuthorService();
    public void save(Author author) {
        authorService.save(author);
    }
    public Author findById(long aId) {
        return authorService.findById(aId);
    }
    public List<Author> findAll() {
        return authorService.findAll();
    }

    public void delete(long id) {
        authorService.delete(id);
    }

    public Author update(Author author) {
        return authorService.update(author);
    }
}
