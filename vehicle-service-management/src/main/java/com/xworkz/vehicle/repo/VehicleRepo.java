package com.xworkz.vehicle.repo;

import com.xworkz.vehicle.entity.VehicleEntity;

import java.util.List;
import java.util.Optional;

public interface VehicleRepo {
  void save(VehicleEntity entity);

  Optional<VehicleEntity> getVehicleById(long l);

  Boolean updateVehicle(Long id, VehicleEntity entity);

  Boolean deleteVehicle(Long id);

  VehicleEntity getByVehicleModel(String model);

  VehicleEntity getByVehicleBrand(String brand);

  VehicleEntity getByYear(Integer i);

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

  // VehicleEntity getByModelEqualsColor(String nano);
}
