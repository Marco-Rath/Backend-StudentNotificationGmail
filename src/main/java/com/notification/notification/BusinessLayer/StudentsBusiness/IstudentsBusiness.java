package com.notification.notification.BusinessLayer.StudentsBusiness;

import com.notification.notification.DataAccesLayer.StudentsDao.studentsDao;

import java.util.List;

public interface IstudentsBusiness {
    List<studentsDao> getall();
    int save(studentsDao students);
    int update(studentsDao students);
    int delete(int id);
    studentsDao getstudentbyid(int id);
}
