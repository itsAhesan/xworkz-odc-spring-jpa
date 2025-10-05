package com.xworkz.resturentmenu.repo;

import com.xworkz.resturentmenu.entity.MenuItemEntity;

import java.util.List;

public interface MenuItemRepo {

    public Boolean save(MenuItemEntity dto);

    public List<MenuItemEntity> getAllEntitys();

    public MenuItemEntity getById(Long id);

    MenuItemEntity getByIdQuery(Long id);

    Boolean update(MenuItemEntity entity);

    Boolean deleteById(Long id);

    MenuItemEntity searchMenuItemsUniversal(String keyword);
}
