package com.xworkz.runner;


import com.xworkz.entity.Bookentity;
import com.xworkz.repo.BookRepoImpl;
import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

import java.time.LocalDate;

public class BookSave {
    public static void main(String[] args) {

        Bookentity bookentity=new Bookentity();

        BookService service=new BookServiceImpl();

        bookentity.setAuthor("X-Workz");
        bookentity.setTitle("xyz");
        bookentity.setIsbn("123");
        bookentity.setPublishedDate(LocalDate.now());
        bookentity.setAvailableCopies(10);
        bookentity.setCategory("abc");

        service.save(bookentity);

        System.out.println("Saved..");




    }


}
