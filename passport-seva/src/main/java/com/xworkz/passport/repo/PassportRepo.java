package com.xworkz.passport.repo;

import com.xworkz.passport.entity.PassportEntity;

import java.util.List;

public interface PassportRepo {

    public Boolean savePassport(PassportEntity passportEntity);

    PassportEntity checkEmail(String entity);

    Boolean checkPhone(String phone);

    Boolean checkLoginId(String loginId);

    List<PassportEntity> viewAllPassports();

    PassportEntity viewPassport(Integer id);

    PassportEntity editByIdQuery(Integer id);

    Boolean updatePassport(PassportEntity entity);

    boolean deletePassport(Integer id);

    List<PassportEntity> searchUniversal(String keyword);
}
