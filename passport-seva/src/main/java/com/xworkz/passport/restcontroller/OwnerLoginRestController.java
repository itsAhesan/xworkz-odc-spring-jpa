package com.xworkz.passport.restcontroller;

import com.xworkz.passport.dto.PassportDTO;
import com.xworkz.passport.entity.PassportEntity;
import com.xworkz.passport.service.PassportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class OwnerLoginRestController {

  @Autowired private PassportService service;

  @GetMapping("checkEmail")
  public String checkEmail(@RequestParam("email") String email) {
    System.out.println("check Email working");
    System.out.println("Email " + email);
    //  String mail="ahesan@gmail.com";
    Boolean b = service.checkEmail(email);
    System.out.println("from controller ===== " + b);
    if (b) {
      return "Email Found";
    }
    return "Email Not Found";
  }

  @GetMapping("checkPhone")
  public String checkPhone(@RequestParam("phone") String phone) {
    System.out.println("check phone working");
    // String phone="97348957354";
    //  String mail="ahesan@gmail.com";
    System.out.println(phone);

    Boolean phoneNumber = service.checkPhone(phone);
    System.out.println("from controller ===== " + phoneNumber);
    if (phoneNumber) {
      return "Phone Number Found";
    }
    return "Phone Number Not Found";
  }

  @GetMapping("checkLoginId")
  public String checkLoginId(@RequestParam("loginId") String loginId) {
    System.out.println("check Login Id working");
    // String phone="97348957354";
    //  String mail="ahesan@gmail.com";
    System.out.println(loginId);

    Boolean loginId1 = service.checkLoginId(loginId);
    System.out.println("from controller ===== " + loginId1);
    if (loginId1) {
      return "loginId Found";
    }
    return "loginId Not Found";
  }

  /* @GetMapping("save")
      public void savePassport(PassportDTO passportDTO){
          System.out.println("save passport working");
          System.out.println(passportDTO);

      }

  */
/*  @PostMapping("save")
  public String savePassport(@ModelAttribute PassportDTO passportDTO) {
    System.out.println("save passport working");
    System.out.println(passportDTO);
    // service.savePassport(passportDTO);
    return "Data ...";
  }*/

    @PostMapping(value = "save", consumes = "application/json", produces = "application/json")
    public String savePassport(@RequestBody PassportDTO passportDTO) {
        System.out.println("save passport working");
        System.out.println(passportDTO);
        return "Data ...";
    }

}
