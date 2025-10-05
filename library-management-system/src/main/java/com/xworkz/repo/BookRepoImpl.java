package com.xworkz.repo;


import com.xworkz.entity.Bookentity;


import javax.persistence.*;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;


public class BookRepoImpl implements BookRepo {
    @Override
    public List<Object[]> getAllAuthorIsbnCatagory() {

        EntityManager manager = null;
        List<Object[]> list = null;

        try {
            manager = emf.createEntityManager();
            list = manager.createNamedQuery("fetchAuthorIsbnCategory").getResultList();

        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }
        if (list != null) {
            return list;
        }


        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getAllCopiesPublishedDateCategory() {

        EntityManager manager = null;
        List<Object[]> list = null;

        try {
            manager = emf.createEntityManager();
            list = manager.createNamedQuery("fetchCopiesDateCategory").getResultList();

        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }
        if (list != null) {
            return list;
        }


        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getAllTitleAuthorIsbn() {

        EntityManager manager = null;
        List<Object[]> list = null;

        try {
            manager = emf.createEntityManager();
            list = manager.createNamedQuery("fetchTitleAuthorIsbn").getResultList();

        } catch (PersistenceException e) {
            e.printStackTrace();
        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }
        if (list != null) {
            return list;
        }


        return Collections.emptyList();
    }

    @Override
    public Bookentity updatePublishedDateByBookTitle(String xyz, LocalDate now) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Query query = manager.createNamedQuery("updatePublishedDateByTitle")
                    .setParameter("title", xyz)
                    .setParameter("publishedDate", now);
            query.executeUpdate();

            transaction.commit();

            Bookentity title = manager.createQuery("select b from Bookentity b where b.title=:title", Bookentity.class).setParameter("title", xyz).getSingleResult();


            return title;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }


        return null;
    }

    @Override
    public Bookentity updateAvailableCopiesByAuthor(String s, Integer i) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Query query = manager.createNamedQuery("updateAvailableCopiesByAuthor")
                    .setParameter("author", s)
                    .setParameter("availableCopies", i);
            query.executeUpdate();

            transaction.commit();

            Bookentity author = manager.createQuery("select b from Bookentity b where b.author=:author", Bookentity.class).setParameter("author", s).getSingleResult();


            return author;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }
        return null;

    }

    @Override
    public Bookentity updateCatagoryByIsbn(String s, String www) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Query query = manager.createNamedQuery("updateCategoryByIsbn")
                    .setParameter("isbn", s)
                    .setParameter("category", www);
            query.executeUpdate();

            transaction.commit();

            Bookentity author = manager.createQuery("select b from Bookentity b where b.isbn=:isbn", Bookentity.class).setParameter("isbn", s).getSingleResult();


            return author;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }


        return null;
    }

    @Override
    public Bookentity getByIsbn(String number) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Query query = manager.createNamedQuery("findByIsbn", Bookentity.class)
                    .setParameter("isbn", number);
            Object result = query.getSingleResult();

            return (Bookentity) result;
        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }


        return null;
    }

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("x-workz");


    @Override
    public Bookentity getByBookTitle(String abc) {
        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Query query = manager.createNamedQuery("findByTitle", Bookentity.class)
                    .setParameter("title", abc);
            Object result = query.getSingleResult();

            return (Bookentity) result;
        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }
        return null;

    }


    @Override
    public void save(Bookentity bookentity) {
        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            manager.persist(bookentity);
            transaction.commit();

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }


    }

    @Override
    public Bookentity readById(Long l) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Bookentity bookentity = manager.find(Bookentity.class, l);
            transaction.commit();
            return bookentity;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }


        return null;
    }

    @Override
    public void update(Long l, Bookentity bookentity) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Bookentity bookentity1 = manager.find(Bookentity.class, l);
            bookentity1.setAuthor(bookentity.getAuthor());
            bookentity1.setTitle(bookentity.getTitle());
            bookentity1.setIsbn(bookentity.getIsbn());
            bookentity1.setPublishedDate(bookentity.getPublishedDate());
            bookentity1.setAvailableCopies(bookentity.getAvailableCopies());
            bookentity1.setCategory(bookentity.getCategory());
            manager.merge(bookentity1);
            transaction.commit();


        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();
        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }

        }


    }

    @Override
    public void delete(Long l) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            Bookentity bookentity = manager.find(Bookentity.class, l);
            manager.remove(bookentity);
            transaction.commit();

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();
        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }

    }

    @Override
    public Bookentity getByBookCatagory(String abc) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();
            TypedQuery<Bookentity> query = manager.createQuery("select b from Bookentity b where b.category=:abc", Bookentity.class);
            query.setParameter("abc", abc);
            Bookentity bookentity = query.getSingleResult();
            transaction.commit();
            return bookentity;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }

        return null;
    }

    @Override
    public Bookentity getByBookAuthor(String www) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();

            TypedQuery<Bookentity> query = manager.createNamedQuery("findByAuthor", Bookentity.class);
            query.setParameter("author", www);
            Bookentity bookentity = query.getSingleResult();
            transaction.commit();
            return bookentity;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }

        return null;
    }

    @Override
    public Bookentity getByBookAvailableCopies(Integer i) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();

            TypedQuery<Bookentity> query = manager.createNamedQuery("findByAvailableCopies", Bookentity.class);
            query.setParameter("availableCopies", i);
            Bookentity bookentity = query.getSingleResult();
            transaction.commit();
            return bookentity;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }


        return null;
    }

    @Override
    public List<Bookentity> ListByBookAvailableCopies(Integer i) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();

            TypedQuery<Bookentity> query = manager.createNamedQuery("findByAvailableCopiesList", Bookentity.class);
            query.setParameter("availableCopies", i);
            List<Bookentity> bookentity = query.getResultList();
            transaction.commit();
            return bookentity;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();


            }
        }
        return Collections.emptyList();
    }

    @Override
    public List<Bookentity> getByBookCatagoryList(String www) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {
            manager = emf.createEntityManager();
            transaction = manager.getTransaction();

            transaction.begin();

            TypedQuery<Bookentity> query = manager.createNamedQuery("findByCategoryList", Bookentity.class);
            query.setParameter("category", www);
            List<Bookentity> bookentity = query.getResultList();
            transaction.commit();
            return bookentity;

        } catch (PersistenceException e) {
            transaction.rollback();
            e.printStackTrace();

        } finally {
            if (manager != null) {
                manager.close();
            }
            if (emf != null) {
                emf.close();
            }
        }


        return Collections.emptyList();
    }
}
