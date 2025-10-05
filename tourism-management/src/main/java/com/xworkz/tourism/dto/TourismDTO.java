package com.xworkz.tourism.dto;

import lombok.Data;
import org.springframework.stereotype.Component;

import javax.persistence.Column;
import java.math.BigDecimal;

@Data
public class TourismDTO {


    private Long id;

    private String touristName;

    private String destination;

    private int days;

    private double fee;

    private int personCount;

}
