package com.xworkz.vehicle.runner;

import com.xworkz.vehicle.service.VehicleService;
import com.xworkz.vehicle.service.VehicleServiceImpl;

public class VehicleDelete {

    public static void main(String[] args) {


        VehicleService service = new VehicleServiceImpl();

        Long id=4L;
        service.deleteVehicle(id);
    }
}
