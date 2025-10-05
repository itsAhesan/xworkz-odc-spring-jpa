package com.xworkz.runner;

import com.xworkz.entity.Bookentity;
import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

public class BookRead {
    public static void main(String[] args) {



        BookService service=new BookServiceImpl();

        Bookentity bookentity =service.readById(1L);

        System.out.println(bookentity);


    }

}
