package com.xworkz.passport.service;

import com.xworkz.passport.dto.PassportDTO;
import com.xworkz.passport.entity.PassportEntity;

import java.util.List;

public interface PassportService {
    void savePassport(PassportDTO passportDTO);

    Boolean checkEmail(String mail);

    Boolean checkPhone(String phone);

    Boolean checkLoginId(String loginId);

    List<PassportDTO> viewAllPassports();

    PassportDTO viewPassport(Integer id);

    PassportDTO editByIdQuery(Integer id);

    void updatePassport(PassportDTO passportDTO);

    void deletePassport(Integer id);

    List<PassportDTO> searchUniversal(String keyword);
}
