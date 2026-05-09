package com.notification.notification.ServiceLayer.StudentsService;

import com.notification.notification.BusinessLayer.StudentsBusiness.studentsBusiness;
import com.notification.notification.DataTransferLayer.StudentsDto.studentsDto;
import com.notification.notification.HelperLayer.StudentsDao.MapperHelperStudent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class studentService implements IstudentService {
    @Autowired
    private studentsBusiness studentsbusiness;

    @Override
    public List<studentsDto> getall() {
        return studentsbusiness.getall()
                .stream()
                .map(MapperHelperStudent::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public int save(studentsDto student) {
        return studentsbusiness.save(MapperHelperStudent.toDao(student));
    }

    @Override
    public int update(studentsDto student) {
        return studentsbusiness.update(MapperHelperStudent.toDao(student));
    }

    @Override
    public int delete(int id) {
        return studentsbusiness.delete(id);
    }

    @Override
    public studentsDto getstudentbyid(int id) {
        return MapperHelperStudent.toDto(studentsbusiness.getstudentbyid(id));
    }
}
