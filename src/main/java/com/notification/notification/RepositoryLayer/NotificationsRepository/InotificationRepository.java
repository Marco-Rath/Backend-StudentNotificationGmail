package com.notification.notification.RepositoryLayer.NotificationsRepository;



import com.notification.notification.DataAccesLayer.NotificationsDao.notificationsDao;

import java.util.List;

public interface InotificationRepository {
    List<notificationsDao> getall();
    int save(notificationsDao notifications);
    int update(notificationsDao notifications);
    int delete(int id);
}
