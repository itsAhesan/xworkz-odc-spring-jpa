package com.xworkz.students.runner;

import com.xworkz.students.entity.StudentEntity;
import com.xworkz.students.service.StudentService;
import com.xworkz.students.service.StudentServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;

public class StudentUpdateQuery {

    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();

     /*  StudentEntity entity = service.updateStudentDobByPhone("1234567890", LocalDate.of(2001, 12, 11));

        System.out.println("Update Success "+entity);*/

       /*StudentEntity entity = service.updateStudentPhoneAndFeeBySemester(2, "9749595959", new BigDecimal(10000));

       System.out.println("Update Success "+entity);*/

        StudentEntity entity =service.updateStudentGenderByEmail("prakash@xworkz", "Female");
        System.out.println("Update Success "+entity);

    }
}
