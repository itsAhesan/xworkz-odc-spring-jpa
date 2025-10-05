package com.xworkz.vehicle.runner;

import com.xworkz.vehicle.service.VehicleService;
import com.xworkz.vehicle.service.VehicleServiceImpl;
import java.util.List;

public class VehicleReadQueryTest {
  public static void main(String[] args) {

    VehicleService service = new VehicleServiceImpl();

    /*List<Object[]> list = service.getAllRegistrationModelBrand();

    list.forEach(row -> {
        System.out.println("Reg No: " + row[0] + ", Brand: " + row[1] + ", Model: " + row[2]);
    });*/

    /*List<Object[]> list1 = service.getAllFuelTypeYearColor();

    list1.forEach(
        row -> {
          System.out.println("Fuel Type: " + row[0] + ", Year: " + row[1] + ", Color: " + row[2]);
        });*/

    List<Object[]> list2 = service.getAllBrandModelColor();

    list2.forEach(
        row -> {
          System.out.println(row[0]);
        });

    /* list2.forEach(
    row -> {
      System.out.println("Brand: " + row[0] + ", Model: " + row[1] + ", Color: " + row[2]);
    });*/
  }
}
