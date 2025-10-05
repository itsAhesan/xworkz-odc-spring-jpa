package com.xworkz.repo;

import com.xworkz.entity.Bookentity;
import com.xworkz.service.BookService;

import java.time.LocalDate;
import java.util.List;

public interface BookRepo {
    void save(Bookentity bookentity);

    Bookentity readById(Long l);

    void update(Long l, Bookentity bookentity);

    void delete(Long l);

    Bookentity getByBookCatagory(String abc);

    Bookentity getByBookAuthor(String www);

    Bookentity getByBookAvailableCopies(Integer i);

    List<Bookentity> ListByBookAvailableCopies(Integer i);

    List<Bookentity> getByBookCatagoryList(String www);

    Bookentity getByBookTitle(String abc);

    Bookentity getByIsbn(String number);

    Bookentity updateAvailableCopiesByAuthor(String s, Integer i);

    Bookentity updateCatagoryByIsbn(String s, String www);

    Bookentity updatePublishedDateByBookTitle(String xyz, LocalDate now);

    List<Object[]> getAllTitleAuthorIsbn();

    List<Object[]> getAllCopiesPublishedDateCategory();

    List<Object[]> getAllAuthorIsbnCatagory();
}
