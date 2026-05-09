package com.notification.notification.BusinessLayer.NotificationsBusiness;

import com.notification.notification.DataAccesLayer.NotificationsDao.notificationsDao;

import java.util.List;

public interface InotificationsBusiness {
    List<notificationsDao> getall();
    int save(notificationsDao notification);
    int update(notificationsDao notification);
    int delete(int id);
}
