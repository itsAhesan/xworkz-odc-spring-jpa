package com.xworkz.students.repo;

import com.xworkz.students.entity.StudentEntity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class StudentRepositoryImpl implements StudentRepository {
    @Override
    public List<Object[]> getStudentSemesterFeeDob() {

        EntityManager manager = null;
        List<Object[]> studentSemesterFeeDob = null;

        try {
            manager = emf.createEntityManager();
            studentSemesterFeeDob = manager.createNamedQuery("findStudentSemesterFeeDob").getResultList();
        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }

        if (studentSemesterFeeDob != null) {
            return studentSemesterFeeDob;
        }

        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getStudentEmailGenderPhone() {

        EntityManager manager = null;
        List<Object[]> studentEmailGenderPhone = null;

        try {
            manager = emf.createEntityManager();
            studentEmailGenderPhone = manager.createNamedQuery("findStudentEmailGenderPhone").getResultList();
        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return studentEmailGenderPhone;
    }

    @Override
    public List<Object> getAllRegistrationDate() {

        EntityManager manager = null;
        List<Object> studentRegistrationDate = null;

        try {
            manager = emf.createEntityManager();
            studentRegistrationDate = manager.createNamedQuery("findAllRegistrationDate").getResultList();

        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return studentRegistrationDate;
    }

    @Override
    public List<Object[]> getStudentNameAndSemester() {

        EntityManager manager = null;
        List<Object[]> studentNameAndSemester = null;

        try {
            manager = emf.createEntityManager();
            studentNameAndSemester = manager.createNamedQuery("findStudentNameAndSemester").getResultList();
        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return studentNameAndSemester;
    }

    @Override
    public List<Integer> getAllBySemester() {

        EntityManager manager = null;
        List<Integer> studentSemesters = null;

        try {
            manager = emf.createEntityManager();
            studentSemesters = manager.createNamedQuery("findAllBySemester").getResultList();

        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }

        return studentSemesters;
    }

    @Override
    public List<String> getAllStudentNames() {

        EntityManager manager = null;
        List<String> studentNames = null;

        try {
            manager = emf.createEntityManager();
            studentNames = manager.createNamedQuery("findAllStudentName").getResultList();
            // return studentNames;
        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return studentNames;
    }

    @Override
    public StudentEntity updateStudentGenderByEmail(String s, String female) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();
            transaction.begin();

            manager.createNamedQuery("updateGenderByEmail").setParameter("gender", female).setParameter("email", s).executeUpdate();


            transaction.commit();

            Query query = manager.createQuery("SELECT s FROM StudentEntity s WHERE s.email = :email").setParameter("email", s);
            StudentEntity studentEntity = (StudentEntity) query.getSingleResult();
            //  StudentEntity studentEntity = manager.find(StudentEntity.class, s);

           /* Query query = manager.createQuery("SELECT s FROM StudentEntity s WHERE s.gender = :gender").setParameter("gender", female);
            StudentEntity studentEntity = (StudentEntity) query.getSingleResult();*/
            //  StudentEntity studentEntity = manager.find(StudentEntity.class, s);


            return studentEntity;
        } catch (PersistenceException e) {
            e.printStackTrace();
            transaction.rollback();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }

    @Override
    public List<StudentEntity> getStudentListByGender(String male) {

        EntityManager manager = null;
        List<StudentEntity> studentListByGender = null;

        try {

            manager = emf.createEntityManager();
            studentListByGender = manager.createNamedQuery("findByStudentGender", StudentEntity.class).setParameter("gender", male).getResultList();
            return studentListByGender;
        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return Collections.emptyList();
    }

    @Override
    public List<StudentEntity> getStudentListByPhone(String male) {

        EntityManager manager = null;
        List<StudentEntity> studentListByPhone = null;

        try {

            manager = emf.createEntityManager();
            studentListByPhone = manager.createNamedQuery("findByStudentPhone", StudentEntity.class).setParameter("phone", male).getResultList();
            return studentListByPhone;
        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return Collections.emptyList();
    }

    @Override
    public StudentEntity getByEmail(String s) {

        EntityManager manager = null;
        StudentEntity studentByEmail = null;

        try {

            manager = emf.createEntityManager();

            TypedQuery<StudentEntity> studentEntityTypedQuery = manager.createNamedQuery("findByStudentEmail", StudentEntity.class).setParameter("email", s);
            StudentEntity singleResult = studentEntityTypedQuery.getSingleResult();


            return singleResult;

        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }

    @Override
    public StudentEntity getByRegistrationDate(LocalDate of) {

        EntityManager manager = null;
        StudentEntity studentByRegistrationDate = null;

        try {

            manager = emf.createEntityManager();

            TypedQuery<StudentEntity> studentEntityTypedQuery = manager.createNamedQuery("findByStudentRegistrationDate", StudentEntity.class).setParameter("registrationDate", of);
            StudentEntity singleResult = studentEntityTypedQuery.getSingleResult();


            return singleResult;

        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }

    @Override
    public StudentEntity updateStudentDobByPhone(String number, LocalDate of) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {

            manager = emf.createEntityManager();
            transaction = manager.getTransaction();
            transaction.begin();
            manager.createNamedQuery("updateDobByPhone").setParameter("phone", number).setParameter("dob", of).executeUpdate();

            //  studentEntityTypedQuery.executeUpdate();
            transaction.commit();
            TypedQuery<StudentEntity> studentEntityTypedQuery1 = manager.createNamedQuery("findByStudentPhone", StudentEntity.class).setParameter("phone", number);
            StudentEntity singleResult = studentEntityTypedQuery1.getSingleResult();


            return singleResult;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }

    @Override
    public StudentEntity updateStudentPhoneAndFeeBySemester(Integer i, String number, BigDecimal bigDecimal) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();
            transaction.begin();
            manager.createNamedQuery("updateFeeAndPhoneBySemester").setParameter("phone", number).setParameter("fee", bigDecimal).setParameter("semester", i).executeUpdate();
            transaction.commit();
            TypedQuery<StudentEntity> studentEntityTypedQuery = manager.createNamedQuery("findByStudentSemester", StudentEntity.class).setParameter("semester", i);
            StudentEntity singleResult = studentEntityTypedQuery.getSingleResult();
            return singleResult;
        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("x-workz");


    @Override
    public void save(StudentEntity entity) {

        //   EntityManagerFactory emf = null;
        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            //    emf = Persistence.createEntityManagerFactory("x-workz");
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();
            transaction.begin();
            manager.persist(entity);
            transaction.commit();

        } catch (PersistenceException e) {
            e.printStackTrace();
            transaction.rollback();

        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


    }

    @Override
    public Optional<StudentEntity> getStudentById(Long id) {

        EntityManager manager = null;
        StudentEntity entity = null;


        try {
            //      emf = Persistence.createEntityManagerFactory("x-workz");
            manager = emf.createEntityManager();
            entity = manager.find(StudentEntity.class, id);


        } catch (PersistenceException e) {
            e.printStackTrace();


        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }

        if (entity == null) {
            return Optional.empty();
        } else {
            return Optional.of(entity);
        }


    }

    @Override
    public Boolean updateStudent(Long id, StudentEntity entity) {


        EntityManager manger = null;
        EntityTransaction transaction = null;

        try {
            //    emf = Persistence.createEntityManagerFactory("x-workz");
            manger = emf.createEntityManager();
            transaction = manger.getTransaction();

            transaction.begin();
            StudentEntity student = manger.find(StudentEntity.class, id);
            if (student != null) {
                student.setName(entity.getName());
                student.setEmail(entity.getEmail());
                student.setGender(entity.getGender());
                student.setPhone(entity.getPhone());
                student.setDob(entity.getDob());
                student.setRegistrationDate(entity.getRegistrationDate());
                student.setFee(entity.getFee());
                student.setSemester(entity.getSemester());

                manger.merge(student);
                transaction.commit();
                return true;
            } else {
                System.out.println("Id is not found for update");
            }
        } catch (PersistenceException e) {
            System.out.println(e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manger != null) {
                manger.close();
            }
        }


        return false;


    }

    @Override
    public Boolean deleteStudent(Long id) {
        EntityManager manger = null;
        EntityTransaction transaction = null;

        try {
            //    emf = Persistence.createEntityManagerFactory("x-workz");
            manger = emf.createEntityManager();
            transaction = manger.getTransaction();

            transaction.begin();
            StudentEntity student = manger.find(StudentEntity.class, id);
            if (student != null) {
                manger.remove(student);
                transaction.commit();

                return true;
            } else {
                System.out.println("Id is not found for Delete");
            }
        } catch (PersistenceException e) {
            System.out.println(e.getMessage());
            if (transaction != null) {
                transaction.rollback();
            }
        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manger != null) {
                manger.close();
            }
        }


        return false;
    }

    @Override
    public StudentEntity getStudentByName(String name) {
        EntityManager manager = null;
        StudentEntity entity = null;


        try {

            manager = emf.createEntityManager();

            entity = (StudentEntity) manager.createNamedQuery("findByStudentName", StudentEntity.class).setParameter("name", name).getSingleResult();


            return entity;


        } catch (PersistenceException e) {
            e.printStackTrace();


        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }

    @Override
    public StudentEntity getStudentBySemester(Integer semester) {

        EntityManager manager = null;
        StudentEntity entity = null;


        try {

            manager = emf.createEntityManager();

            entity = (StudentEntity) manager.createNamedQuery("findByStudentSemester", StudentEntity.class).setParameter("semester", semester).getSingleResult();


            return entity;


        } catch (PersistenceException e) {
            e.printStackTrace();


        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }

    @Override
    public StudentEntity getStudentByDob(LocalDate of) {


        EntityManager manager = null;
        StudentEntity entity = null;


        try {

            manager = emf.createEntityManager();

            entity = (StudentEntity) manager.createNamedQuery("findByStudentDob", StudentEntity.class).setParameter("dob", of).getSingleResult();


            return entity;


        } catch (PersistenceException e) {
            e.printStackTrace();


        } finally {
            if (emf != null) {
                emf.close();
            }
            if (manager != null) {
                manager.close();
            }
        }


        return null;
    }


}
