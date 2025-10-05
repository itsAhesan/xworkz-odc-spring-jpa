package com.xworkz.vehicle.entity;

import javax.persistence.*;
import lombok.Data;

@Entity
@Table(name = "vehicles")
@Data
@NamedQuery(name = "findByVehicleModel", query = "Select a from VehicleEntity a where a.model=:model")
@NamedQuery(name = "findByBrand", query = "Select a from VehicleEntity a where a.brand=:brand")
@NamedQuery(name = "findByYear", query = "Select a from VehicleEntity a where a.year=:year")

@NamedQuery(name = "findByColor", query = "Select a from VehicleEntity a where a.color=:color")

@NamedQuery(name = "findOneWhereColorEqualsModel",
        query = "SELECT a FROM VehicleEntity a WHERE a.color = a.model"
)
@NamedQuery(name = "findByRegistrationNumber", query = "Select a from VehicleEntity a where a.registrationNumber=:registrationNumber")
@NamedQuery(name = "findByFuelType", query = "Select a from VehicleEntity a where a.fuelType=:fuelType")

@NamedQuery(
        name = "updateVehicleColorById",
        query = "UPDATE VehicleEntity v SET v.color = :color WHERE v.id = :id"
)

@NamedQuery(
        name = "updateVehicle",
        query = "UPDATE VehicleEntity v SET v.color = :color WHERE v.id = :id"
)
@NamedQuery(
        name = "updateVehicleColorAndModelById",
        query = "UPDATE VehicleEntity v SET v.color = :color, v.model = :model WHERE v.id = :id"
)
@NamedQuery(
        name = "updateFuelTypeAndYearByModel",
        query = "UPDATE VehicleEntity v SET v.fuelType = :fuelType, v.year = :year WHERE v.model = :model"
)


@NamedQuery(
        name = "fetchRegistrationBrandModel",
        query = "SELECT v.registrationNumber, v.brand, v.model FROM VehicleEntity v"
)
@NamedQuery(
        name = "fetchFuelYearColor",
        query = "SELECT v.fuelType, v.year, v.color FROM VehicleEntity v"
)
@NamedQuery(
        name = "fetchBrandModelColor",
        query = "SELECT v.brand, v.model,v.color FROM VehicleEntity v"
)


public class VehicleEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "registration_number")
    private String registrationNumber;
    private String brand;
    private String model;

    @Column(name = "fuel_type")
    private String fuelType;
    private Integer year;
    private String color;


}
