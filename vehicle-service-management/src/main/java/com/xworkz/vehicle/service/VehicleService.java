package com.xworkz.vehicle.service;

import com.xworkz.vehicle.entity.VehicleEntity;
import java.util.List;
import java.util.Optional;

public interface VehicleService {


    void save(VehicleEntity entity);



    Optional<VehicleEntity> getVehicleById(long l);

    void update(Long id, VehicleEntity entity);

    void deleteVehicle(Long id);
    
    VehicleEntity getByModel(String model);


    VehicleEntity getByBrand(String tata);


    VehicleEntity getbyYear(Integer i);

    List<VehicleEntity> getByListColor(String white);

    List<VehicleEntity> getByListYear(Integer i);

    VehicleEntity getByFuelType(String petrol);

    VehicleEntity getByRegistrationNumber(String s);

    VehicleEntity updateVehicleColorById(Long l, String black);

    VehicleEntity updatedModelAndColorById(Long l, String nano, String black);

    VehicleEntity updateFuelTypeAndYearByModel(String tata, String diesel, Integer i);

    List<Object[]> getAllRegistrationModelBrand();

    List<Object[]> getAllFuelTypeYearColor();

    List<Object[]> getAllBrandModelColor();

    /*  VehicleEntity getByModelEqualsColor(String nano);*/
}
