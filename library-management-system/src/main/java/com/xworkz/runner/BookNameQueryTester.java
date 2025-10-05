package com.xworkz.runner;

import com.xworkz.entity.Bookentity;
import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

public class BookNameQueryTester {
    public static void main(String[] args) {


        BookService service = new BookServiceImpl();

    /*    Bookentity bookentity = service.getByBookTitle("abc");
        System.out.println("Find by book title===== " + bookentity);*/

        Bookentity bookentity1  =service.getByIsbn("123");

        System.out.println("Find by book isbn===== " + bookentity1);

    }
}
