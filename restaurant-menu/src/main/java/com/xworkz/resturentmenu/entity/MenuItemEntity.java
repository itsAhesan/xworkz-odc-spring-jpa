package com.xworkz.resturentmenu.entity;

import lombok.Data;
import lombok.ToString;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Data
@ToString
@Table(name = "menu_items")
@NamedQueries({
  @NamedQuery(name = "findById", query = "select m from MenuItemEntity m where m.id=:id"),
  @NamedQuery(
      name = "updateById",
      query =
          "update MenuItemEntity m set m.dishName=:dishName,"
              + "m.description=:description,"
              + "m.category=:category,"
              + "m.price=:price "
              + "where m.id=:id"),
  @NamedQuery(name = "deleteById", query = "delete from MenuItemEntity m where m.id=:id"),
  @NamedQuery(
      name = "searchMenuItemsUniversal",
      query =
          "select m from MenuItemEntity m where "
              + "str(m.id) like :keyword or "
              + "m.dishName like :keyword or "
              + "m.description like :keyword or "
              + "m.category like :keyword or "
              + "str(m.price) like :keyword"),
})
public class MenuItemEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "dish_name")
  private String dishName;

  @Column(name = "description")
  private String description;

  @Column(name = "category")
  private String category;

  @Column(name = "price")
  private BigDecimal price;
}
