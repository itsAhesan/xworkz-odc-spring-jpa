package com.xworkz.students.runner;

import com.xworkz.students.service.StudentService;
import com.xworkz.students.service.StudentServiceImpl;

public class StudentDelete {
    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();

        Long id=3L;
        service.deleteStudent(id);
}
}