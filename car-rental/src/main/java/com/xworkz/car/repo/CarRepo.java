package com.xworkz.car.repo;

import com.xworkz.car.entity.CarEntity;

import java.util.List;

public interface CarRepo {

    public Boolean save(CarEntity entity);

    public List<CarEntity> viewCars();

    public CarEntity getById(Long id);

    CarEntity getByIdQuery(Long id);

    Boolean update(CarEntity entity);

    Boolean delete(Long id);

    List<CarEntity> searchUniversal(String keyword);
}
