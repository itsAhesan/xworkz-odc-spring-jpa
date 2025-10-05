package com.xworkz.passport.controller;

import com.xworkz.passport.dto.PassportDTO;
import com.xworkz.passport.service.PassportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/")
public class PassportController {

  @Autowired private PassportService passportService;

  @GetMapping("home")
  public String home() {
    System.out.println("Home Page Working");
    return "index";
  }

  @GetMapping("formOfPassport")
  public String formOfPassport() {

    System.out.println("Passport Form Working");

    return "formOfPassport";
  }

  @PostMapping("register")
  public String register(PassportDTO passportDTO) {
    System.out.println("Register Method Working");

    System.out.println(passportDTO);

    passportService.savePassport(passportDTO);
    return "savePassport";
  }

  @GetMapping("viewAllPassports")
  public String viewAllPassports(Model model) {
    System.out.println("View All Passports Working");

    List<PassportDTO> passportDTOS = passportService.viewAllPassports();

    model.addAttribute("passports", passportDTOS);

    return "viewAllPassports";
  }

  @GetMapping("view/{id}")
  public String view(@PathVariable("id") Integer id, Model model) {
    System.out.println("View Page Working");

    PassportDTO passportDTO = passportService.viewPassport(id);

    model.addAttribute("passport", passportDTO);

    return "view";
  }

  @GetMapping("edit/{id}")
  public String edit(@PathVariable("id") Integer id, Model model) {
    System.out.println("Edit Page Working");

    PassportDTO passportDTO = passportService.editByIdQuery(id);

    model.addAttribute("passport", passportDTO);

    return "edit";
  }

  @PostMapping("update")
  public String update(PassportDTO passportDTO, Model model) {
    System.out.println("Update Page Working");

    passportService.updatePassport(passportDTO);

    List<PassportDTO> passportDTOS = passportService.viewAllPassports();

    model.addAttribute("passports", passportDTOS);

    return "viewAllPassports";

    // return "updateSuccess";
  }

  @GetMapping("delete/{id}")
  public String delete(@PathVariable("id") Integer id, Model model) {
    System.out.println("Delete Page Working");
    passportService.deletePassport(id);

    List<PassportDTO> passportDTOS = passportService.viewAllPassports();

    model.addAttribute("passports", passportDTOS);

    return "deleteSuccess";
  }

  @GetMapping("searchUniversal")
  public String searchUniversal(@RequestParam("keyword") String keyword, Model model) {
    System.out.println("Search Universal Page Working");
    List<PassportDTO> passportDTOS = passportService.searchUniversal(keyword);

    System.out.println("searchUniversal ==== " + passportDTOS);

    model.addAttribute("passports", passportDTOS);

    return "searchUniversal";
  }
}
