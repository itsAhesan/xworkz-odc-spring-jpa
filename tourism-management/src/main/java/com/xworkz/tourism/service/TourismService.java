package com.xworkz.tourism.service;

import com.xworkz.tourism.dto.TourismDTO;

import java.util.List;

public interface TourismService {
    void save(TourismDTO dto);

    List<TourismDTO> getAll();

    TourismDTO getById(Long id);

    TourismDTO getByIdQuery(Long id);

    void update(TourismDTO dto);

    String  deleteById(Long id);

    TourismDTO searchTourist(String keyword);

    TourismDTO searchTouristUniversal(String keyword);
}
