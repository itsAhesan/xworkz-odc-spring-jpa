package com.xworkz.ecommerce.service;

import com.xworkz.ecommerce.config.EmailConfig;
import com.xworkz.ecommerce.dto.UserDTO;
import com.xworkz.ecommerce.entity.OTPEntity;
import com.xworkz.ecommerce.entity.UserEntity;
import com.xworkz.ecommerce.repository.UserRepository;
import com.xworkz.ecommerce.util.SecurityConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    @Override
    public void updateOtp(OTPEntity otpEntity) {


        OTPEntity byEmailFromOtpEntity = userRepository.findByEmailFromOtpEntity(otpEntity.getEmail());

        byEmailFromOtpEntity.setOtp(otpEntity.getOtp());


        System.out.println("Otp updated"+otpEntity.getOtp());
        userRepository.updateOtp(otpEntity);


    }

    @Override
    public OTPEntity checkOtpVerified(String email) {

        OTPEntity otpEntity=userRepository.findByEmailFromOtpEntity(email);

        if(otpEntity==null) {
            return null;
        }

        return otpEntity;
    }

    @Override
    public void updateOtpVerified() {

        OTPEntity otpEntity = new OTPEntity();
        otpEntity.setOtpVerified(true);
        userRepository.updateOtpVerified(otpEntity);


    }

    @Override
    public void updateUser(UserDTO userDTO) {

        UserEntity userEntity = userRepository.findByEmail(userDTO.getEmail());

        if(userEntity == null) {
            System.out.println("User not found");
        }else {
           // BeanUtils.copyProperties(userDTO, userEntity, "password","profilePic");
            System.out.println("User found");
            BeanUtils.copyProperties(userDTO, userEntity, "password");
            userRepository.update(userEntity);
            System.out.println("User updated");
        }

    }

    private static final Logger log= LoggerFactory.getLogger(UserServiceImpl.class);


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailConfig configuration;

    // ================= OTP =================
    @Override
    public boolean validateOtp(String otp) {


        OTPEntity byOtp = userRepository.getByOtp(otp);


        System.out.println("Otp : "+byOtp);
        byOtp.setOtpVerified(true);
        userRepository.updateOtpVerified(byOtp);



        return true;
    }

    @Override
    public void saveOtp(String email, String otp) {
        OTPEntity otpEntity = new OTPEntity();

        log.info("otpEntity");
        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setOtpVerified(false);
        userRepository.saveOtp(otpEntity);
    }

    @Override
    public void mailSend(String email, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setFrom("ahesanchowdhury2016@gmail.com");
        message.setSubject("Otp to login");
        message.setText("Otp for login: " + otp);
        configuration.javaMailSender().send(message);
    }

    // ================= User =================
    @Override
    public Boolean saveUser(UserDTO userDTO) {
        if (userDTO == null) return false;

        if (validateEmail(userDTO.getEmail())) {
            return false; // email exists
        }

        UserEntity userEntity = new UserEntity();
        BeanUtils.copyProperties(userDTO, userEntity, "confirmPassword");

        String encodedPassword = passwordEncoder.encode(userDTO.getPassword());
        userEntity.setPassword(encodedPassword);

        userRepository.save(userEntity);
        return true;
    }

    @Override
    public Boolean validateEmail(String email) {
        return userRepository.validateEmail(email);
    }

    @Override
    public Boolean validatePhoneNumber(String phoneNumber) {
        return userRepository.validatePhoneNumber(phoneNumber);
    }

    @Override
    public UserEntity findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Override
    public UserDTO getUserByEmail(String email) {
        UserEntity user = userRepository.findByEmail(email);
        if (user == null) return null;

        UserDTO dto = new UserDTO();


        BeanUtils.copyProperties(user,dto);

       /* dto.setEmail(user.getEmail());
        dto.setName(user.getName());
        dto.setProfilePic(user.getProfilePic());*/

        return dto;
    }

    // ================= Account Lock =================
    @Override
    public boolean validateUser(UserDTO userDTO) {
        UserEntity user = userRepository.findByEmail(userDTO.getEmail());
        if (user == null) return false;

        if (isAccountLocked(user)) {
            return false;
        }

        if (passwordEncoder.matches(userDTO.getPassword(), user.getPassword())) {
            resetFailedAttempts(user);
            return true;
        } else {
            increaseFailedAttempts(user);
            return false;
        }
    }

    public boolean isAccountLocked(UserEntity user) {
        return user.getLockTime() != null && LocalDateTime.now().isBefore(user.getLockTime());
    }

    private void resetFailedAttempts(UserEntity user) {
        user.setFailedAttempts(0);
        user.setLockTime(null);
        userRepository.update(user);
    }

    private void increaseFailedAttempts(UserEntity user) {
        int newAttempts = user.getFailedAttempts() + 1;
        user.setFailedAttempts(newAttempts);

        if (newAttempts >= SecurityConstants.MAX_FAILED_ATTEMPTS) {
            lockAccount(user);
        }
        userRepository.update(user);
    }

    private void lockAccount(UserEntity user) {
        user.setLockTime(LocalDateTime.now().plusMinutes(SecurityConstants.LOCK_DURATION_MINUTES));
       user.setFailedAttempts(0);
        userRepository.update(user);
    }
}
