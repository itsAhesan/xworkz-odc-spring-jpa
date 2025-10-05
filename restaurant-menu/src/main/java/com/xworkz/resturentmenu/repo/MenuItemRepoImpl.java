package com.xworkz.resturentmenu.repo;

import com.xworkz.resturentmenu.entity.MenuItemEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Collections;
import java.util.List;

@Repository
public class MenuItemRepoImpl implements MenuItemRepo {

  @Autowired
  private EntityManagerFactory emf;

 // private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("x-workz");



  @Override
  public Boolean deleteById(Long id) {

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
  public MenuItemEntity searchMenuItemsUniversal(String keyword) {

    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();
      transaction.begin();

      MenuItemEntity entity =
          manager
              .createNamedQuery("searchMenuItemsUniversal", MenuItemEntity.class)
              .setParameter("keyword", "%" + keyword + "%")
              .getSingleResult();

      transaction.commit();
      return entity;
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) {
        transaction.rollback();
      }

      e.printStackTrace();
    } finally {
      if (manager != null) {
        manager.close();
      }
    }

    return null;
  }

  @Override
  public Boolean update(MenuItemEntity entity) {

    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();
      transaction.begin();

      int i =
          manager
              .createNamedQuery("updateById")
              .setParameter("id", entity.getId())
              .setParameter("dishName", entity.getDishName())
              .setParameter("description", entity.getDescription())
              .setParameter("category", entity.getCategory())
              .setParameter("price", entity.getPrice())
              .executeUpdate();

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
    }
  }

  @Override
  public List<MenuItemEntity> getAllEntitys() {

    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();
      transaction.begin();
      List<MenuItemEntity> entitys =
          manager.createQuery("select m from MenuItemEntity m").getResultList();
      transaction.commit();
      return entitys;
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) {
        transaction.rollback();
      }
      e.printStackTrace();
    } finally {
      if (manager != null) {
        manager.close();
      }
      /* if (emf != null) {
        emf.close();
      }*/
    }

    return Collections.emptyList();
  }

  @Override
  public MenuItemEntity getById(Long id) {

    EntityManager manager = null;

    try {
      manager = emf.createEntityManager();
      MenuItemEntity entity = manager.find(MenuItemEntity.class, id);
      return entity;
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
  public MenuItemEntity getByIdQuery(Long id) {

    EntityManager manager = null;

    try {
      manager = emf.createEntityManager();

      MenuItemEntity entity =
          manager
              .createNamedQuery("findById", MenuItemEntity.class)
              .setParameter("id", id)
              .getSingleResult();

      return entity;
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
  public Boolean save(MenuItemEntity entity) {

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

 /* public static void closeFactory() {
    if (emf != null && emf.isOpen()) {
      emf.close();
    }
  }*/
}
