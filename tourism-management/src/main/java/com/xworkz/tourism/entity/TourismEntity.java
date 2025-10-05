package com.xworkz.tourism.entity;

import lombok.Data;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Data
@Table(name = "tourism_info")
@NamedQueries({
  @NamedQuery(name = "findById", query = "select e  from TourismEntity e where e.id=:id"),
  @NamedQuery(
      name = "updateById",
      query =
          "update TourismEntity set touristName=:touristName,destination=:destination,days=:days,fee=:fee,personCount=:personCount where id=:id"),
  @NamedQuery(name = "deleteById", query = "delete from TourismEntity where id=:id"),
  @NamedQuery(
      name = "searchTourist",
      query = "select e from TourismEntity e where e.touristName=:keyword"),
})
public class TourismEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "tourist_name", nullable = false)
  private String touristName;

  @Column(name = "destination", nullable = false)
  private String destination;

  @Column(name = "days", nullable = false)
  private int days;

  @Column(name = "fee", nullable = false)
  private double fee;

  @Column(name = "person_count", nullable = false)
  private int personCount;
}
