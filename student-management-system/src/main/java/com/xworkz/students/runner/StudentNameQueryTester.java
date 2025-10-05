package com.xworkz.students.runner;

import com.xworkz.students.entity.StudentEntity;
import com.xworkz.students.service.StudentService;
import com.xworkz.students.service.StudentServiceImpl;

import java.time.LocalDate;

public class StudentNameQueryTester {
    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();


       /* StudentEntity student =service.getByEmail("prakash@xworkz");

        System.out.println("Find By Email=== "+student);*/

        StudentEntity student = service.getByRegistrationDate(LocalDate.of(2025, 8, 3));
        System.out.println("Find By Registration Date=== " + student);

    }
}
