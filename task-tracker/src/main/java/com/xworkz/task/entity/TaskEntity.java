package com.xworkz.task.entity;


import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@ToString
@Table(name = "tasks")

@NamedQuery(name = "getByIdQuery", query = "select t from TaskEntity t where t.id=:id")

@NamedQuery(name = "updateById", query = "update TaskEntity t set t.title=:title,t.description=:description,t.status=:status,t.dueDate=:dueDate where t.id=:id")

@NamedQuery(name = "deleteById", query = "delete from TaskEntity t where t.id=:id")
public class TaskEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title")
    private String title;

    @Column(name = "description")
    private String description;

    @Column(name = "status")
    private String status;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @Column(name = "due_date")
    private Date dueDate;




}
