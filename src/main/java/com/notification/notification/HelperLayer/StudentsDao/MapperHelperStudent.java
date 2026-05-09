package com.notification.notification.HelperLayer.StudentsDao;

import com.notification.notification.DataAccesLayer.StudentsDao.studentsDao;
import com.notification.notification.DataTransferLayer.StudentsDto.studentsDto;

public class MapperHelperStudent {
    public static studentsDto toDto(studentsDao dao){
        studentsDto dto = new studentsDto();
        dto.setStudentid(dao.getStudentid());
        dto.setFullname(dao.getFullname());
        dto.setDni(dao.getDni());
        dto.setEmail(dao.getEmail());
        dto.setWhatsappnumber(dao.getWhatsappnumber());
        dto.setRegistrationdate(dao.getRegistrationdate());
        return dto;
    }

    public static studentsDao toDao(studentsDto dto){
        studentsDao dao = new studentsDao();
        dao.setStudentid(dto.getStudentid());
        dao.setFullname(dto.getFullname());
        dao.setDni(dto.getDni());
        dao.setEmail(dto.getEmail());
        dao.setWhatsappnumber(dto.getWhatsappnumber());
        dao.setRegistrationdate(dto.getRegistrationdate());
        return dao;
    }


}
