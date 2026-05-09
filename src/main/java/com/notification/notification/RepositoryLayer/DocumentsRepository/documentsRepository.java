package com.notification.notification.RepositoryLayer.DocumentsRepository;


import com.notification.notification.DataAccesLayer.DocumentsDao.documentsDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class documentsRepository implements IdocumentsRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<documentsDao> getall() {
        String sql = "select * from Documents";
        return jdbcTemplate.query(sql,
               (rs, rowNum) ->{
                documentsDao dao = new documentsDao();
                dao.setDocumentid(rs.getInt("DocumentID"));
                dao.setDocumentname(rs.getString("DocumentName"));
                dao.setDescription(rs.getString("Description"));
                dao.setIsmandatory(rs.getBoolean("IsMandatory"));
                dao.setFaculty(rs.getString("Faculty"));
                return dao;
               }
                );
    }

    @Override
    public int save(documentsDao documents) {
        String sql="insert into Documents (DocumentName,Description,IsMandatory,Faculty) values (?,?,?,?)";
        return jdbcTemplate.update(sql,documents.getDocumentname(),documents.getDescription(),documents.isIsmandatory(),documents.getFaculty());
    }

    @Override
    public int update(documentsDao documents) {
        String sql="update Documents set DocumentName=?,Description=?,IsMandatory=?,Faculty=? where DocumentID=? ";
        return jdbcTemplate.update(sql, documents.getDocumentname(),documents.getDescription(),documents.isIsmandatory(),documents.getFaculty(),documents.getDocumentid());
    }

    @Override
    public int delete(int id) {
        String sql="delete from Documents where DocumentID=?";
        return jdbcTemplate.update(sql,id);
    }
}
