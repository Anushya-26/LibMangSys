package com.lib.controller;

import com.lib.enums.BookStatus;
import com.lib.enums.Genre;
import com.lib.model.Book;
import com.lib.service.BookService;

import java.util.List;

public class BookController {
    BookService bookService = new BookService();
    public void save(Book book) {
        bookService.save(book);
    }

    public Book findById(long id) {
        return bookService.findById(id);
    }

    public List<Book> findAll() {
        return bookService.findAll();
    }

    public void delete(long id) {
        bookService.delete(id);
    }

    public List<Book> findBooksByAuthor(long id) {
        return bookService.findBooksByAuthor(id);
    }

    public List<Book> findBooksBorrowedByMember(long id) {
        return bookService.findBooksBorrowedByMember(id);
    }


    public List<Book> filterBookByGenreOrStatus(Genre genre, BookStatus status) {
        return bookService.filterBookByGenreOrStatus(genre, status );
    }

    public Book update(Book book) {
        return bookService.update(book);
    }
}
