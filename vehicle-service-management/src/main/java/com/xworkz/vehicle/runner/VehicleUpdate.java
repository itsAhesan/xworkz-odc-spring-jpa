package com.xworkz.vehicle.runner;

import com.xworkz.vehicle.entity.VehicleEntity;
import com.xworkz.vehicle.service.VehicleService;
import com.xworkz.vehicle.service.VehicleServiceImpl;

public class VehicleUpdate {
    public static void main(String[] args) {

        VehicleService service=new VehicleServiceImpl();

        VehicleEntity entity=new VehicleEntity();

        entity.setRegistrationNumber("TN 01 AB 9922");
        entity.setBrand("Lamborghini");
        entity.setModel("lambo");
        entity.setFuelType("Petrol");
        entity.setYear(2010);
        entity.setColor("Blue");

        Long id=3L;
        service.update(id,entity);

    }
}
