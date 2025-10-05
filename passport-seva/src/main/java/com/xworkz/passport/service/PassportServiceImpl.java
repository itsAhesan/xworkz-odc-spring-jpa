package com.xworkz.passport.service;

import com.xworkz.passport.dto.PassportDTO;
import com.xworkz.passport.entity.PassportEntity;
import com.xworkz.passport.repo.PassportRepo;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PassportServiceImpl implements PassportService {
    @Override
    public void deletePassport(Integer id) {

        boolean deleted = passportRepo.deletePassport(id);
        if (deleted) {
            System.out.println("Data Deleted");
        }
        System.out.println("Data Not Deleted");

    }

    @Override
    public List<PassportDTO> searchUniversal(String keyword) {

        List<PassportEntity> passportEntities = passportRepo.searchUniversal(keyword);
        if (passportEntities != null) {
            List<PassportDTO> passportDTOS = new ArrayList<>();
            for (PassportEntity passportEntity : passportEntities) {
                PassportDTO passportDTO = new PassportDTO();
                BeanUtils.copyProperties(passportEntity, passportDTO);
                passportDTOS.add(passportDTO);
            }
            return passportDTOS;
        }




        return Collections.emptyList();
    }

    @Override
    public PassportDTO editByIdQuery(Integer id) {

        PassportEntity passportEntity = passportRepo.editByIdQuery(id);

        if (passportEntity != null) {
            PassportDTO passportDTO = new PassportDTO();
            BeanUtils.copyProperties(passportEntity, passportDTO);
            return passportDTO;
        }


        return null;
    }

    @Override
    public void updatePassport(PassportDTO passportDTO) {

        PassportEntity entity=new PassportEntity();
        BeanUtils.copyProperties(passportDTO,entity);
        Boolean b = passportRepo.updatePassport(entity);

        if (b) {
            System.out.println("Data Updated");
        }
        System.out.println("Data Not Updated");


    }

    @Autowired
    private PassportRepo passportRepo;

    @Override
    public void savePassport(PassportDTO passportDTO) {

        PassportEntity entity = new PassportEntity();

        BeanUtils.copyProperties(passportDTO, entity);

        boolean saved = passportRepo.savePassport(entity);
        if (saved) {
            System.out.println("Data Saved");
        }


    }

    @Override
    public Boolean checkEmail(String mail) {

        PassportEntity entity = new PassportEntity();

        entity.setEmailId(mail);

        PassportEntity entity1 = passportRepo.checkEmail(entity.getEmailId());

        System.out.println("Entity ====" + entity1);
      /*  PassportDTO dto=new PassportDTO();
        BeanUtils.copyProperties(entity1,dto);*/

        System.out.println("Bean ====");

        if (entity1 == null) {
            return false;
        }


        return true;
    }

    @Override
    public Boolean checkPhone(String phone) {

        //  PassportEntity entity=new PassportEntity();

        // entity.setPhoneNumber(phone);

        Boolean entity1 = passportRepo.checkPhone(phone);
        System.out.println("Entity ====" + entity1);

        if (entity1) {
            return true;
        }


        return false;
    }

    @Override
    public Boolean checkLoginId(String loginId) {

        Boolean entity1 = passportRepo.checkLoginId(loginId);
        System.out.println("Entity ====" + entity1);

        if (entity1) {
            return true;
        }

        return false;
    }

    @Override
    public List<PassportDTO> viewAllPassports() {

        List<PassportEntity> passportEntities = passportRepo.viewAllPassports();

        System.out.println("Entity ====" + passportEntities);

        if (!passportEntities.isEmpty()) {
            List<PassportDTO> passportDTOs = new ArrayList<>();

            for (PassportEntity passportEntity : passportEntities) {
                PassportDTO passportDTO = new PassportDTO();
                BeanUtils.copyProperties(passportEntity, passportDTO);
                passportDTOs.add(passportDTO);

            }
            System.out.println("Bean ====" + passportDTOs);
            return passportDTOs;

        }


        return Collections.emptyList();
    }

    @Override
    public PassportDTO viewPassport(Integer id) {

        PassportEntity passportEntity = passportRepo.viewPassport(id);

        System.out.println("Entity ====" + passportEntity);

        if (passportEntity != null) {
            PassportDTO passportDTO = new PassportDTO();
            BeanUtils.copyProperties(passportEntity, passportDTO);
            return passportDTO;
        }


        return null;
    }
}
