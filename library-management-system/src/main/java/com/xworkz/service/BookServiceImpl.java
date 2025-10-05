package com.xworkz.service;

import com.xworkz.entity.Bookentity;
import com.xworkz.repo.BookRepo;
import com.xworkz.repo.BookRepoImpl;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

public class BookServiceImpl implements BookService {
    @Override
    public List<Object[]> getAllAuthorIsbnCatagory() {

        List<Object[]> list=repo.getAllAuthorIsbnCatagory();
        if(list!=null){
            return list;
        }

        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getAllCopiesPublishedDateCategory() {

        List<Object[]> list=repo.getAllCopiesPublishedDateCategory();
        if(list!=null){
            return list;
        }

        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getAllTitleAuthorIsbn() {


        List<Object[]> list=repo.getAllTitleAuthorIsbn();
        if(list!=null){
            return list;
        }

        return Collections.emptyList();
    }

    @Override
    public Bookentity getByBookTitle(String abc) {

        if(abc==null){
            System.out.println("Book title is null");
        }else{
            return repo.getByBookTitle(abc);
        }


        return null;
    }

    @Override
    public Bookentity getByIsbn(String number) {

        if(number==null){
            System.out.println("Book isbn is null");
        }else{
            return repo.getByIsbn(number);
        }
        return null;
    }

    @Override
    public Bookentity updateAvailableCopiesByAuthor(String s, Integer i) {

        if(i==null){
            System.out.println("Book available copies is null");
        }else{
            return repo.updateAvailableCopiesByAuthor(s,i);
        }

        return null;
    }

    @Override
    public Bookentity updateCatagoryByIsbn(String s, String www) {

        if(s==null){
            System.out.println("Book isbn is null");
        }else{
            return repo.updateCatagoryByIsbn(s,www);
        }


        return null;
    }

    @Override
    public Bookentity updatePublishedDateByBookTitle(String xyz, LocalDate now) {
        if(xyz==null){
            System.out.println("Book title is null");
        }else{
            return repo.updatePublishedDateByBookTitle(xyz,now);
        }


        return null;
    }

    BookRepo repo = new BookRepoImpl();

    public Boolean validate(Bookentity bookentity) {

        if (bookentity.getAuthor() == null) {
            System.out.println("Author is null");
        } else {
            System.out.println("Author is not null");
        }

        if (bookentity.getTitle() == null) {
            System.out.println("Title is null");
        } else {
            System.out.println("Title is not null");
        }

        if (bookentity.getIsbn() == null) {
            System.out.println("Isbn is null");
        } else {
            System.out.println("Isbn is not null");
        }

        if (bookentity.getPublishedDate() == null) {
            System.out.println("PublishedDate is null");
        } else {
            System.out.println("PublishedDate is not null");
        }

        if (bookentity.getAvailableCopies() == null) {
            System.out.println("AvailableCopies is null");
        } else {
            System.out.println("AvailableCopies is not null");
        }

        if (bookentity.getCategory() == null) {
            System.out.println("Category is null");
        } else {
            System.out.println("Category is not null");
        }

        return true;

    }


    @Override
    public void save(Bookentity bookentity) {

        validate(bookentity);

        repo.save(bookentity);
    }

    @Override
    public Bookentity readById(Long l) {

        if (l == null) {
            System.out.println("Id is null");
        } else {


            return repo.readById(l);
        }


        return null;
    }

    @Override
    public void update(Long l, Bookentity bookentity) {

        if (l == null) {
            System.out.println("Id is null");
        } else {
            if (bookentity == null) {
                System.out.println("Bookentity is null");
            } else {
                repo.update(l,bookentity);
            }
        }



    }

    @Override
    public void delete(Long l) {

        if (l == null) {
            System.out.println("Id is null");
        } else {
            repo.delete(l);
        }

    }

    @Override
    public Bookentity getByBookCatagory(String abc) {

        if(abc==null){
            System.out.println("Book catagory is null");
        }else{
            return repo.getByBookCatagory(abc);
        }

        return null;
    }

    @Override
    public Bookentity getByBookAuthor(String www) {

        if(www==null){
            System.out.println("Book author is null");
        }else{
            return repo.getByBookAuthor(www);
        }


        return null;
    }

    @Override
    public Bookentity getByBookAvailableCopies(Integer i) {

        if(i==null){
            System.out.println("Book available copies is null");
        }else{
            return repo.getByBookAvailableCopies(i);
        }
        return null;
    }

    @Override
    public List<Bookentity> ListByBookAvailableCopies(Integer i) {

        if(i==null){
            System.out.println("Book available copies is null");
        }else{
            return repo.ListByBookAvailableCopies(i);
        }

        return Collections.emptyList();
    }

    @Override
    public List<Bookentity> getByBookCatagoryList(String www) {

        if(www==null){
            System.out.println("Book catagory is null");
        }else{
            return repo.getByBookCatagoryList(www);
        }


        return Collections.emptyList();
    }
}
