package com.lib;

import com.lib.config.HbmConfig;
import com.lib.controller.AuthorController;
import com.lib.controller.BookController;
import com.lib.controller.EventRegistrationController;
import com.lib.controller.MemberController;
import com.lib.dto.EventRegistrationDto;
import com.lib.enums.BookStatus;
import com.lib.enums.Genre;
import com.lib.enums.MembershipType;
import com.lib.model.Author;
import com.lib.model.Book;
import com.lib.model.EventRegistration;
import com.lib.model.Member;
import org.hibernate.SessionFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class LibSys {
    public static void main(String[] args) {
//        SessionFactory sessionFactory = HbmConfig.getSessionFactory();
//        System.out.println("Hibernate Started");
//        HbmConfig.closeSessionFactory();

        Scanner sc = new Scanner(System.in);
        BookController bookController = new BookController();
        AuthorController authorController = new AuthorController();
        MemberController memberController = new MemberController();
        EventRegistrationController eventRegistrationController = new EventRegistrationController();
        while(true) {
            System.out.println("Welcome to the Library Management System");
            System.out.println("========================================");
            System.out.println("1. Insertion of data");
            System.out.println("2. Fetch information by id");
            System.out.println("3. Find all information");
            System.out.println("4. Update the inserted data");
            System.out.println("5. Delete data by id");
            System.out.println("6. Fetch Books by author id");
            System.out.println("7. Fetch Books Borrowed by members");
            System.out.println("8. Filter based on genre/status");
            System.out.println("9. Fetch event registration by id");
            System.out.println("10. Fetch members not shown in an event");
            System.out.println("0.  Exit");

            System.out.println("Enter the choice of operation: ");
            int choice = sc.nextInt();
            if(choice == 0)
            {
                System.out.println("Exiting.....\nThank you");
                break;
            }
            switch (choice) {
                case 1 -> {
                    System.out.println("Insertion of data");
                    System.out.println("=======================");
                    System.out.println("Choose the option to perform on: ");
                    System.out.println("1. Author");
                    System.out.println("2. Book");
                    System.out.println("3. Member");
                    int n = sc.nextInt();
                    switch (n) {
                        case 1 -> {
                            System.out.println("Enter the following author details");
                            System.out.println("=======================");
                            System.out.println("Name: ");
                            sc.nextLine();
                            String name = sc.nextLine();
                            System.out.println("Country");
                            String country = sc.nextLine();
                            Author author = new Author();
                            author.setName(name);
                            author.setCountry(country);
                            authorController.save(author);
                            System.out.println("Insertion is successful");
                        }

                        case 2 -> {
                            System.out.println("Enter the book details");
                            System.out.println("=======================");

                            System.out.println("Enter the title of the book: ");
                            sc.nextLine();
                            String title = sc.nextLine();

                            System.out.println("Enter the genre: ");
                            Arrays.stream(Genre.values()).forEach(System.out::println);
                            String genre = sc.nextLine();

                            System.out.println("Enter the book status");
                            Arrays.stream(BookStatus.values()).forEach(System.out::println);
                            String bookStatus = sc.nextLine();

                            System.out.println("Enter author id: ");
                            long a_id = sc.nextLong();
                            Author author = authorController.findById(a_id);

                            System.out.println("Enter member id: ");
                            long m_id = sc.nextLong();
                            Member member = memberController.findById(m_id);

                            System.out.println("Enter the published year: ");
                            int year = sc.nextInt();

                            Book book = new Book();
                            book.setTitle(title);
                            book.setGenre(Genre.valueOf(genre));
                            book.setBookStatus(BookStatus.valueOf(bookStatus));
                            book.setAuthor(author);
                            book.setBorrowedBy(member);
                            book.setPublishedYear(year);
                            bookController.save(book);
                            System.out.println("Insertion is successful");
                        }

                        case 3 -> {
                            System.out.println("Enter member detail");
                            System.out.println("====================");
                            System.out.println("Name: ");
                            sc.nextLine();
                            String name = sc.nextLine();
                            System.out.println("Email: ");
                            String email = sc.nextLine();
                            System.out.println("MembershipType:");
                            Arrays.stream(MembershipType.values()).forEach(System.out::println);
                            String type = sc.nextLine();
                            Member member = new Member();
                            member.setEmail(email);
                            member.setName(name);
                            member.setMembershipType(MembershipType.valueOf(type));
                            memberController.save(member);
                        }
                    }

                }

                case 2 -> {
                    System.out.println("Fetch information by id");
                    System.out.println("=======================");
                    System.out.println("Choose the option to perform on: ");
                    System.out.println("1. Author");
                    System.out.println("2. Book");
                    System.out.println("3. Member");
                    int n = sc.nextInt();
                    System.out.println("Enter the id: ");
                    long id = sc.nextLong();
                    switch(n) {
                        case 1 -> {
                            Author author = new Author();
                            author = authorController.findById(id);
                            System.out.println(author);
                        }
                        case 2 -> {
                            Book book = new Book();
                            book = bookController.findById(id);
                            System.out.println(book);
                        }
                        case 3 -> {
                            Member member = new Member();
                            member = memberController.findById(id);
                            System.out.println(member);
                        }
                    }
                }

                case 3 -> {
                    System.out.println("Fetch all information");
                    System.out.println("=======================");

                    System.out.println("Choose the option to perform on: ");
                    System.out.println("1. Author");
                    System.out.println("2. Book");
                    System.out.println("3. Member");
                    int n = sc.nextInt();
                    switch(n) {
                        case 1 -> {
                            List<Author> author = authorController.findAll();
                            author.forEach(System.out::println);
                        }
                        case 2 -> {
                            List<Book> books = bookController.findAll();
                            books.forEach(System.out::println);
                        }
                        case 3 -> {
                            List<Member> member = memberController.findAll();
                            member.forEach(System.out::println);
                        }
                    }

                }

                case 4 -> {
                    System.out.println("Update the inserted data");
                    System.out.println("=======================");

                    System.out.println("Choose the option to perform on: ");
                    System.out.println("1. Author");
                    System.out.println("2. Book");
                    System.out.println("3. Member");
                    int n = sc.nextInt();
                    switch(n) {
                        case 1 -> {
                            System.out.println("Enter the author id to be updated");
                            long id = sc.nextLong();
                            Author author = authorController.findById(id);
                            if(author == null) {
                                System.out.println("Author ID: " + id + " not Found");
                                break;
                            }

                            System.out.println("Enter the updated details: ");
                            System.out.println("Author Name: ");
                            sc.nextLine();
                            String name = sc.nextLine();
                            System.out.println("Author Country");
                            String country = sc.nextLine();
                            author.setName(name);
                            author.setCountry(country);
                            author = authorController.update(author);
                            System.out.println("Updated author detail: ");
                            System.out.println(author);

                        }

                        case 2 -> {
                            System.out.println("Enter the book id to be updated");
                            long id = sc.nextLong();
                            Book book = bookController.findById(id);
                            if(book == null) {
                                System.out.println("Book ID: " + id + " not Found");
                                break;
                            }
                            System.out.println("Enter the updated details");
                            System.out.println("=========================");
                            System.out.println("Enter the title of the book: ");
                            sc.nextLine();
                            String title = sc.nextLine();

                            System.out.println("Enter the genre: ");
                            Arrays.stream(Genre.values()).forEach(System.out::println);
                            String genre = sc.nextLine();

                            System.out.println("Enter the book status");
                            Arrays.stream(BookStatus.values()).forEach(System.out::println);
                            String bookStatus = sc.nextLine();

                            System.out.println("Enter author id: ");
                            long a_id = sc.nextLong();
                            Author author = authorController.findById(id);
                            if(author == null) {
                                System.out.println("Author ID: " + a_id + " not Found");
                                break;
                            }

                            System.out.println("Enter member id: ");
                            long m_id = sc.nextLong();
                            Member member = memberController.findById(m_id);
                            if(member == null) {
                                System.out.println("Member ID: " + m_id + " not Found");
                                break;
                            }

                            System.out.println("Enter the published year: ");
                            int year = sc.nextInt();

                            book.setTitle(title);
                            book.setGenre(Genre.valueOf(genre));
                            book.setBookStatus(BookStatus.valueOf(bookStatus));
                            book.setAuthor(author);
                            book.setBorrowedBy(member);
                            book.setPublishedYear(year);
                            book = bookController.update(book);
                            System.out.println("Updated book details: ");
                            System.out.println(book);
                        }
                        case 3-> {
                            System.out.println("Enter the member id to be updated");
                            long id = sc.nextLong();
                            Member member = memberController.findById(id);
                            if(member == null) {
                                System.out.println("Member ID: " + id + " not Found");
                                break;
                            }
                            System.out.println("Enter member updated detail");
                            System.out.println("=============================");
                            System.out.println("Name: ");
                            sc.nextLine();
                            String name = sc.nextLine();
                            System.out.println("Email: ");
                            String email = sc.nextLine();
                            System.out.println("MembershipType:");
                            Arrays.stream(MembershipType.values()).forEach(System.out::println);
                            String type = sc.nextLine();
                            member.setEmail(email);
                            member.setName(name);
                            member.setMembershipType(MembershipType.valueOf(type));
                            member = memberController.update(member);
                            System.out.println("Updated member details: ");
                            System.out.println(member);
                        }
                    }

                }

                case 5 -> {
                    System.out.println("Delete data by id");
                    System.out.println("Choose the option to perform on: ");
                    System.out.println("1. Author");
                    System.out.println("2. Book");
                    System.out.println("3. Member");
                    int n = sc.nextInt();
                    System.out.println("Enter the id to be deleted: ");
                    long id = sc.nextLong();

                    switch(n) {
                        case 1 -> {
                            try{
                                authorController.delete(id);
                                System.out.println("Deletion successful");
                            } catch (Exception e) {
                                System.out.println("Deletion failed");
                            }
                        }

                        case 2 -> {
                            try{
                                bookController.delete(id);
                                System.out.println("Deletion successful");
                            } catch (Exception e) {
                                System.out.println("Deletion failed");
                            }
                        }

                        case 3 -> {
                            try{
                                memberController.delete(id);
                                System.out.println("Deletion successful");
                            } catch (Exception e) {
                                System.out.println("Deletion failed");
                            }
                        }
                    }

                }

                case 6 -> {
                    System.out.println("Fetch Books by author id");
                    System.out.println("========================");

                    System.out.println("Enter the author id: ");
                    long id = sc.nextLong();
                    List<Book> books = bookController.findBooksByAuthor(id);
                    if(books.isEmpty())
                        System.out.println("No books are found for Author id : " + id);
                    books.forEach(System.out::println);
                }

                case 7 -> {
                    System.out.println("Fetch Books Borrowed by members");
                    System.out.println("================================");

                    System.out.println("Enter member id: ");
                    long id = sc.nextLong();
                    List<Book> books = bookController.findBooksBorrowedByMember(id);
                    if(books.isEmpty())
                        System.out.println("No books are borrowed by Member id : " + id);
                    books.forEach(System.out::println);
                }

                case 8 -> {
                    System.out.println("Filter based on genre/status");
                    System.out.println("Enter the genre: ");
                    Arrays.stream(Genre.values()).forEach(System.out::println);
                    sc.nextLine();
                    String genre = sc.nextLine();
                    System.out.println("Enter the status: ");
                    Arrays.stream(BookStatus.values()).forEach(System.out::println);
                    String status = sc.nextLine();
                    List<Book> list;
                    if(genre.isEmpty() && status.isEmpty())
                        list = bookController.filterBookByGenreOrStatus(null, null);
                    else if (genre.isEmpty())
                        list = bookController.filterBookByGenreOrStatus(null, BookStatus.valueOf(status));
                    else if(status.isEmpty())
                        list = bookController.filterBookByGenreOrStatus(Genre.valueOf(genre), null);
                    else
                        list = bookController.filterBookByGenreOrStatus(Genre.valueOf(genre), BookStatus.valueOf(status));
                    System.out.println(list);
                }

                case 9 -> {
                    System.out.println("Enter the event id: ");
                    long id = sc.nextLong();
                    try {
                        List<EventRegistrationDto> eventRegistrationDto = eventRegistrationController.findRegistrationsForEvent(id);
                        eventRegistrationDto.forEach(System.out::println);
                    }catch(Exception e) {
                        System.out.println(e.getMessage());
                    }
                }

                case 10 -> {
                    System.out.println("Enter the event id: ");
                    long id = sc.nextInt();
                    try {
                        List<EventRegistration> notShown = eventRegistrationController.findNoShowsForEvent(id);
                        notShown.forEach(System.out::println);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                }


            }

        }
    }
}
