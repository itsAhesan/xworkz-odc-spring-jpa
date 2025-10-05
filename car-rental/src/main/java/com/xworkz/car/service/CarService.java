package com.xworkz.car.service;

import com.xworkz.car.dto.CarDTO;

import java.util.List;

public interface CarService {
    void saveCar(CarDTO dto);

    List<CarDTO> viewCars();

    CarDTO getById(Long id);

    CarDTO getByIdQuery(Long id);

    void updateCar(CarDTO dto);

    void deleteCar(Long id);

    List<CarDTO> searchUniversal(String keyword);
}
