package com.xworkz.car.repo;

import com.xworkz.car.entity.CarEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Collections;
import java.util.List;

@Repository
public class CarRepoImpl implements CarRepo {

    @Autowired
    private EntityManagerFactory emf;

    @Override
    public List<CarEntity> searchUniversal(String keyword) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();

            List<CarEntity> list = manager.createNamedQuery("searchUniversal", CarEntity.class)
                    .setParameter("keyword","%"+keyword+"%")
                    .getResultList();

            transaction.commit();

            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            if (manager != null) {
                manager.close();
            }
        }



    }

    @Override
    public Boolean delete(Long id) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();

            int i = manager.createNamedQuery("deleteById")
                    .setParameter("id", id)
                    .executeUpdate();

            transaction.commit();

            if (i == 0) {
                return false;
            }

            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (manager != null) {
                manager.close();
            }
        }


    }

    @Override
    public CarEntity getByIdQuery(Long id) {

        EntityManager manager = null;

        try {
            manager = emf.createEntityManager();
            CarEntity carEntity = manager.createNamedQuery("getById", CarEntity.class).setParameter("id", id).getSingleResult();


            return carEntity;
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
    public Boolean update(CarEntity entity) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();

            int i = manager.createNamedQuery("updateById")
                    .setParameter("id", entity.getId())
                    .setParameter("brand", entity.getBrand())
                    .setParameter("model", entity.getModel())
                    .setParameter("registrationNumber", entity.getRegistrationNumber())
                    .setParameter("pricePerDay", entity.getPricePerDay())
                    .executeUpdate();

            transaction.commit();
            if (i == 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            if (manager != null) {
                manager.close();
            }
        }


    }

   // private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("x-workz");

    @Override
    public CarEntity getById(Long id) {

        EntityManager manager = null;

        try {
            manager = emf.createEntityManager();
            return manager.find(CarEntity.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (manager != null) {
                manager.close();
            }
        }

        return null;
    }

    @Override
    public Boolean save(CarEntity entity) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            manager.persist(entity);
            transaction.commit();
            return true;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return false;
        } finally {
            if (manager != null) {
                manager.close();
            }
      /* if (emf != null) {
        emf.close();
      }*/
        }
    }

    @Override
    public List<CarEntity> viewCars() {
        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            List<CarEntity> entities =
                    manager.createQuery("SELECT c FROM CarEntity c", CarEntity.class).getResultList();

            return entities;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
            return Collections.emptyList();
        } finally {
            if (manager != null) {
                manager.close();
            }
      /* if (emf != null) {
        emf.close();
      }*/
        }
    }

 /*   public static void closeFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }*/
}
