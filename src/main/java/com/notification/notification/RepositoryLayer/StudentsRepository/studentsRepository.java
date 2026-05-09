package com.notification.notification.RepositoryLayer.StudentsRepository;

import com.notification.notification.DataAccesLayer.StudentsDao.studentsDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class studentsRepository implements  IuserRespository{
    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Override
    public List<studentsDao> getall() {
        String sql = "select * from Students";
        return jdbcTemplate.query(sql,
                (rs, rowNum) ->{
                    studentsDao student = new studentsDao();
                    student.setStudentid(rs.getInt("StudentID"));
                    student.setFullname(rs.getString("FullName"));
                    student.setDni(rs.getString("Dni"));
                    student.setEmail(rs.getString("Email"));
                    student.setWhatsappnumber(rs.getString("WhatsAppNumber"));
                    student.setRegistrationdate(rs.getTimestamp("RegistrationDate").toLocalDateTime());
                    return student;

                });
    }

    @Override
    public int save(studentsDao students) {
        String sql="insert into Students(FullName,Dni,Email,WhatsAppNumber) values(?,?,?,?)";
        return jdbcTemplate.update(sql,students.getFullname(),students.getDni(),students.getEmail(),students.getWhatsappnumber());
    }

    @Override
    public int update(studentsDao students) {
       String sql="update Students set FullName=?,Dni=?,Email=? ,WhatsAppNumber=?  where StudentID=? ";
       return jdbcTemplate.update(sql,students.getFullname(),students.getDni(),students.getEmail(),students.getWhatsappnumber(),students.getStudentid());
    }

    @Override
    public int delete(int id) {
       String sql="delete from Students where StudentID=?";
       return jdbcTemplate.update(sql,id);
    }

    @Override
    public studentsDao getstudentsbyid(int id) {
        String sql = "SELECT * FROM Students WHERE StudentID = ?";
        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(studentsDao.class),
                id
        );
    }



}
