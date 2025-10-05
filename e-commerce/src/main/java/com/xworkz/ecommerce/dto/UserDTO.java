package com.xworkz.ecommerce.dto;

import lombok.Data;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Component;

import javax.validation.constraints.*;
import java.time.LocalDate;

@Component
@Data
@ToString
public class UserDTO {

  private Long id;

  @NotBlank(message = "Name is required")
  @Size(min = 3, message = "Name must be at least 3 characters long")
  private String name;

  @NotBlank(message = "Email is required")
  @Email(message = "Invalid email format")
  private String email;

  @NotBlank(message = "Phone number is required")
  @Pattern(regexp = "^[0-9]{10}$", message = "Phone number must be 10 digits")
  private String phoneNumber;

  @NotNull(message = "Date of Birth is required")
  @DateTimeFormat(pattern = "yyyy-MM-dd")
  private LocalDate dob;

  @NotBlank(message = "Gender is required")
  private String gender;

  @NotBlank(message = "State is required")
  private String state;

  @NotBlank(message = "Address is required")
  @Size(min = 5, message = "Address must be at least 5 characters long")
  private String address;

  @NotBlank(message = "Password is required")
  @Size(min = 8, message = "Password must be at least 8 characters long")
  private String password;

  @NotBlank(message = "Confirm Password is required")
  private String confirmPassword;

  private String profilePic;

  private String city;

  private String pincode;


}
