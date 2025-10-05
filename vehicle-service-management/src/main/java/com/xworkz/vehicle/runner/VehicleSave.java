package com.xworkz.vehicle.runner;

import com.xworkz.vehicle.entity.VehicleEntity;
import com.xworkz.vehicle.service.VehicleService;
import com.xworkz.vehicle.service.VehicleServiceImpl;

public class VehicleSave {
    public static void main(String[] args) {

        VehicleService service=new VehicleServiceImpl();
        VehicleEntity entity=new VehicleEntity();

        entity.setRegistrationNumber("TN 01 AB 2233");
        entity.setBrand("Tata");
        entity.setModel("Nano");
        entity.setFuelType("Petrol");
        entity.setYear(2020);
        entity.setColor("White");
        service.save(entity);

        System.out.println("saved");






    }
}
