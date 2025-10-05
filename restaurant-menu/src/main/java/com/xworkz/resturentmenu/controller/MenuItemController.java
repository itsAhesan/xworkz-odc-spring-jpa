package com.xworkz.resturentmenu.controller;

import com.xworkz.resturentmenu.dto.MenuItemDTO;
import com.xworkz.resturentmenu.service.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class MenuItemController {

  @Autowired private MenuItemService service;

  @GetMapping("home")
  public String home() {
    System.out.println("home working");
    return "index";
  }

  @GetMapping("addItemForm")
  public String addItemForm() {
    System.out.println("addItemForm working");
    return "addItem";
  }

  @PostMapping("addItem")
  public String addItem(MenuItemDTO dto) {
    System.out.println("MenuItem working");
    service.addItem(dto);

    return "saveSuccess";
  }

  @GetMapping("viewItems")
  public String viewItems(Model model) {
    System.out.println("viewItems working");
    List<MenuItemDTO> allMenuItems = service.viewItems();

    model.addAttribute("menuItems", allMenuItems);
    return "viewItems";
  }

  @GetMapping("view/{id}")
  public String getById(@PathVariable("id") Long id, Model model) {

    System.out.println("Id ========" + id);

    //  Long id=1L;
    MenuItemDTO byId = service.getById(id);

    System.out.println("controller " + byId);

    model.addAttribute("menuItem", byId);

    return "getById";
  }

  @GetMapping("edit/{id}")
  public String edit(@PathVariable("id") Long id, Model model) {

    System.out.println("Id ========" + id);

    //  Long id=1L;
    MenuItemDTO byId = service.getByIdQuery(id);

    System.out.println("controller " + byId);

    model.addAttribute("edit", byId);

    return "editById";
  }

  @PostMapping("update")
  public String update(MenuItemDTO dto, Model model) {
    System.out.println("update working");
    service.update(dto);

    List<MenuItemDTO> allMenuItems = service.viewItems();

    model.addAttribute("menuItems", allMenuItems);
    return "viewItems";
  }

  @GetMapping("delete/{id}")
  public String delete(@PathVariable("id") Long id, Model model) {
    System.out.println("delete working");
    service.delete(id);

    List<MenuItemDTO> allMenuItems = service.viewItems();

    model.addAttribute("menuItems", allMenuItems);
    return "deleteSuccess";
  }

  @GetMapping("searchMenuItemsUniversal")
  public String searchMenuItemsUniversal(@RequestParam("keyword") String keyword, Model model) {
    MenuItemDTO allMenuItems = service.searchMenuItemsUniversal(keyword);
    System.out.println("Search ==== " + allMenuItems);
    model.addAttribute("menu", allMenuItems);
    return "searchSuccess";
  }
}
