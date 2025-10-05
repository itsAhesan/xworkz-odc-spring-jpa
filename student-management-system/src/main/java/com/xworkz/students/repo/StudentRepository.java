package com.xworkz.students.repo;

import com.xworkz.students.entity.StudentEntity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface StudentRepository {
    void save(StudentEntity entity);

    Optional<StudentEntity> getStudentById(Long i);

    public Boolean updateStudent(Long id, StudentEntity entity);

    Boolean deleteStudent(Long id);

    StudentEntity getStudentByName(String name);

    StudentEntity getStudentBySemester(Integer i);

    StudentEntity getStudentByDob(LocalDate of);

    List<StudentEntity> getStudentListByGender(String male);

    List<StudentEntity> getStudentListByPhone(String male);

    StudentEntity getByEmail(String s);

    StudentEntity getByRegistrationDate(LocalDate of);

    StudentEntity updateStudentDobByPhone(String number, LocalDate of);

    StudentEntity updateStudentPhoneAndFeeBySemester(Integer i, String number, BigDecimal bigDecimal);

    StudentEntity updateStudentGenderByEmail(String s, String female);

    List<String> getAllStudentNames();

    List<Integer> getAllBySemester();

    List<Object> getAllRegistrationDate();

    List<Object[]> getStudentNameAndSemester();

    List<Object[]> getStudentEmailGenderPhone();

    List<Object[]> getStudentSemesterFeeDob();
}
