package com.notification.notification.RepositoryLayer.AdminsRepository;

import com.notification.notification.DataAccesLayer.AdminsDao.adminsDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class adminsRepository implements IadminsRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<adminsDao> getall() {
        String sql = "SELECT *  FROM Admins";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            adminsDao dao = new adminsDao();
            dao.setAdminid(rs.getInt("AdminID"));
            dao.setFullname(rs.getString("FullName"));
            dao.setUsername(rs.getString("Username"));
            dao.setPasswordhash(rs.getString("PasswordHash"));
            dao.setEmail(rs.getString("Email"));
            return dao;
        });
    }


    @Override
    public int save(adminsDao admins) {
       String sql="insert into Admins(FullName,Username,PasswordHash,Email) values(?,?,?,?)";
       return jdbcTemplate.update(sql, admins.getFullname(), admins.getUsername(), admins.getPasswordhash(), admins.getEmail());

    }

    @Override
    public int update(adminsDao admins) {

        String sql="update Admins set FullName=?,Username=?,PasswordHash=?,Email=? where AdminID=?";
        return jdbcTemplate.update(sql,
                admins.getFullname(),admins.getUsername(),admins.getPasswordhash(),admins.getEmail(),admins.getAdminid()
                );

    }

    @Override
    public int delete(int id) {
        String sql="delete from Admins where AdminID=?";
        return jdbcTemplate.update(sql, id);
    }

    @Override
    public adminsDao login(adminsDao admins) {
        String sql="select * from Admins where  Username=? and PasswordHash=?";
        return jdbcTemplate.queryForObject(sql, BeanPropertyRowMapper.newInstance(adminsDao.class),admins.getUsername(),admins.getPasswordhash());
    }
}
