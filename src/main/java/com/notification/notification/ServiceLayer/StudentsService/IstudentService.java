package com.notification.notification.ServiceLayer.StudentsService;

import com.notification.notification.DataTransferLayer.StudentsDto.studentsDto;

import java.util.List;

public interface IstudentService {
    List<studentsDto> getall();
    int save(studentsDto student);
    int update(studentsDto student);
    int delete(int id);
    studentsDto getstudentbyid(int id);
}
