package com.xworkz.runner;


import com.xworkz.entity.Bookentity;
import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

import java.util.List;

public class BookQueryTester {
    public static void main(String[] args) {



        BookService service= new BookServiceImpl();

      /* Bookentity getByBookCatagory = service.getByBookCatagory("www");

       System.out.println("Book found by book catagory " + getByBookCatagory);*/


      /*  Bookentity getByBookAuthor=service.getByBookAuthor("Test");

        System.out.println("Book found by book author " + getByBookAuthor);*/

      /* Bookentity getByBookAvailableCopies= service.getByBookAvailableCopies(50);

       System.out.println("Book found by book available copies " + getByBookAvailableCopies);*/

       /* List<Bookentity> getByBookAvailableCopies= service.ListByBookAvailableCopies(50);         //=====List Data

        System.out.println("Book found by book available copies " + getByBookAvailableCopies);*/

        List<Bookentity> getByBookCatagory = service.getByBookCatagoryList("www");                //List Data

        System.out.println("Book found by book catagory " + getByBookCatagory);




    }


}
