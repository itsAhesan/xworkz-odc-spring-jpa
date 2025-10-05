package com.xworkz.car.entity;

import lombok.Data;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Data
@ToString
@Table(name = "cars")
@NamedQueries({
  @NamedQuery(name = "getById", query = "select c from CarEntity c where c.id = :id"),
  @NamedQuery(
      name = "updateById",
      query =
          "update CarEntity c set c.brand=:brand,"
              + "c.model=:model,c.registrationNumber=:registrationNumber,"
              + "c.pricePerDay=:pricePerDay "
              + "where c.id=:id"),
  @NamedQuery(name = "deleteById", query = "delete from CarEntity c where c.id=:id"),
  @NamedQuery(
      name = "searchUniversal",
      query =
          "select c from CarEntity c where "
              + "str(c.id) like :keyword or "
              + "c.brand like :keyword or "
              + "c.model like :keyword or "
              + "c.registrationNumber like :keyword or "
              + "str(c.pricePerDay) like :keyword")
})
public class CarEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String brand;
  private String model;

  @Column(name = "registration_number")
  private String registrationNumber;

  @Column(name = "price_per_day")
  private Double pricePerDay;
}
