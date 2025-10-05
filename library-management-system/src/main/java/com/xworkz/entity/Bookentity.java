package com.xworkz.entity;


import lombok.Data;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Data
@Table(name = "books")

@NamedQuery(name = "findByCategory", query = "select b from Bookentity b where b.category=:category")
@NamedQuery(name = "findByAuthor", query = "select b from Bookentity b where b.author=:author")
@NamedQuery(name = "findByAvailableCopies", query = "select b from Bookentity b where b.availableCopies=:availableCopies")

@NamedQuery(name = "findByAvailableCopiesList", query = "select b from Bookentity b where b.availableCopies=:availableCopies")
@NamedQuery(name = "findByCategoryList", query = "select b from Bookentity b where b.category=:category")

@NamedQuery(name = "findByTitle", query = "select b from Bookentity b where b.title=:title")
@NamedQuery(name = "findByIsbn", query = "select b from Bookentity b where b.isbn=:isbn")

@NamedQuery(
        name = "updateAvailableCopiesByAuthor",
        query = "UPDATE Bookentity b SET b.availableCopies = :availableCopies WHERE b.author = :author"
)

@NamedQuery(
        name = "updateCategoryByIsbn",
        query = "UPDATE Bookentity b SET b.category = :category WHERE b.isbn = :isbn"
)
@NamedQuery(
        name = "updatePublishedDateByTitle",
        query = "UPDATE Bookentity b SET b.publishedDate = :publishedDate WHERE b.title = :title"
)

@NamedQuery(
        name = "fetchTitleAuthorIsbn",
        query = "SELECT b.title, b.author, b.isbn FROM Bookentity b"
)
@NamedQuery(
        name = "fetchCopiesDateCategory",
        query = "SELECT b.availableCopies, b.publishedDate, b.category FROM Bookentity b"
)
@NamedQuery(
        name = "fetchAuthorIsbnCategory",
        query = "SELECT b.author, b.isbn, b.category FROM Bookentity b"
)



public class Bookentity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String author;

    @Column(unique = true)
    private String isbn;

    @Column(name = "published_date")
    private LocalDate publishedDate;
    @Column(name = "available_copies")
    private Integer availableCopies;

    private String category;


}
