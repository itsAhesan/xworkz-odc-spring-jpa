package com.xworkz.ecommerce.entity;

import lombok.Data;
import lombok.ToString;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Data
@ToString
@Table(name = "user_otp")
@NamedQuery(name = "getByOtp", query = "SELECT o FROM OTPEntity o WHERE o.otp = :otp")
@NamedQuery(name = "findByEmailFromOtpEntity", query = "SELECT o FROM OTPEntity o WHERE o.email = :email")

public class OTPEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String email;
  private String otp;

  private boolean otpVerified;
  
  @Column(name = "otp_expiry_time")
  private LocalDateTime otpExpiryTime;
}
