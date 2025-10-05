package com.xworkz.tourism.controller;

import com.xworkz.tourism.dto.TourismDTO;
import com.xworkz.tourism.service.TourismService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class TourismController {

  @Autowired private TourismService service;

  @GetMapping("home")
  public String home() {

    System.out.println("Redirect DOne..");
    return "index";
  }

  @GetMapping("redirectTtoForm")
  public String redirectTtoForm() {

    System.out.println("Redirect DOne..");
    return "tourism";
  }

  @PostMapping("register")
  public String savePackage(TourismDTO dto, Model model) {
    System.out.println(dto);

    service.save(dto);

    model.addAttribute("message", "Tourist Package saved successfully!");
    model.addAttribute("packageDto", new TourismDTO()); // to avoid 500 when reloading
    return "tourism";
  }

  @GetMapping("getAll")
  public String getAllTourism(Model model) {

    List<TourismDTO> listOfTourism = service.getAll();

    // System.out.println("List==== "+all);

    model.addAttribute("listOfTourism", listOfTourism);

    return "listOfTourism";
  }

  @GetMapping("edit/{id}")
  public String getById(@PathVariable Long id, Model model) {

    System.out.println("Id ========" + id);

    //  Long id=1L;
    TourismDTO byId = service.getById(id);

    System.out.println("controller " + byId);

    model.addAttribute("tourist", byId);

    return "getById";
  }

  @GetMapping("update")
  public String getByIdQuery(@RequestParam("id") Long id, Model model) {

    System.out.println("Id ========" + id);

    //  Long id=1L;
    TourismDTO byId = service.getByIdQuery(id);

    System.out.println("controller " + byId);

    model.addAttribute("tourist", byId);

    return "updateForm";
  }

  @PostMapping("updateById")
  public String updateById(TourismDTO dto, Model model) {

    System.out.println("For Update ===== +++++ " + dto);

    service.update(dto);

    List<TourismDTO> listOfTourism = service.getAll();

    model.addAttribute("listOfTourism", listOfTourism);

    // service.save(dto);

    // model.addAttribute("message", "Tourist Package updated successfully!");
    // model.addAttribute("packageDto", new TourismDTO()); // to avoid 500 when reloading
    return "listOfTourism";
  }

  @GetMapping("delete/{id}")
  public String deleteById(@PathVariable("id") Long id, Model model) {

    System.out.println("Id ========" + id);

    //  Long id=1L;
    service.deleteById(id);

    List<TourismDTO> listOfTourism = service.getAll();

    model.addAttribute("listOfTourism", listOfTourism);

    return "deleteSuccess";
  }

  @GetMapping("test")
  public String test() {

    System.out.println("Redirect DOne..");
    return "test";
  }

  @GetMapping("searchTouristByName")
  public String searchTourist(@RequestParam("keyword") String keyword, Model model) {

    System.out.println("Redirect DOne..");
    TourismDTO searchTourist = service.searchTourist(keyword);
    model.addAttribute("tourist", searchTourist);
    System.out.println("searchTourist ==== " + searchTourist);
    return "viewTourist";
  }

  /*@PostMapping("savePackage")
    public String savePackage(TourismDTO dto, Model model) {

      System.out.println(dto);

      model.addAttribute("message", "Tourist Package saved successfully!");
      return "tourism";
  }*/

    @GetMapping("searchTouristUniversal")
    public String searchTouristUniversal(@RequestParam("keyword") String keyword, Model model) {

      System.out.println("Redirect DOne..");
      TourismDTO searchTourist = service.searchTouristUniversal(keyword);
      model.addAttribute("tourist", searchTourist);
      System.out.println("searchTourist universal ==== " + searchTourist);
      return "viewTourist";
    }



}
