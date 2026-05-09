package com.notification.notification.RepositoryLayer.StudentsRepository;

import com.notification.notification.DataAccesLayer.StudentsDao.studentsDao;

import java.util.List;

public interface IuserRespository {
    List<studentsDao> getall();
    int save(studentsDao students);
    int update(studentsDao students);
    int delete(int id);
    studentsDao getstudentsbyid(int id);

}
