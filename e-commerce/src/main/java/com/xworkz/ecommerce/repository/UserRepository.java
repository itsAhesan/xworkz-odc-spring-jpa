package com.xworkz.ecommerce.repository;

import com.xworkz.ecommerce.entity.OTPEntity;
import com.xworkz.ecommerce.entity.UserEntity;

public interface UserRepository {
    Boolean save(UserEntity entity);

    UserEntity findByEmail(String email);

    Boolean validateEmail(String email);

    Boolean validatePhoneNumber(String phoneNumber);

    void saveOtp(OTPEntity otpEntity);

    OTPEntity getByOtp(String otp);

    UserEntity update(UserEntity user);

    void updateOtpVerified(OTPEntity otpEntity);

    OTPEntity findByEmailFromOtpEntity(String email);

    void updateOtp(OTPEntity otpEntity);
}
