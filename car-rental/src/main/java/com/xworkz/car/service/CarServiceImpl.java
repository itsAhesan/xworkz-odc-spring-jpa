package com.xworkz.car.service;

import com.xworkz.car.dto.CarDTO;
import com.xworkz.car.entity.CarEntity;
import com.xworkz.car.repo.CarRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

  @Autowired private CarRepo repo;

  @Override
  public void updateCar(CarDTO dto) {

    CarEntity entity = new CarEntity();
    BeanUtils.copyProperties(dto, entity);
    Boolean update = repo.update(entity);

    if (update) {
      System.out.println("Updated Successfully");
    } else {
      System.out.println("Not Updated");
    }
  }

  @Override
  public void deleteCar(Long id) {

    Boolean delete = repo.delete(id);

    if (delete) {
      System.out.println("Deleted Successfully");
    } else {
      System.out.println("Not Deleted");
    }
  }

  @Override
  public List<CarDTO> searchUniversal(String keyword) {

    List<CarEntity> entities = repo.searchUniversal(keyword);
    if (entities != null) {
      List<CarDTO> dtos = new ArrayList<>();
      for (CarEntity entity : entities) {
        CarDTO dto = new CarDTO();
        BeanUtils.copyProperties(entity, dto);
        dtos.add(dto);
      }
      return dtos;
    }
    return Collections.emptyList();
  }

  @Override
  public void saveCar(CarDTO dto) {

    CarEntity entity = new CarEntity();

    entity.setBrand(dto.getBrand());
    entity.setModel(dto.getModel());
    entity.setRegistrationNumber(dto.getRegistrationNumber());
    entity.setPricePerDay(dto.getPricePerDay());

    Boolean save = repo.save(entity);

    if (save) {
      System.out.println("Saved Successfully");
    } else {
      System.out.println("Not Saved");
    }
  }

  @Override
  public List<CarDTO> viewCars() {

    List<CarEntity> entities = repo.viewCars();

    List<CarDTO> dtos = new ArrayList<>();
    for (CarEntity entity : entities) {
      CarDTO dto = new CarDTO();
      dto.setId(entity.getId());
      dto.setBrand(entity.getBrand());
      dto.setModel(entity.getModel());
      dto.setRegistrationNumber(entity.getRegistrationNumber());
      dto.setPricePerDay(entity.getPricePerDay());
      dtos.add(dto);
    }

    return dtos;
  }

  @Override
  public CarDTO getById(Long id) {

    CarEntity entity = repo.getById(id);

    CarDTO dto = new CarDTO();

    if (entity != null) {
      BeanUtils.copyProperties(entity, dto);

      return dto;
    }

    return null;
  }

  @Override
  public CarDTO getByIdQuery(Long id) {

    CarEntity byIdQuery = repo.getByIdQuery(id);

    if (byIdQuery != null) {
      CarDTO dto = new CarDTO();
      BeanUtils.copyProperties(byIdQuery, dto);
      return dto;
    }

    return null;
  }
}
