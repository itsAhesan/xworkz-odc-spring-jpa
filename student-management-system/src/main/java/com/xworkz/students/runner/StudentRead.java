package com.xworkz.students.runner;

import com.xworkz.students.entity.StudentEntity;
import com.xworkz.students.service.StudentService;
import com.xworkz.students.service.StudentServiceImpl;

import java.util.Optional;

public class StudentRead {
    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();

        Optional<StudentEntity> student = service.getStudentById(1L);

        System.out.println("Read Success");
        System.out.println(student);


    }

}
