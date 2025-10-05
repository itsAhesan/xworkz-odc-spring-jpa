package com.xworkz.resturentmenu.dto;

import lombok.Data;

import javax.persistence.Column;
import java.math.BigDecimal;

@Data
public class MenuItemDTO {

    private Long id;

    private String dishName;

    private String description;

    private String category;

    private BigDecimal price;
}
