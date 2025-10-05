package com.xworkz.runner;

import com.xworkz.entity.Bookentity;
import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

import java.time.LocalDate;

public class BookUpdateQuery {
    public static void main(String[] args) {

        BookService service = new BookServiceImpl();

 /*   Bookentity bookentity =service.updateAvailableCopiesByAuthor("X-Workz", 20);
    System.out.println("Updated copies " + bookentity);*/

       /* Bookentity bookentity =service.updateCatagoryByIsbn("123", "movies");
        System.out.println("Updated copies " + bookentity);*/

        Bookentity bookentity = service.updatePublishedDateByBookTitle("xyz", LocalDate.of(2022, 11, 10));
        System.out.println("Updated copies " + bookentity);

    }
}
