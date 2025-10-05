package com.xworkz.vehicle.runner;

import com.xworkz.vehicle.entity.VehicleEntity;
import com.xworkz.vehicle.service.VehicleService;
import com.xworkz.vehicle.service.VehicleServiceImpl;
import java.util.Optional;

public class VehicleRead {

  public static void main(String[] args) {

    VehicleService service = new VehicleServiceImpl();

    Optional<VehicleEntity> vehicle = service.getVehicleById(1L);

    System.out.println("Read Success");
    System.out.println(vehicle);
  }
}
