package com.xworkz.resturentmenu.service;

import com.xworkz.resturentmenu.dto.MenuItemDTO;

import java.util.List;

public interface MenuItemService {
    void addItem(MenuItemDTO dto);

    List<MenuItemDTO> viewItems();

    MenuItemDTO getById(Long id);

    MenuItemDTO getByIdQuery(Long id);

    void update(MenuItemDTO dto);

    void delete(Long id);

    MenuItemDTO searchMenuItemsUniversal(String keyword);
}
