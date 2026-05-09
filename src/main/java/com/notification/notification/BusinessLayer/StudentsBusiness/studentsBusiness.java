package com.notification.notification.BusinessLayer.StudentsBusiness;

import com.notification.notification.DataAccesLayer.StudentsDao.studentsDao;
import com.notification.notification.RepositoryLayer.StudentsRepository.studentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class studentsBusiness implements IstudentsBusiness{
    @Autowired
    private studentsRepository studentrepository;

    @Override
    public List<studentsDao> getall() {
        return studentrepository.getall();
    }

    @Override
    public int save(studentsDao students) {
       return studentrepository.save(students);
    }

    @Override
    public int update(studentsDao students) {
        return studentrepository.update(students);
    }

    @Override
    public int delete(int id) {
        return studentrepository.delete(id);
    }

    @Override
    public studentsDao getstudentbyid(int id) {
        return studentrepository.getstudentsbyid(id);
    }
}
