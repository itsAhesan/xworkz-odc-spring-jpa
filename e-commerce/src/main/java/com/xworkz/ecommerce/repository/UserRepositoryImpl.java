package com.xworkz.ecommerce.repository;

import com.xworkz.ecommerce.entity.OTPEntity;
import com.xworkz.ecommerce.entity.UserEntity;
import com.xworkz.ecommerce.service.UserServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.*;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @Autowired
    EntityManagerFactory emf;

   // private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("xworkz");




    @Override
    public OTPEntity findByEmailFromOtpEntity(String email) {

        EntityManager em = null;

        try {
            em = emf.createEntityManager();
            OTPEntity result = em.createNamedQuery("findByEmailFromOtpEntity", OTPEntity.class).setParameter("email", email).getSingleResult();
            return result;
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
  public void updateOtp(OTPEntity otpEntity) {

      EntityManager em = null;
      EntityTransaction et = null;

      try {
        em = emf.createEntityManager();
        et = em.getTransaction();
        et.begin();

        OTPEntity otpEntity1 = em.find(OTPEntity.class, otpEntity.getId());

        otpEntity1.setOtp(otpEntity.getOtp());

        em.merge(otpEntity1);
        et.commit();
      } catch (Exception e) {
        e.printStackTrace();
        et.rollback();
      } finally {
        if (em != null) {
          em.close();
        }
      }


  }

  @Override
    public void updateOtpVerified(OTPEntity otpEntity) {

        EntityManager em = null;
        EntityTransaction et = null;
        try {
            em = emf.createEntityManager();
            et = em.getTransaction();
            et.begin();
            em.merge(otpEntity);
            et.commit();
        } catch (Exception e) {
            e.printStackTrace();
            et.rollback();
        } finally {
            if (em != null) {
                em.close();
            }
        }

    }

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);


    @Override
    public OTPEntity getByOtp(String otp) {

        EntityManager em = null;

        try {
            em = emf.createEntityManager();
            OTPEntity result =
                    em.createNamedQuery("getByOtp", OTPEntity.class).setParameter("otp", otp).getSingleResult();

           System.out.println("Otp IMPL  : "+result);
            return result;
        } catch (NoResultException e) {
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    @Override
    public UserEntity update(UserEntity user) {

        EntityManager em = null;
        EntityTransaction et = null;

        try {
            em = emf.createEntityManager();
            et = em.getTransaction();
            et.begin();
            UserEntity merge = em.merge(user);
            et.commit();
            return merge;
        } catch (Exception e) {
            e.printStackTrace();
            et.rollback();
            return null;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    @Override
    public void saveOtp(OTPEntity otpEntity) {

        EntityManager em = null;
        EntityTransaction et = null;

        try {
            em = emf.createEntityManager();
            et = em.getTransaction();
            et.begin();
            em.persist(otpEntity);
            et.commit();
        } catch (Exception e) {
            e.printStackTrace();
            et.rollback();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }


    @Override
    public Boolean save(UserEntity userEntity) {
        EntityManager em = null;
        EntityTransaction et = null;

        try {
            em = emf.createEntityManager();
            et = em.getTransaction();
            et.begin();
            em.persist(userEntity);
            et.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            et.rollback();
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    @Override
    public UserEntity findByEmail(String email) {

        EntityManager em = null;

        try {
            em = emf.createEntityManager();
            UserEntity result =
                    em.createNamedQuery("findByEmail", UserEntity.class)
                            .setParameter("email", email)
                            .getSingleResult();


            return result;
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
    public Boolean validateEmail(String email) {

        EntityManager em = null;

        try {
            em = emf.createEntityManager();

            String result =
                    em.createNamedQuery("validateEmail", String.class)
                            .setParameter("email", email)
                            .getSingleResult();

            log.info(result);
            log.error("Res details ======= " + result);

            if (result != null) {
                return true;
            }

        } catch (NoResultException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }

        return false;
    }

    @Override
    public Boolean validatePhoneNumber(String phoneNumber) {

        EntityManager em = null;

        try {
            em = emf.createEntityManager();

            String result =
                    em.createNamedQuery("validatePhoneNumber", String.class)
                            .setParameter("phoneNumber", phoneNumber)
                            .getSingleResult();

            if (result != null) {
                return true;
            }

        } catch (NoResultException e) {
            e.printStackTrace();
            return false;
        } finally {
            if (em != null) {
                em.close();
            }
        }

        return false;
    }

 /*   public static void closeFactory() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }*/
}
