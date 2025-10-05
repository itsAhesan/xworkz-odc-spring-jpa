package com.xworkz.passport.entity;

import lombok.Data;
import lombok.ToString;

import javax.persistence.*;

@Entity
@Data
@ToString
@Table(name = "passport_info")
@NamedQueries({
  @NamedQuery(
      name = "updateAllById",
      query =
          "update PassportEntity p set "
              + "p.loginId=:loginId,"
              + "p.password=:password, "
              + "p.confirmPassword=:confirmPassword, "
              + "p.hintQuestion=:hintQuestion, "
              + "p.hintAnswer=:hintAnswer, "
              + "p.passportOffice=:passportOffice, "
              + "p.givenName=:givenName, "
              + "p.surname=:surname, "
              + "p.dob=:dob, "
              + "p.emailId=:emailId, "
              + "p.phoneNumber=:phoneNumber, "
              + "p.loginSameAsEmail=:loginSameAsEmail "
              + "where p.passportId=:id"),
  @NamedQuery(name = "deleteById", query = "delete from PassportEntity p where p.passportId=:id"),
  @NamedQuery(
      name = "searchUniversal",
      query =
          "select p from PassportEntity p where "
              + "str(p.passportId) like :keyword or "
              + "p.givenName like :keyword or "
              + "p.surname like :keyword or "
              + "p.emailId like :keyword or "
              + "p.phoneNumber like :keyword or "
              + "p.loginId like :keyword or "
              + "p.loginSameAsEmail like :keyword or "
              + "p.passportOffice like :keyword or "
              + "p.dob like :keyword or "
              + "p.hintQuestion like :keyword or "
              + "p.hintAnswer like :keyword or "
              + "p.password like :keyword or "
              + "p.confirmPassword like :keyword")
})
public class PassportEntity {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "passport_id")
  private Integer passportId;

  @Column(name = "login_id")
  private String loginId;

  @Column(name = "password")
  private String password;

  @Column(name = "confirm_password")
  private String confirmPassword;

  @Column(name = "hint_question")
  private String hintQuestion;

  @Column(name = "hint_answer")
  private String hintAnswer;

  @Column(name = "passport_office")
  private String passportOffice;

  @Column(name = "given_name")
  private String givenName;

  @Column(name = "surname")
  private String surname;

  @Column(name = "dob")
  private String dob;

  @Column(name = "email_id")
  private String emailId;

  @Column(name = "phone_number")
  private String phoneNumber;

  @Column(name = "login_same_as_email")
  private String loginSameAsEmail;
}
