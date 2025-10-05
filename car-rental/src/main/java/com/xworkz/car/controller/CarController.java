package com.xworkz.car.controller;

import com.xworkz.car.dto.CarDTO;
import com.xworkz.car.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class CarController {

  @Autowired private CarService service;

  @GetMapping("home")
  public String home() {
    System.out.println("home working");
    return "index";
  }

  @GetMapping("addCarForm")
  public String addCarForm() {
    System.out.println("addCarForm working");
    return "addCar";
  }

  @PostMapping("saveCar")
  public String saveCar(CarDTO dto) {
    System.out.println("saveCar working");
    service.saveCar(dto);

    return "saveSuccess";
  }

  @GetMapping("viewCars")
  public String viewCars(Model model) {
    System.out.println("viewCars working");

    List<CarDTO> list = service.viewCars();
    System.out.println(list);

    model.addAttribute("cars", list);
    return "carList";
  }

  @GetMapping("view/{id}")
  public String getById(@PathVariable Long id, Model model){

    System.out.println("Id ========"+id);

    //  Long id=1L;
    CarDTO byId = service.getById(id);

    System.out.println("controller "+byId);

    model.addAttribute("car",byId);



    return "getById";
  }

  @GetMapping("editById/{id}")
  public String editById(@PathVariable Long id,Model model){

    System.out.println("Id ========"+id);

    //  Long id=1L;
    CarDTO byId = service.getByIdQuery(id);

    System.out.println("controller "+byId);

    model.addAttribute("car",byId);

    return "editById";
  }

  @PostMapping("update")
  public String update(CarDTO dto,Model model){
    System.out.println("update working");
    service.updateCar(dto);
      List<CarDTO> list = service.viewCars();
      System.out.println(list);

      model.addAttribute("cars", list);
      return "carList";
  }

  @GetMapping("delete/{id}")
  public String delete(@PathVariable Long id,Model model){
    System.out.println("delete working");
    service.deleteCar(id);



      List<CarDTO> list = service.viewCars();
      System.out.println(list);

      model.addAttribute("cars", list);
      return "deleteSuccess";  }

    @GetMapping("searchUniversal")
    public String searchUniversal(@RequestParam("keyword") String keyword, Model model){
              System.out.println("search working");
        List<CarDTO> list = service.searchUniversal(keyword);
        System.out.println("List === "+list);

        model.addAttribute("cars", list);
        return "searchUniversal";
    }






}
