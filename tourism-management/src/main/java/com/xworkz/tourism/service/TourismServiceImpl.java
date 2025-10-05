package com.xworkz.tourism.service;

import com.xworkz.tourism.dto.TourismDTO;
import com.xworkz.tourism.entity.TourismEntity;
import com.xworkz.tourism.repo.TourismRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/*@Service*/
@Component
public class TourismServiceImpl implements TourismService {
  @Override
  public String deleteById(Long id) {
    Boolean delete = repo.delete(id);

    /* if(id!=null){
        Boolean delete = repo.delete(id);
        System.out.println("Deleted");
    }
    System.out.println("Not Deleted");*/

    if (delete) {
      System.out.println("Deleted");
      return "Deleted";
    }
    System.out.println("Not Deleted");
    return "Not Deleted";
  }

  @Override
  public TourismDTO searchTourist(String keyword) {

    TourismEntity entity = repo.searchTourist(keyword);

    if (entity != null) {
      TourismDTO dto = new TourismDTO();
      BeanUtils.copyProperties(entity, dto);
      return dto;
    }

    return null;
  }

    @Override
    public TourismDTO searchTouristUniversal(String keyword) {
      TourismEntity entity = repo.searchTouristUniversal(keyword);

      if(entity != null){
        TourismDTO dto = new TourismDTO();
        BeanUtils.copyProperties(entity, dto);
        return dto;
      }


        return null;
    }

    @Override
  public TourismDTO getByIdQuery(Long id) {

    TourismEntity entity = repo.findByIdQuery(id);

    TourismDTO dto = new TourismDTO();

    BeanUtils.copyProperties(entity, dto);

    return dto;
  }

  @Override
  public void update(TourismDTO dto) {

    TourismEntity entity = new TourismEntity();

    BeanUtils.copyProperties(dto, entity);

    Boolean update = repo.update(entity);

    if (update) {
      System.out.println("Updated");
    }
    System.out.println("Not Updated");
  }

  @Autowired private TourismRepo repo;

  @Override
  public TourismDTO getById(Long id) {

    TourismEntity tourismEntity = repo.getById(id);

    TourismDTO dto = new TourismDTO();

    dto.setId(tourismEntity.getId());
    dto.setDays(tourismEntity.getDays());
    dto.setFee(tourismEntity.getFee());
    dto.setDestination(tourismEntity.getDestination());
    dto.setTouristName(tourismEntity.getTouristName());
    dto.setPersonCount(tourismEntity.getPersonCount());

    return dto;
  }

  @Override
  public void save(TourismDTO dto) {

    TourismEntity entity = new TourismEntity();

    entity.setDays(dto.getDays());
    entity.setFee(dto.getFee());
    entity.setDestination(dto.getDestination());
    entity.setPersonCount(dto.getPersonCount());
    entity.setTouristName(dto.getTouristName());

    repo.save(entity);
  }

  public List<TourismDTO> getAll() {
    System.out.println("Repo Invoke");

    List<TourismEntity> tourismEntities = repo.viewAllEntitys();

    List<TourismDTO> listOfDto = null;

    listOfDto =
        tourismEntities.stream()
            .map(
                e -> {
                  TourismDTO dto = new TourismDTO();
                  dto.setId(e.getId());
                  dto.setDays(e.getDays());
                  dto.setFee(e.getFee());
                  dto.setDestination(e.getDestination());
                  dto.setPersonCount(e.getPersonCount());
                  dto.setTouristName(e.getTouristName());
                  System.out.println("service" + dto);
                  return dto;
                })
            .collect(Collectors.toList());

    return listOfDto;

    /*  listOfDto.stream().map(entity->{
          entity.getId();
                }

        );
    */

    // System.out.println("listOfDto "+listOfDto);

  }
}
