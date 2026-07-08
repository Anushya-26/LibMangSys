package com.lib.service;

import com.lib.dao.BookDao;
import com.lib.dao.impl.BookDaoImpl;
import com.lib.enums.BookStatus;
import com.lib.enums.Genre;
import com.lib.model.Book;

import java.util.List;

public class BookService {
    BookDao bookDao = new BookDaoImpl();
    public void save(Book book) {
        bookDao.save(book);
    }

    public Book findById(long id) {
        return bookDao.findById(id);
    }

    public List<Book> findAll() {
        return bookDao.findAll();
    }

    public void delete(long id) {
        bookDao.delete(id);
    }

    public List<Book> findBooksByAuthor(long id) {
        return bookDao.findBooksByAuthor(id);
    }

    public List<Book> findBooksBorrowedByMember(long id) {
        return bookDao.findBooksBorrowedByMember(id);
    }

    public List<Book> filterBookByGenreOrStatus(Genre genre, BookStatus status) {
        return bookDao.filterBookByGenreOrStatus(genre, status);
    }

    public Book update(Book book) {
        return bookDao.update(book);
    }
}
