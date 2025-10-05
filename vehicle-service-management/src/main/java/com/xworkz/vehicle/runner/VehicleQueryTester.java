package com.xworkz.vehicle.runner;

import com.xworkz.vehicle.entity.VehicleEntity;
import com.xworkz.vehicle.service.VehicleService;
import com.xworkz.vehicle.service.VehicleServiceImpl;

import java.util.List;

public class VehicleQueryTester {

    public static void main(String[] args) {

        VehicleService service=new VehicleServiceImpl();

       /* VehicleEntity model = service.getByModel("Nano");

        System.out.println("Find by model=== "+model);*/

       /* VehicleEntity brand = service.getByBrand("Tata");

        System.out.println("Find by brand=== "+brand);*/

        /*VehicleEntity vehicle = service.getbyYear(2020);

        System.out.println("Find by Year === "+vehicle);*/

       /*List<VehicleEntity> list = service.getByListColor("White");

       System.out.println("Find by List Color === "+list);*/

       List<VehicleEntity> list= service.getByListYear(2020);

       System.out.println("Find by List Year === "+list);


    }
}
