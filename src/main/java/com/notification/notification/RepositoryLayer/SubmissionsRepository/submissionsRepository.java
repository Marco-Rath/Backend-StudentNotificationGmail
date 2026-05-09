package com.notification.notification.RepositoryLayer.SubmissionsRepository;

import com.notification.notification.DataAccesLayer.SubmissionsDao.submissionsDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class submissionsRepository implements IsubmissionsRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;


    @Override
    public List<submissionsDao> getall() {
        String sql = "select * from Submissions";
        return jdbcTemplate.query(sql,
                (rs, rowNum) -> {
                submissionsDao dao = new submissionsDao();
                    dao.setSubmissionid(rs.getInt("SubmissionID"));
                    dao.setStudentid(rs.getInt("StudentID"));
                    dao.setDocumentid(rs.getInt("DocumentID"));

                    dao.setSubmissiondate(rs.getTimestamp("SubmissionDate") != null
                            ? rs.getTimestamp("SubmissionDate").toLocalDateTime()
                            : null);

                    dao.setSubmissionstatus(rs.getString("SubmissionStatus"));
                    dao.setComment(rs.getString("Comment"));
                    dao.setReviewedby(rs.getString("ReviewedBy"));

                    dao.setReviewdate(rs.getTimestamp("ReviewDate") != null
                            ? rs.getTimestamp("ReviewDate").toLocalDateTime()
                            : null);
                    return dao;

                }
                );

    }

    @Override
    public int save(submissionsDao submissions) {
       String sql="insert into Submissions(StudentID,DocumentID,SubmissionDate,SubmissionStatus,Comment,ReviewedBy,ReviewDate) values(?,?,?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                submissions.getStudentid(),
                submissions.getDocumentid(),
                submissions.getSubmissiondate() != null ? submissions.getSubmissiondate() : null,
                submissions.getSubmissionstatus(),
                submissions.getComment(),
                submissions.getReviewedby(),
                submissions.getReviewdate() != null ? submissions.getReviewdate() : null
        );
    }

    @Override
    public int update(submissionsDao submissions) {
       String sql="update Submissions set StudentID=? ,DocumentID=?,SubmissionDate=?, SubmissionStatus=?,Comment=?,ReviewedBy=?,ReviewDate=? where SubmissionID=?";
        return jdbcTemplate.update(sql,
                submissions.getStudentid(),submissions.getDocumentid(),submissions.getSubmissiondate(),submissions.getSubmissionstatus(),submissions.getComment(),submissions.getReviewedby(),submissions.getReviewdate(),submissions.getSubmissionid()
                );
    }

    @Override
    public int delete(int id) {
      String sql="delete from Submissions where SubmissionID=?";
      return jdbcTemplate.update(sql,id);
    }
}
