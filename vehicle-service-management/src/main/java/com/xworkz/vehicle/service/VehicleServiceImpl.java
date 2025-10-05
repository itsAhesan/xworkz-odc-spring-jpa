package com.xworkz.vehicle.service;

import com.xworkz.vehicle.entity.VehicleEntity;
import com.xworkz.vehicle.repo.VehicleRepo;
import com.xworkz.vehicle.repo.VehicleRepoImpl;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class VehicleServiceImpl implements VehicleService {
    VehicleRepo repo = new VehicleRepoImpl();

    @Override
    public List<Object[]> getAllBrandModelColor() {
        List<Object[]> vehicleEntities = repo.getAllBrandModelColor();
        if(vehicleEntities!=null) {
            return vehicleEntities;
        }

        return Collections.emptyList();
    }

    @Override
    public List<Object[]> getAllFuelTypeYearColor() {

        List<Object[]> vehicleEntities = repo.getAllFuelTypeYearColor();
        if(vehicleEntities!=null) {
            return vehicleEntities;
        }

        return Collections.emptyList();
    }

    @Override
    public VehicleEntity updatedModelAndColorById(Long l, String nano, String black) {

        if (l == null) {
            System.out.println("id is null");
        } else if (nano == null) {
            System.out.println("model is null");
        } else if (black == null) {
            System.out.println("color is null");
        } else {
            VehicleEntity vehicle = repo.updatedModelAndColorById(l, nano, black);
            if (vehicle != null) {
                return vehicle;
            }
        }



        return null;
    }

    @Override
    public VehicleEntity updateFuelTypeAndYearByModel(String tata, String diesel, Integer i) {

        if(tata==null) {
            System.out.println("model is null");
        }else if(diesel==null) {
            System.out.println("Fuel type is null");
        }else if(i==0) {
            System.out.println("Year is null");
        }else {
            VehicleEntity vehicle = repo.updateFuelTypeAndYearByModel(tata, diesel, i);
            if(vehicle!=null) {
                return vehicle;
            }
        }


        return null;
    }

 /*   public VehicleEntity getByModelEqualsColor(String nano) {

        if (nano == null) {
            System.out.println("model is null");
        } else {
            VehicleEntity vehicle = repo.getByModelEqualsColor(nano);
            if (vehicle != null) {
                return vehicle;
            }
        }

        return null;
    }*/

    @Override
    public List<Object[]> getAllRegistrationModelBrand() {

        List<Object[]> vehicleEntities = repo.getAllRegistrationModelBrand();
        if(vehicleEntities!=null) {
            return vehicleEntities;
        }


        return Collections.emptyList();
    }

    @Override
    public List<VehicleEntity> getByListColor(String white) {
        if (white == null) {
            System.out.println("color is null");
        }  else {
            List<VehicleEntity> vehicleEntities = repo.getByListColor(white);
            if (vehicleEntities != null) {
                return vehicleEntities;
            }
        }

        return Collections.emptyList();
    }

    @Override
    public List<VehicleEntity> getByListYear(Integer i) {

        if (i == null) {
            System.out.println("Year is null");
        } else {
            List<VehicleEntity> vehicleEntities = repo.getByListYear(i);
            if (vehicleEntities != null) {
                return vehicleEntities;
            }
        }


        return Collections.emptyList();
    }

    @Override
    public VehicleEntity getByFuelType(String petrol) {

        if (petrol == null) {
            System.out.println("petrol is null");
        } else {
            VehicleEntity vehicle = repo.getByFuelType(petrol);
            if (vehicle != null) {
                return vehicle;
            }
        }

        return null;
    }

    @Override
    public VehicleEntity getByRegistrationNumber(String s) {

        if (s == null) {
            System.out.println("Registration number is null");
        } else {
            VehicleEntity vehicle = repo.getByRegistrationNumber(s);
            if (vehicle != null) {
                return vehicle;
            }
        }

        return null;
    }

    @Override
    public VehicleEntity updateVehicleColorById(Long l, String black) {

        if (l == null) {
            System.out.println("Id is null");
        } else {
            VehicleEntity vehicle = repo.updateVehicleColorById(l, black);
            if (vehicle != null) {
                return vehicle;
            }
        }


        return null;
    }

    @Override
    public VehicleEntity getByModel(String model) {
        if (model == null) {
            System.out.println("model is null");
        } else {
            VehicleEntity vehicle = repo.getByVehicleModel(model);

            if (vehicle != null) {
                return  vehicle;
            }
            return null;


        }

        return null;

    }

    @Override
    public VehicleEntity getByBrand(String brand) {

        if(brand==null) {
            System.out.println("brand is null");
        }else {
            VehicleEntity vehicle = repo.getByVehicleBrand(brand);
            if(vehicle!=null) {
                return vehicle;
            }

        }

        return null;
    }

    @Override
    public VehicleEntity getbyYear(Integer i) {

        if(i==null){
            System.out.println("Year is null");
        }else {

           VehicleEntity entity =repo.getByYear(i);

           if(entity!=null){
               return entity;
           }
        }



        return null;
    }

    public Boolean validate(VehicleEntity entity) {

        if (entity == null) {
            System.out.println("entity is null");
        } else {
            System.out.println("entity is not null");
        }

        if (entity.getRegistrationNumber() == null) {
            System.out.println("Registration number is null");
        } else {
            System.out.println("Registration number is not null");
        }

        if(entity.getBrand()==null) {
        	System.out.println("Brand is null");
        }else {
        	System.out.println("Brand is not null");
        }

        if(entity.getModel()==null) {
        	System.out.println("Model is null");
        }else {
        	System.out.println("Model is not null");
        }

        if(entity.getFuelType()==null) {
        	System.out.println("Fuel type is null");
        }else {
        	System.out.println("Fuel type is not null");
        }

        if(entity.getYear()==null) {
        	System.out.println("Year is null");
        }else {
        	System.out.println("Year is not null");
        }

        if(entity.getColor()==null) {
        	System.out.println("Color is null");
        }else {
        	System.out.println("Color is not null");
        }


        return false;


    }

    @Override
    public void save(VehicleEntity entity) {

        validate(entity);
        repo.save(entity);

    }

    @Override
    public Optional<VehicleEntity> getVehicleById(long l) {
        return repo.getVehicleById(l);
    }

    @Override
    public void update(Long id, VehicleEntity entity) {

        if (id == null) {
            System.out.println("Id is null");
        } else {
            if (entity == null) {
                System.out.println("Entity is null");
            } else {

                Boolean updateVehicle = repo.updateVehicle(id, entity);

                if (updateVehicle) {
                    System.out.println("Update Success");
                } else {
                    System.out.println("Update Failed");
                }


            }
        }

    }

    @Override
    public void deleteVehicle(Long id) {
        if (id == null) {
            System.out.println("Id is null");
        } else {

            Boolean student = repo.deleteVehicle(id);

            if (student) {
                System.out.println("Delete Success");
            } else {
                System.out.println("Delete Failed");
            }


        }
    }
}
