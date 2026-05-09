package com.notification.notification.DataAccesLayer.NotificationsDao;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class notificationsDao {
    int notificationid;
    int studentid;
    String message;
    LocalDateTime sentdate;
    boolean sentbysystem = true;

    public int getNotificationid() {
        return notificationid;
    }

    public void setNotificationid(int notificationid) {
        this.notificationid = notificationid;
    }

    public int getStudentid() {
        return studentid;
    }

    public void setStudentid(int studentid) {
        this.studentid = studentid;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getSentdate() {
        return sentdate;
    }

    public void setSentdate(LocalDateTime sentdate) {
        this.sentdate = sentdate;
    }

    public boolean isSentbysystem() {
        return sentbysystem;
    }

    public void setSentbysystem(boolean sentbysystem) {
        this.sentbysystem = sentbysystem;
    }
}
