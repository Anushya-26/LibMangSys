package com.lib.dao;

import com.lib.enums.BookStatus;
import com.lib.enums.Genre;
import com.lib.model.Book;

import java.util.List;

public interface BookDao {
    void save(Book book);

    Book findById(long id);

    List<Book> findAll();

    void delete(long id);
    Book update(Book book);

    List<Book> findBooksByAuthor(long id);

    List<Book> findBooksBorrowedByMember(long id);

    List<Book> filterBookByGenreOrStatus(Genre genre, BookStatus status);
}
