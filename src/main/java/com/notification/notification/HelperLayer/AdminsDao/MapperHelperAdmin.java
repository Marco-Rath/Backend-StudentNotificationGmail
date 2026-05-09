package com.notification.notification.HelperLayer.AdminsDao;


import com.notification.notification.DataAccesLayer.AdminsDao.adminsDao;
import com.notification.notification.DataTransferLayer.AdminsDto.adminsDto;

public class MapperHelperAdmin {
    public static adminsDto toDto(adminsDao dao){
        adminsDto dto = new adminsDto();

        dto.setAdminid(dao.getAdminid());
        dto.setFullname(dao.getFullname());
        dto.setUsername(dao.getUsername());
        dto.setPasswordhash(dao.getPasswordhash());
        dto.setEmail(dao.getEmail());
        return dto;
    }

    public static adminsDao toDao(adminsDto dto){
        adminsDao dao = new adminsDao();
        dao.setAdminid(dto.getAdminid());
        dao.setFullname(dto.getFullname());
        dao.setUsername(dto.getUsername());
        dao.setPasswordhash(dto.getPasswordhash());
        dao.setEmail(dto.getEmail());
        return dao;
    }
}
