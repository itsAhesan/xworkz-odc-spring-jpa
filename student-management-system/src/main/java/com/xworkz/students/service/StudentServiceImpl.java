package com.xworkz.students.service;

import com.xworkz.students.entity.StudentEntity;
import com.xworkz.students.repo.StudentRepository;
import com.xworkz.students.repo.StudentRepositoryImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class StudentServiceImpl implements StudentService {
    @Override
    public List<Object[]> getStudentSemesterFeeDob() {

        List<Object[]> studentSemesterFeeDob = repo.getStudentSemesterFeeDob();
        if (studentSemesterFeeDob != null) {
            return studentSemesterFeeDob;
        }

        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getStudentEmailGenderPhone() {

        List<Object[]> studentEmailGenderPhone = repo.getStudentEmailGenderPhone();

        if (studentEmailGenderPhone != null) {
            return studentEmailGenderPhone;
        }

        return Collections.emptyList();
    }

    @Override
    public List<Integer> getAllBySemester() {

        List<Integer> allBySemester = repo.getAllBySemester();
        if (allBySemester != null) {
            return allBySemester;
        }
        return Collections.emptyList();
    }

    @Override
    public List<Object> getAllRegistrationDate() {

        List<Object> all=repo.getAllRegistrationDate();
        if (all != null) {
            return all;
        }


        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getStudentNameAndSemester() {

        List<Object[]> nameAndSemester = repo.getStudentNameAndSemester();

        if(nameAndSemester!=null){
            return nameAndSemester;
        }

        return Collections.emptyList();
    }

    @Override
    public List<String> getAllStudentNames() {

        List<String> allStudentNames = repo.getAllStudentNames();
        if (allStudentNames != null) {
            return allStudentNames;
        }


        return Collections.emptyList();
    }

    @Override
    public List<StudentEntity> getStudentListByGender(String male) {

        if (male == null) {
            System.out.println("Gender is null");
        } else {
            List<StudentEntity> studentListByGender = repo.getStudentListByGender(male);
            return studentListByGender;
        }


        return Collections.emptyList();
    }

    @Override
    public List<StudentEntity> getStudentListByPhone(String male) {

        if (male == null) {
            System.out.println("Phone is null");
        } else {
            List<StudentEntity> studentListByPhone = repo.getStudentListByPhone(male);
            return studentListByPhone;
        }


        return Collections.emptyList();
    }

    @Override
    public StudentEntity getByEmail(String s) {

        if (s == null) {
            System.out.println("Email is null");
        } else {
            StudentEntity studentByEmail = repo.getByEmail(s);
            return studentByEmail;
        }

        return null;
    }

    @Override
    public StudentEntity getByRegistrationDate(LocalDate of) {

        if (of == null) {
            System.out.println("RegistrationDate is null");
        } else {
            StudentEntity studentByRegistrationDate = repo.getByRegistrationDate(of);
            return studentByRegistrationDate;
        }

        return null;
    }

    @Override
    public StudentEntity updateStudentDobByPhone(String number, LocalDate of) {

        if (number == null) {
            System.out.println("Phone is null");
        } else {
            StudentEntity studentDobByPhone = repo.updateStudentDobByPhone(number, of);
            return studentDobByPhone;
        }


        return null;
    }

    @Override
    public StudentEntity updateStudentPhoneAndFeeBySemester(Integer i, String number, BigDecimal bigDecimal) {

        if (i == 0) {
            System.out.println("Semester is 0");
        } else {
            StudentEntity studentPhoneAndFeeBySemester = repo.updateStudentPhoneAndFeeBySemester(i, number, bigDecimal);
            return studentPhoneAndFeeBySemester;
        }


        return null;
    }

    @Override
    public StudentEntity updateStudentGenderByEmail(String s, String female) {

        if (female == null) {
            System.out.println("Gender is null");
        } else {
            StudentEntity studentGenderByEmail = repo.updateStudentGenderByEmail(s, female);
            return studentGenderByEmail;
        }


        return null;
    }

    StudentRepository repo = new StudentRepositoryImpl();

    public Boolean validate(StudentEntity entity) {

        if (entity == null) {
            System.out.println("Entity is null");
        } else {
            System.out.println("Entity is not null");
        }

        if (entity.getName() == null) {
            System.out.println("Name is null");
        } else {
            System.out.println("Name is not null");
        }

        if (entity.getEmail() == null) {
            System.out.println("Email is null");
        } else {
            System.out.println("Email is not null");
        }

        if (entity.getPhone() == null) {
            System.out.println("Phone is null");
        } else {
            System.out.println("Phone is not null");
        }

        if (entity.getDob() == null) {
            System.out.println("Dob is null");
        } else {
            System.out.println("Dob is not null");
        }
        if (entity.getRegistrationDate() == null) {
            System.out.println("RegistrationDate is null");
        } else {
            System.out.println("RegistrationDate is not null");
        }
        if (entity.getFee() == null) {
            System.out.println("Fee is null");
        } else {
            System.out.println("Fee is not null");
        }
        if (entity.getSemester() == null) {
            System.out.println("Semester is null");
        } else {
            System.out.println("Semester is not null");
        }

        if (entity.getGender() == null) {
            System.out.println("Gender is null");
        } else {
            System.out.println("Gender is not null");
        }


        return false;
    }

    @Override
    public void saveStudent(StudentEntity entity) {

        validate(entity);
        repo.save(entity);

    }

    @Override
    public Optional<StudentEntity> getStudentById(Long i) {


        return repo.getStudentById(i);
    }

    @Override
    public void updateStudent(Long id, StudentEntity entity) {

        if (id == null) {
            System.out.println("Id is null");
        } else {
            if (entity == null) {
                System.out.println("Entity is null");
            } else {

                Boolean updateStudent = repo.updateStudent(id, entity);

                if (updateStudent) {
                    System.out.println("Update Success");
                } else {
                    System.out.println("Update Failed");
                }


            }
        }


    }

    @Override
    public void deleteStudent(Long id) {

        if (id == null) {
            System.out.println("Id is null");
        } else {
            //   repo.getStudentById(id);
            Boolean student = repo.deleteStudent(id);

            if (student) {
                System.out.println("Delete Success");
            } else {
                System.out.println("Delete Failed");
            }


        }

    }

    @Override
    public StudentEntity getStudentByName(String name) {

        if (name == null) {
            System.out.println("Name is null");
        } else {
            StudentEntity studentByName = repo.getStudentByName(name);

            if (studentByName != null) {
                return studentByName;
            }


        }

        return null;

    }

    @Override
    public StudentEntity getStudentBySemester(Integer i) {

        if (i == 0) {
            System.out.println("Semester is 0");

        } else {
            StudentEntity studentBySemester = repo.getStudentBySemester(i);

            if (studentBySemester != null) {
                return studentBySemester;
            }


        }


        return null;
    }

    @Override
    public StudentEntity getStudentByDob(LocalDate of) {


        if (of == null) {
            System.out.println("Dob is null");


        } else {
            StudentEntity studentByDob = repo.getStudentByDob(of);

            if (studentByDob != null) {
                return studentByDob;
            }


        }


        return null;
    }
}
