package com.xworkz.students.runner;

import com.xworkz.students.entity.StudentEntity;
import com.xworkz.students.service.StudentService;
import com.xworkz.students.service.StudentServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StudentSave {
    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();

        StudentEntity entity = new StudentEntity();
        entity.setName("Dinesh");
        entity.setEmail("dinesh211@gmail.com");
        entity.setDob(LocalDate.of(2001, 11, 11));
        entity.setGender("Male");
        entity.setPhone("1234567890");
        entity.setRegistrationDate(LocalDate.now());
        entity.setFee(new BigDecimal(8000));
        entity.setSemester(1);

       // service.validate(entity);

        service.saveStudent(entity);

        System.out.println("Save Success");



    }


}
