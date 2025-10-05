package com.xworkz.tourism.repo;

import com.xworkz.tourism.dto.TourismDTO;
import com.xworkz.tourism.entity.TourismEntity;

import java.util.List;

public interface TourismRepo {


    public Boolean save(TourismEntity entity);

    public List<TourismEntity> viewAllEntitys();

    public TourismEntity getById(Long id);

    TourismEntity findByIdQuery(Long id);

    Boolean update(TourismEntity entity);

    Boolean delete(Long id);

    TourismEntity searchTourist(String keyword);

    TourismEntity searchTouristUniversal(String keyword);
}
