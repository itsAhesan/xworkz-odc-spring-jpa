package com.xworkz.ecommerce.restcontroller;

import com.xworkz.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/")
public class UserRestController {

  @Autowired private UserService userService;

  @GetMapping("checkEmail")
  public String checkEmail(@RequestParam("email") String email) {
    System.out.println("Email: " + email);

    Boolean e = userService.validateEmail(email);

    System.out.println("e: " + e);
    if (!e) {
      return "";
    } else {
      return "Email already exists!";
    }
  }

  @GetMapping("checkPhoneNumber")
  public String checkPhoneNumber(@RequestParam("phoneNumber") String phoneNumber) {
    System.out.println("PhoneNumber: " + phoneNumber);

    Boolean p = userService.validatePhoneNumber(phoneNumber);

    System.out.println("p: " + p);
    if (!p) {
      return "";
    } else {
      return "Phone number already exists!";
    }
  }

  private final RestTemplate restTemplate;

  public UserRestController(RestTemplate restTemplate) {
    this.restTemplate = restTemplate;
  }

  @GetMapping("pincode/{city}")
  public ResponseEntity<?> getPincode(@PathVariable String city) {
    try {
      String url = "https://api.postalpincode.in/postoffice/" + city;
      System.out.println("Fetching pincodes from: " + url);

      String response = restTemplate.getForObject(url, String.class);

      System.out.println("Response: " + response);
      return ResponseEntity.ok(response);

    } catch (Exception e) {
      e.printStackTrace(); // log root cause
      return ResponseEntity.status(502)
              .body("{\"error\":\"Failed to fetch pincode: " + e.getMessage() + "\"}");
    }
  }


/*  @GetMapping("pincode/{city}")
  public ResponseEntity<String> getPincode(@PathVariable String city) {
    String url = "https://api.postalpincode.in/postoffice/" + city;
    RestTemplate restTemplate = new RestTemplate();
    String response = restTemplate.getForObject(url, String.class);
    return ResponseEntity.ok(response);
  }*/

}
