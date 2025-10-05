package com.xworkz.task.dto;

import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.Date;


@Data
public class TaskDTO {

  private Long id;

  private String title;

  private String description;

  private String status;

  @DateTimeFormat(pattern = "yyyy-MM-dd")
  private Date dueDate;
}
