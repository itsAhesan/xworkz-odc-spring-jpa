package com.xworkz.vehicle.runner;

import com.xworkz.vehicle.entity.VehicleEntity;
import com.xworkz.vehicle.service.VehicleService;
import com.xworkz.vehicle.service.VehicleServiceImpl;

public class VehicleUpdateQuery {
    public static void main(String[] args) {

        VehicleService service= new VehicleServiceImpl();


      /* VehicleEntity entity= service.updatedModelAndColorById(3L, "Tata", "White");

       System.out.println("Updated== "+ entity);*/
      //  service.updateVehicleColorById(1L, "Black");

        VehicleEntity entity= service.updateFuelTypeAndYearByModel("Tata", "Diseal", 2010);

        System.out.println("Updated== "+ entity);



    }
}
