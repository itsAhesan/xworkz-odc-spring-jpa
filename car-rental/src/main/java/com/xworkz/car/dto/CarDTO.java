package com.xworkz.car.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class CarDTO {

  private Long id;
  private String brand;
  private String model;
  private String registrationNumber;
  private Double pricePerDay;
}
