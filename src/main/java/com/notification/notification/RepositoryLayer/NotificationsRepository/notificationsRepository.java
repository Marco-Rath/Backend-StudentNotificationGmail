package com.notification.notification.RepositoryLayer.NotificationsRepository;

import com.notification.notification.DataAccesLayer.NotificationsDao.notificationsDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

@Repository
public class notificationsRepository implements InotificationRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public List<notificationsDao> getall() {
        String sql = "SELECT * FROM Notifications";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            notificationsDao notification = new notificationsDao();
            notification.setNotificationid(rs.getInt("NotificationID"));
            notification.setStudentid(rs.getInt("StudentID"));
            notification.setMessage(rs.getString("Message"));
            Timestamp sentDate = rs.getTimestamp("SentDate");
            if (sentDate != null) {
                notification.setSentdate(sentDate.toLocalDateTime());
            }
            notification.setSentbysystem(rs.getBoolean("SentBySystem"));
            return notification;
        });
    }


    @Override
    public int save(notificationsDao notifications) {
        String sql = "INSERT INTO Notifications(StudentID, Message, SentDate, SentBySystem) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                notifications.getStudentid(),
                notifications.getMessage(),
                Timestamp.valueOf(notifications.getSentdate()),
                notifications.isSentbysystem()
        );
    }


    @Override
    public int update(notificationsDao notifications) {
       String sql="update Notifications set StudentID=?, Message=?, SentBySystem=? where NotificationID=?";
       return jdbcTemplate.update(sql,
               notifications.getStudentid(),notifications.getMessage(),notifications.isSentbysystem(),notifications.getNotificationid()
               );
    }

    @Override
    public int delete(int id) {
        String sql="delete from Notifications where NotificationID=?";
        return jdbcTemplate.update(sql,id);
    }
}
