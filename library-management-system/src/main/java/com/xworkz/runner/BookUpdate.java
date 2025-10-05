package com.xworkz.runner;

import com.xworkz.entity.Bookentity;
import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

import java.time.LocalDate;

public class BookUpdate {
    public static void main(String[] args) {

        Bookentity bookentity=new Bookentity();

        BookService service=new BookServiceImpl();


        bookentity.setAuthor("lll");
        bookentity.setTitle("ggg");
        bookentity.setIsbn("12");
        bookentity.setPublishedDate(LocalDate.now());
        bookentity.setAvailableCopies(70);
        bookentity.setCategory("jjj");

       service.update(2L,bookentity);

        System.out.println("Updated...");





    }
}
