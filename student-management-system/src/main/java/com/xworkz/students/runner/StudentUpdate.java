package com.xworkz.students.runner;

import com.xworkz.students.entity.StudentEntity;
import com.xworkz.students.service.StudentService;
import com.xworkz.students.service.StudentServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StudentUpdate {
    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();

        StudentEntity entity =new StudentEntity();


        entity.setName("Prakash");
        entity.setEmail("prakash@xworkz");
        entity.setDob(LocalDate.of(2003, 12, 22));
        entity.setGender("Male");
        entity.setPhone("8763399228");
        entity.setRegistrationDate(LocalDate.now());
        entity.setFee(new BigDecimal(4000));
        entity.setSemester(3);

        Long id=2L;
        service.updateStudent(id,entity);


    }
}
