package com.xworkz.passport.dto;

import lombok.Data;
import lombok.ToString;
import org.springframework.stereotype.Component;

import javax.persistence.Column;

@Component
@Data
@ToString
public class PassportDTO {


    private Integer passportId;

    private String loginId;


    private String password;

    private String confirmPassword;

    private String hintQuestion;

    private String hintAnswer;

    private String passportOffice;

    private String givenName;
    private String surname;

    private String dob;

    private String emailId;

    private String phoneNumber;

    private String loginSameAsEmail;




}
