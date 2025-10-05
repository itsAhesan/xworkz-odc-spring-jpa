package com.xworkz.tourism.repo;

import com.xworkz.tourism.entity.TourismEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Collections;
import java.util.List;

/*@Repository*/
@Component
public class TourismRepoImpl implements TourismRepo {

  @Autowired
  EntityManagerFactory emf;

    @Override
    public TourismEntity searchTouristUniversal(String keyword) {
        EntityManager em = null;
        EntityTransaction transaction = null;

        try {
            em = emf.createEntityManager();
            transaction = em.getTransaction();

            transaction.begin();

           // TourismEntity singleResult = em.createNamedQuery("searchTouristUniversal", TourismEntity.class).setParameter("keyword", keyword).getSingleResult();
            TourismEntity singleResult = em.createQuery(
                    "SELECT t FROM TourismEntity t " +
                            "WHERE t.touristName LIKE :keyword " +
                            "OR t.id LIKE :keyword " +
                            "OR t.destination LIKE :keyword " +
                            "OR str(t.days) LIKE :keyword " +
                            "OR str(t.fee) LIKE :keyword " +
                            "OR str(t.personCount) LIKE :keyword",
                    TourismEntity.class).setParameter("keyword", "%" + keyword + "%").getSingleResult();

            transaction.commit();
            return singleResult;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }

    }

    @Override
  public Boolean delete(Long id) {

    EntityManager em = null;
    EntityTransaction transaction = null;

    try {
      em = emf.createEntityManager();
      transaction = em.getTransaction();

      transaction.begin();

      int i = em.createNamedQuery("deleteById").setParameter("id", id).executeUpdate();

      transaction.commit();
      return true;

    } catch (Exception e) {
      e.printStackTrace();
      return false;
    } finally {
      if (em != null) {
        em.close();
      }
    }
  }

  @Override
  public TourismEntity searchTourist(String keyword) {
    EntityManager em = null;
    EntityTransaction transaction = null;

    try {
      em = emf.createEntityManager();
      transaction = em.getTransaction();

      transaction.begin();

      Object result =
          em.createNamedQuery("searchTourist").setParameter("keyword", keyword).getSingleResult();

      transaction.commit();
      return (TourismEntity) result;
    } catch (Exception e) {
      e.printStackTrace();
      return null;
    } finally {
      if (em != null) {
        em.close();
      }
    }
  }

  @Override
  public Boolean update(TourismEntity entity) {

    EntityManager em = null;
    EntityTransaction transaction = null;

    try {
      em = emf.createEntityManager();
      transaction = em.getTransaction();

      transaction.begin();

      int i =
          em.createNamedQuery("updateById")
              .setParameter("id", entity.getId())
              .setParameter("days", entity.getDays())
              .setParameter("fee", entity.getFee())
              .setParameter("destination", entity.getDestination())
              .setParameter("personCount", entity.getPersonCount())
              .setParameter("touristName", entity.getTouristName())
              .executeUpdate();
      transaction.commit();
      if (i > 0) {
        return true;
      }

    } catch (Exception e) {
      e.printStackTrace();
    } finally {
      if (em != null) {
        em.close();
      }
    }

    return false;
  }

  @Override
  public TourismEntity findByIdQuery(Long id) {

    EntityManager em = null;
    EntityTransaction transaction = null;

    try {
      em = emf.createEntityManager();

      Object result = em.createNamedQuery("findById").setParameter("id", id).getSingleResult();

      return (TourismEntity) result;

    } catch (Exception e) {
      e.printStackTrace();
    }

    return null;
  }

 // EntityManagerFactory emf = Persistence.createEntityManagerFactory("x-workz");

  @Override
  public Boolean save(TourismEntity entity) {
    EntityManager em = null;
    EntityTransaction transaction = null;

    em = emf.createEntityManager();

    transaction = em.getTransaction();

    transaction.begin();
    em.persist(entity);
    transaction.commit();
    System.out.println("saved");
    return null;
  }

  @Override
  public List<TourismEntity> viewAllEntitys() {
    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();

      List<TourismEntity> entities =
          manager.createQuery("SELECT c FROM TourismEntity c", TourismEntity.class).getResultList();

      System.out.println("entitys ==" + entities);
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

  /* public static void closeFactory() {
    if (emf != null && emf.isOpen()) {
      emf.close();
    }
  }*/
  public TourismEntity getById(Long id) {
    EntityManager manager = null;
    EntityTransaction transaction = null;

    try {
      manager = emf.createEntityManager();
      transaction = manager.getTransaction();

      TourismEntity entity = manager.find(TourismEntity.class, id);

      System.out.println("entitys ==" + entity);
      return entity;
    } catch (Exception e) {
      if (transaction != null && transaction.isActive()) {
        transaction.rollback();
      }
      e.printStackTrace();
      return null;
    } finally {
      if (manager != null) {
        manager.close();
      }
      /* if (emf != null) {
        emf.close();
      }*/
    }
  }
}
