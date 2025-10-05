package com.xworkz.vehicle.repo;

import com.xworkz.vehicle.entity.VehicleEntity;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import javax.persistence.*;

public class VehicleRepoImpl implements VehicleRepo {
   /* @Override
    public VehicleEntity getByModelEqualsColor(String nano) {

        EntityManager manager=null;
        VehicleEntity entity=null;

        try {
            TypedQuery<VehicleEntity> query = manager.createNamedQuery("findOneWhereColorEqualsModel", VehicleEntity.class).setParameter("model", nano);

            System.out.println("Query: " + query);
            query.setMaxResults(1);
            return query.getSingleResult();
        } catch (Exception e) {
            // Handle case where no result is found or another issue occurs
            System.out.println("No matching vehicle found or error occurred: " + e.getMessage());

        }

        *//*try{
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("findByModelEqualsColor").setParameter("model", nano);
            Object result = query.getSingleResult();
            return (VehicleEntity) result;
        }catch (PersistenceException e){
            e.printStackTrace();
        }*/

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("x-workz");

    @Override
    public List<Object[]> getAllBrandModelColor() {

        EntityManager manager = null;


        List<Object[]> list = null;

        try {
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("fetchBrandModelColor");
            list = query.getResultList();
            return list;
        } catch (PersistenceException e) {
            e.printStackTrace();
        }

        finally{
            if(emf!=null){
                emf.close();
            }
            if(manager!=null){
                manager.close();
            }
        }


        return Collections.emptyList();
    }

    @Override
    public VehicleEntity updateFuelTypeAndYearByModel(String tata, String diesel, Integer i) {

        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();
            manager.getTransaction().begin();
            Query query = manager.createNamedQuery("updateFuelTypeAndYearByModel");
            query.setParameter("model", tata);
            query.setParameter("fuelType", diesel);
            query.setParameter("year", i);

            int result = query.executeUpdate();
            manager.getTransaction().commit();

            TypedQuery<VehicleEntity> vehicleEntityTypedQuery = manager.createNamedQuery("findByVehicleModel", VehicleEntity.class).setParameter("model", tata);
            VehicleEntity singleResult = vehicleEntityTypedQuery.getSingleResult();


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
    }/*
        finally{
            if(emf!=null){
                emf.close();
            }
            if(manager!=null){
                manager.close();
            }
        }

        return null;
    }*/

    @Override
    public List<Object[]> getAllRegistrationModelBrand() {

        EntityManager manager = null;
        VehicleEntity entity = null;

        List<Object[]> list = null;

        try {
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("fetchRegistrationBrandModel");
            list = query.getResultList();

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


        if (list != null) {
            return list;
        }


        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getAllFuelTypeYearColor() {

        EntityManager manager = null;
        VehicleEntity entity = null;

        List<Object[]> list = null;

        try {
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("fetchFuelYearColor");
            list = query.getResultList();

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


        if (list != null) {
            return list;
        }


        return Collections.emptyList();
    }

    @Override
    public List<VehicleEntity> getByListYear(Integer i) {

        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("findByYear").setParameter("year", i);
            List<VehicleEntity> list = query.getResultList();
            return list;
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
    public VehicleEntity getByFuelType(String petrol) {

        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("findByFuelType").setParameter("fuelType", petrol);
            Object result = query.getSingleResult();
            return (VehicleEntity) result;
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
    public VehicleEntity getByRegistrationNumber(String s) {
        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("findByRegistrationNumber").setParameter("registrationNumber", s);
            Object result = query.getSingleResult();
            return (VehicleEntity) result;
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
    public VehicleEntity updateVehicleColorById(Long l, String black) {


        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();

            EntityTransaction transaction = manager.getTransaction();
            transaction.begin();
            //    manager.createNamedQuery("updateVehicleColorById").setParameter("id", l).setParameter("color", black);

            Query query = manager.createNamedQuery("updateVehicleColorById").setParameter("id", l).setParameter("color", black);


            int i = query.executeUpdate();
            transaction.commit();


            //  System.out.println("Updated ========= "+i);
            VehicleEntity vehicle = manager.find(VehicleEntity.class, l);

            //  Object result = query.getSingleResult();
            return vehicle;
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
    public VehicleEntity updatedModelAndColorById(Long l, String nano, String black) {

        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();

            EntityTransaction transaction = manager.getTransaction();
            transaction.begin();

            Query query = manager.createNamedQuery("updateVehicleColorAndModelById").setParameter("id", l).setParameter("model", nano).setParameter("color", black);

            int i = query.executeUpdate();
            transaction.commit();


            VehicleEntity vehicle = manager.find(VehicleEntity.class, l);

            return vehicle;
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
    public void save(VehicleEntity entity) {

        EntityManager manager = null;
        EntityTransaction transaction = null;

        try {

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
    public Optional<VehicleEntity> getVehicleById(long l) {
        EntityManager manager = null;
        VehicleEntity entity = null;


        try {

            manager = emf.createEntityManager();
            entity = manager.find(VehicleEntity.class, l);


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
    public Boolean updateVehicle(Long id, VehicleEntity entity) {
        EntityManager manger = null;
        EntityTransaction transaction = null;

        try {

            manger = emf.createEntityManager();
            transaction = manger.getTransaction();

            transaction.begin();
            VehicleEntity vehicle = manger.find(VehicleEntity.class, id);
            if (vehicle != null) {
                vehicle.setRegistrationNumber(entity.getRegistrationNumber());
                vehicle.setBrand(entity.getBrand());
                vehicle.setModel(entity.getModel());
                vehicle.setFuelType(entity.getFuelType());
                vehicle.setYear(entity.getYear());
                vehicle.setColor(entity.getColor());

                manger.merge(vehicle);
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
    public Boolean deleteVehicle(Long id) {
        EntityManager manger = null;
        EntityTransaction transaction = null;

        try {

            manger = emf.createEntityManager();
            transaction = manger.getTransaction();

            transaction.begin();
            VehicleEntity vehicle = manger.find(VehicleEntity.class, id);
            if (vehicle != null) {
                manger.remove(vehicle);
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
    public VehicleEntity getByVehicleModel(String model) {
        EntityManager manager = null;
        VehicleEntity entity = null;


        try {

            manager = emf.createEntityManager();

            entity = (VehicleEntity) manager.createNamedQuery("findByVehicleModel", VehicleEntity.class).setParameter("model", model).getSingleResult();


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
    public VehicleEntity getByVehicleBrand(String brand) {

        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();

            Query findByBrand = manager.createNamedQuery("findByBrand", VehicleEntity.class);

            Query brand1 = findByBrand.setParameter("brand", brand);
            Object result = brand1.getSingleResult();

            return (VehicleEntity) result;

            // return list;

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
    public VehicleEntity getByYear(Integer i) {

        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();

            Query query = manager.createNamedQuery("findByYear").setParameter("year", i);
            Object result = query.getSingleResult();

            return (VehicleEntity) result;


        } catch (PersistenceException e) {
            e.printStackTrace();
        }
        if (manager != null) {
            manager.close();
        }
        if (emf != null) {
            emf.close();
        }

        return null;
    }

    @Override
    public List<VehicleEntity> getByListColor(String white) {

        EntityManager manager = null;
        VehicleEntity entity = null;

        try {
            manager = emf.createEntityManager();
            Query query = manager.createNamedQuery("findByColor").setParameter("color", white);
            List<VehicleEntity> list = query.getResultList();
            return list;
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
}
