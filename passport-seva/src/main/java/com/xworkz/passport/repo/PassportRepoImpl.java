package com.xworkz.passport.repo;

import com.xworkz.passport.entity.PassportEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.*;
import java.util.Collections;
import java.util.List;

@Repository
public class PassportRepoImpl implements PassportRepo {

  @Autowired
  EntityManagerFactory emf;



  @Override
  public List<PassportEntity> searchUniversal(String keyword) {

    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();
      transaction.begin();
      List<PassportEntity> result =
          manager
              .createNamedQuery("searchUniversal", PassportEntity.class)
              .setParameter("keyword", "%" + keyword + "%")
              .getResultList();
      transaction.commit();
      return result;
    } catch (Exception e) {
      transaction.rollback();
      e.printStackTrace();
      return Collections.emptyList();
    } finally {
      if (manager != null) {
        manager.close();
      }
    }
  }

  @Override
  public boolean deletePassport(Integer id) {

    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();
      transaction.begin();

      int i = manager.createNamedQuery("deleteById").setParameter("id", id).executeUpdate();

      transaction.commit();

      if (i > 0) {
        return true;
      }

    } catch (Exception e) {
      transaction.rollback();
      e.printStackTrace();
      return false;
    } finally {
      if (manager != null) {
        manager.close();
      }
    }

    return false;
  }

  @Override
  public PassportEntity viewPassport(Integer id) {

    EntityManager manager = null;

    try {
      manager = emf.createEntityManager();
      PassportEntity result = manager.find(PassportEntity.class, id);
      return result;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      if (manager != null) {
        manager.close();
      }
    }
  }

  @Override
  public PassportEntity editByIdQuery(Integer id) {

    EntityManager manager = null;

    try {
      manager = emf.createEntityManager();
      PassportEntity result =
          manager
              .createQuery("select e from PassportEntity e where e.id=:id", PassportEntity.class)
              .setParameter("id", id)
              .getSingleResult();
      return result;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      if (manager != null) {
        manager.close();
      }
    }
  }

  @Override
  public Boolean updatePassport(PassportEntity entity) {
    EntityManager manager = null;
    EntityTransaction transaction = null;
    System.out.println("entity ====" + entity);

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();
      transaction.begin();

      int i =
          manager
              .createNamedQuery("updateAllById")
              .setParameter("id", entity.getPassportId())
              .setParameter("loginId", entity.getLoginId())
              .setParameter("password", entity.getPassword())
              .setParameter("confirmPassword", entity.getConfirmPassword())
              .setParameter("hintQuestion", entity.getHintQuestion())
              .setParameter("hintAnswer", entity.getHintAnswer())
              .setParameter("passportOffice", entity.getPassportOffice())
              .setParameter("givenName", entity.getGivenName())
              .setParameter("surname", entity.getSurname())
              .setParameter("dob", entity.getDob())
              .setParameter("emailId", entity.getEmailId())
              .setParameter("phoneNumber", entity.getPhoneNumber())
              .setParameter("loginSameAsEmail", entity.getLoginSameAsEmail())
              .executeUpdate();

      transaction.commit();

      System.out.println("i ====" + i);

      if (i > 0) {
        return true;
      }

    } catch (Exception e) {
      transaction.rollback();
      e.printStackTrace();
      return false;
    } finally {
      if (manager != null) {
        manager.close();
      }
    }
    return false;
  }

 // private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("xworkz");

  @Override
  public Boolean savePassport(PassportEntity passportEntity) {

    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();
      transaction.begin();
      manager.persist(passportEntity);
      transaction.commit();
      return true;
    } catch (Exception e) {
      transaction.rollback();
      e.printStackTrace();
      return false;
    } finally {
      if (manager != null) {
        manager.close();
      }
    }
  }

  @Override
  public PassportEntity checkEmail(String entity) {

    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();

      //   Object result = manager.createQuery("select e from PassportEntity e where
      // e.emailId=:emailId").setParameter("emailId", entity).getSingleResult();

      PassportEntity getByEmail =
          manager
              .createQuery(
                  "select e from PassportEntity e where e.emailId=:emailId", PassportEntity.class)
              .setParameter("emailId", entity)
              .getSingleResult();
      System.out.println("Exc ======");

      System.out.println(getByEmail);
      // PassportEntity entity1 = manager.find(PassportEntity.class, );
      return getByEmail;
    } catch (PersistenceException e) {
      System.out.println(" eeee ====");
      // transaction.rollback();
      System.out.println(e.getMessage());
      e.printStackTrace();
      /* if(e.getCause() instanceof javax.persistence.NoResultException){
          System.out.println("No Result Exception");
      }*/
      System.out.println("handled");

      return null;
    } finally {
      if (manager != null) {
        manager.close();
      }
    }
  }

  @Override
  public Boolean checkPhone(String phone) {

    EntityManager manager = null;

    try {
      manager = emf.createEntityManager();
      String result =
          (String)
              manager
                  .createQuery(
                      "select e.phoneNumber from PassportEntity e where e.phoneNumber=:phone")
                  .setParameter("phone", phone)
                  .getSingleResult();
      // Object list = manager.createQuery("select e from PassportEntity e where
      // e.phoneNumber=:phone").setParameter("phone", phone).getSingleResult();

      System.out.println(result);
      return true;
    } catch (Exception e) {
      // e.printStackTrace();
      return false;
    }
  }

  @Override
  public Boolean checkLoginId(String loginId) {

    EntityManager manager = null;

    try {
      manager = emf.createEntityManager();
      Object result =
          manager
              .createQuery("select e from PassportEntity e where e.loginId=:loginId")
              .setParameter("loginId", loginId)
              .getSingleResult();

      System.out.println("result === " + result);
      return true;
    } catch (Exception e) {
      // e.printStackTrace();
      return false;
    }
  }

  @Override
  public List<PassportEntity> viewAllPassports() {
    EntityManager manager = null;

    try {
      manager = emf.createEntityManager();
      List<PassportEntity> result =
          manager.createQuery("select e from PassportEntity e").getResultList();
      return result;
    } catch (Exception e) {
      // e.printStackTrace();
      return Collections.emptyList();
    } finally {
      if (manager != null) {
        manager.close();
      }
    }
  }

/*  public static void closeFactory() {
    if (emf != null && emf.isOpen()) {
      emf.close();
    }
  }*/
}
