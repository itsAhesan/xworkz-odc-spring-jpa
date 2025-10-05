package com.xworkz.runner;

import com.xworkz.service.BookService;
import com.xworkz.service.BookServiceImpl;

import java.util.List;

public class BookReadQueryTest {
    public static void main(String[] args) {

        BookService service = new BookServiceImpl();

       /* List<Object[]> list = service.getAllTitleAuthorIsbn();

        for (Object[] objects : list) {
            System.out.println(objects[0]);
            System.out.println(objects[1]);
            System.out.println(objects[2]);
        }*/


        /*List<Object[]> list1 = service.getAllCopiesPublishedDateCategory();

        list1.forEach(arr -> {
            System.out.println("Available Copies: " + arr[0]);
            System.out.println("Published Date: " + arr[1]);
            System.out.println("Category: " + arr[2]);
        });*/




      /*  for (Object[] objects : list1) {
            System.out.println(objects[0]);
            System.out.println(objects[1]);
            System.out.println(objects[2]);
        }
*/
        List<Object[]> list2 = service.getAllAuthorIsbnCatagory();

        list2.forEach(arr -> {
            System.out.println("Author: " + arr[0]);
            System.out.println("ISBN: " + arr[1]);
            System.out.println("Category: " + arr[2]);
        });


    }
}
