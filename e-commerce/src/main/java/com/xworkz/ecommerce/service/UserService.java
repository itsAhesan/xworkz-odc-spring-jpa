package com.xworkz.ecommerce.service;

import com.xworkz.ecommerce.dto.UserDTO;
import com.xworkz.ecommerce.entity.OTPEntity;
import com.xworkz.ecommerce.entity.UserEntity;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;

public interface UserService {

  Boolean saveUser(UserDTO userDTO);

  boolean validateUser(UserDTO userDTO);

  UserDTO getUserByEmail(String email);

  Boolean validateEmail(String email);

  Boolean validatePhoneNumber(String phoneNumber);

  void mailSend(String email, String s);

  void saveOtp(String email, String otp);

  boolean validateOtp(String otp);

  UserEntity findByEmail(String email);

  public boolean isAccountLocked(UserEntity user);

  void updateUser(UserDTO userDTO);

  void updateOtpVerified();

  OTPEntity checkOtpVerified(String email);

  void updateOtp(OTPEntity otpEntity);
}
