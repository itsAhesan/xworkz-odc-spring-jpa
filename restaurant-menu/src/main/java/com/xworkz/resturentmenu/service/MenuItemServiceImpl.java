package com.xworkz.resturentmenu.service;

import com.xworkz.resturentmenu.dto.MenuItemDTO;
import com.xworkz.resturentmenu.entity.MenuItemEntity;
import com.xworkz.resturentmenu.repo.MenuItemRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MenuItemServiceImpl implements MenuItemService {
    @Override
    public MenuItemDTO searchMenuItemsUniversal(String keyword) {

        MenuItemEntity allEntitys = repo.searchMenuItemsUniversal(keyword);

        MenuItemDTO dto = new MenuItemDTO();

        if (allEntitys != null) {
            BeanUtils.copyProperties(allEntitys, dto);
            return dto;
        }

        return null;
    }

    @Override
  public MenuItemDTO getById(Long id) {

    MenuItemEntity byId = repo.getById(id);

    MenuItemDTO dto = new MenuItemDTO();

    if (byId != null) {
      BeanUtils.copyProperties(byId, dto);
      return dto;
    }

    return null;
  }

  @Override
  public MenuItemDTO getByIdQuery(Long id) {

    MenuItemEntity byIdQuery = repo.getByIdQuery(id);

    MenuItemDTO dto = new MenuItemDTO();

    if (byIdQuery != null) {
      BeanUtils.copyProperties(byIdQuery, dto);
      return dto;
    }

    return null;
  }

  @Override
  public void update(MenuItemDTO dto) {
    MenuItemEntity entity = new MenuItemEntity();

    BeanUtils.copyProperties(dto, entity);

    Boolean update = repo.update(entity);

    if (update) {
      System.out.println("Updated");
    }
    System.out.println("Not Updated");
  }

  @Override
  public void delete(Long id) {
    Boolean b = repo.deleteById(id);

    if (b) {
      System.out.println("Deleted");
    }
    System.out.println("Not Deleted");
  }

  @Autowired private MenuItemRepo repo;

  @Override
  public void addItem(MenuItemDTO dto) {

    MenuItemEntity entity = new MenuItemEntity();
    entity.setDishName(dto.getDishName());
    entity.setDescription(dto.getDescription());
    entity.setCategory(dto.getCategory());
    entity.setPrice(dto.getPrice());

    Boolean save = repo.save(entity);

    if (save) {
      System.out.println("Saved");
    } else {
      System.out.println("Not Saved");
    }
  }

  @Override
  public List<MenuItemDTO> viewItems() {

    List<MenuItemEntity> allEntitys = repo.getAllEntitys();

    List<MenuItemDTO> dtos =
        allEntitys.stream()
            .map(
                entity -> {
                  MenuItemDTO dto = new MenuItemDTO();
                  dto.setId(entity.getId());
                  dto.setDishName(entity.getDishName());
                  dto.setDescription(entity.getDescription());
                  dto.setCategory(entity.getCategory());
                  dto.setPrice(entity.getPrice());
                  return dto;
                })
            .collect(Collectors.toList());

    return dtos;
  }
}
