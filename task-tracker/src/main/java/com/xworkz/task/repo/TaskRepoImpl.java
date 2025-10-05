package com.xworkz.task.repo;

import com.xworkz.task.entity.TaskEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Collections;
import java.util.List;

@Repository
public class TaskRepoImpl implements TaskRepo {

    @Autowired
    private EntityManagerFactory emf;

    @Override
    public Boolean deleteById(Long id) {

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

            if (i > 0) {
                return true;
            }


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

        return null;
    }

    @Override
    public Boolean updateById(TaskEntity entity) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();


            int i = manager.createNamedQuery("updateById")
                    .setParameter("id", entity.getId())
                    .setParameter("title", entity.getTitle())
                    .setParameter("description", entity.getDescription())
                    .setParameter("status", entity.getStatus())
                    .setParameter("dueDate", entity.getDueDate())
                    .executeUpdate();
            transaction.commit();

            if (i > 0) {
                return true;
            }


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

        return false;
    }

    @Override
    public TaskEntity getByIdQuery(Long id) {

        EntityManager manager = null;

        try {
            manager = emf.createEntityManager();

            TaskEntity singleResult = manager.createNamedQuery("getByIdQuery", TaskEntity.class).setParameter("id", id).getSingleResult();

            return singleResult;


        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (manager != null) {
                manager.close();
            }
        }


    }

   // private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("x-workz");

    @Override
    public Boolean save(TaskEntity entity) {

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
      /*if (emf != null) {
          emf.close();
      }*/
        }
    }

    @Override
    public List<TaskEntity> findAll() {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();
            transaction.begin();
            List<TaskEntity> list = manager.createQuery("select t from TaskEntity t").getResultList();
            transaction.commit();
            return list;
        } catch (Exception e) {
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            if (manager != null) {
                manager.close();
            }
      /*if (emf != null) {
          emf.close();
      }*/
        }

        return Collections.emptyList();
    }

    @Override
    public TaskEntity getById(Long id) {

        EntityManager manager = null;

        try {
            manager = emf.createEntityManager();
            return manager.find(TaskEntity.class, id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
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
