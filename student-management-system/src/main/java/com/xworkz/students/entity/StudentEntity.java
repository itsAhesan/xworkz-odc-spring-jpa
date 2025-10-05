package com.xworkz.students.entity;

import lombok.Data;
import lombok.ToString;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "students")
@Data
@ToString
@NamedQuery(name = "findByStudentName", query = "Select a from StudentEntity a where a.name=:name")
@NamedQuery(name = "findByStudentDob", query = "Select a from StudentEntity a where a.dob=:dob")
@NamedQuery(name = "findByStudentSemester", query = "Select a from StudentEntity a where a.semester=:semester")

@NamedQuery(name = "findByStudentGender", query = "Select a from StudentEntity a where a.gender=:gender")
@NamedQuery(name = "findByStudentPhone", query = "Select a from StudentEntity a where a.phone=:phone")
@NamedQuery(name = "findByStudentEmail", query = "Select a from StudentEntity a where a.email=:email")
@NamedQuery(name = "findByStudentRegistrationDate", query = "Select a from StudentEntity a where a.registrationDate=:registrationDate")

@NamedQuery(
        name = "updateDobByPhone",
        query = "UPDATE StudentEntity s SET s.dob = :dob WHERE s.phone = :phone"
)
@NamedQuery(
        name = "updateFeeAndPhoneBySemester",
        query = "UPDATE StudentEntity s SET s.fee = :fee, s.phone = :phone WHERE s.semester = :semester"
)
@NamedQuery(
        name = "updateGenderByEmail",
        query = "UPDATE StudentEntity s SET s.gender = :gender WHERE s.email = :email"
)

@NamedQuery(name = "findAllStudentName", query = "Select a.name from StudentEntity a")

@NamedQuery(name = "findAllBySemester", query = "Select a.semester from StudentEntity a")

@NamedQuery(name = "findAllRegistrationDate", query = "Select a.registrationDate from StudentEntity a")

@NamedQuery(name = "findStudentNameAndSemester", query= "Select a.name, a.semester from StudentEntity a")

@NamedQuery(
        name = "findStudentEmailGenderPhone",
        query = "SELECT a.email, a.gender, a.phone FROM StudentEntity a"
)

@NamedQuery(
        name = "findStudentSemesterFeeDob",
        query = "SELECT a.semester, a.fee, a.dob FROM StudentEntity a"
)

public class StudentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private LocalDate dob;

    private String gender;

    private String phone;

    @Column(name = "registration_date")
    private LocalDate registrationDate;

    @Column(precision = 10, scale = 2)
    private BigDecimal fee;

    private Integer semester;


}
