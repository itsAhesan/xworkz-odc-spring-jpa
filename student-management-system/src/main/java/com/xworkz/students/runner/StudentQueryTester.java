package com.xworkz.students.runner;

import com.xworkz.students.entity.StudentEntity;
import com.xworkz.students.service.StudentService;
import com.xworkz.students.service.StudentServiceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class StudentQueryTester {

    public static void main(String[] args) {

        StudentService service = new StudentServiceImpl();

       /* StudentEntity getByName = service.getStudentByName("Ahesan");  //========By Name

        System.out.println("Student found by name " + getByName);*/

       /* StudentEntity getBySemester = service.getStudentBySemester(3);  //========By Semester

        System.out.println("Student found by semester " + getBySemester);*/

        /*StudentEntity getByDob = service.getStudentByDob(LocalDate.of(2001, 11, 11));  //========By dob

        System.out.println("Student found by dob " + getByDob);*/

        /*List<StudentEntity> getByGender =service.getStudentListByGender("male");

        System.out.println("Student found by gender " + getByGender);*/



      /*  List<StudentEntity> getByPhone =service.getStudentListByPhone("1234567890");

       System.out.println("Student found by phone " + getByPhone);

       */
/*
        List<String> entities=service.getAllStudentNames();
        entities.forEach(System.out::println);*/

      /*  List<Integer> allBySemester = service.getAllBySemester();
        allBySemester.forEach(System.out::println);*/



       /* List<Object> allRegistrationDate= service.getAllRegistrationDate();
        allRegistrationDate.forEach(System.out::println);*/

     /*   List<Object[]> nameAndSemester= service.getStudentNameAndSemester();
       // nameAndSemester.forEach(System.out::println);
        nameAndSemester.forEach(System.out::println);

        for(Object[] object:nameAndSemester) {
            System.out.println(object[0]);
            System.out.println(object[1]);
        }*/

        /*List<Object[]> emailGenderPhone = service.getStudentEmailGenderPhone();

        emailGenderPhone.forEach(arr -> {
            String email = (String) arr[0];
            String gender = (String) arr[1];
            String phone = (String) arr[2];

            System.out.println("Email: " + email + ", Gender: " + gender + ", Phone: " + phone);
        });*/

        List<Object[]> nameSemesterFeeDob = service.getStudentSemesterFeeDob();

        for (Object[] obj : nameSemesterFeeDob) {
            Integer semester = (Integer) obj[0];
            BigDecimal fee = (BigDecimal) obj[1];
            LocalDate dob = (LocalDate) obj[2];

            System.out.println("Semester: " + semester + ", Fee: " + fee + ", DOB: " + dob);
        }



       /* nameAndSemester.stream()
                .forEach(s -> System.out.println("Name: " + s.getName() + ", Semester: " + s.getSemester()));
*/


    }
}
