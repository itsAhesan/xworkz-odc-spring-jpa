package com.xworkz.runner;

import com.xworkz.entity.Bookentity;
import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

public class BookDelete {
    public static void main(String[] args) {
        Bookentity bookentity=new Bookentity();

        BookService service=new BookServiceImpl();


        service.delete(2L);

        System.out.println("Deleted...");

    }

}
