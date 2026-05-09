package com.notification.notification.BusinessLayer.NotificationsBusiness;

import com.notification.notification.DataAccesLayer.NotificationsDao.notificationsDao;
import com.notification.notification.RepositoryLayer.NotificationsRepository.notificationsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class notificationsBusiness implements  InotificationsBusiness{

    @Autowired
    private notificationsRepository notificationsrepository;


    @Override
    public List<notificationsDao> getall() {
        return notificationsrepository.getall();
    }

    @Override
    public int save(notificationsDao notification) {
        return notificationsrepository.save(notification);
    }

    @Override
    public int update(notificationsDao notification) {
        return notificationsrepository.update(notification);
    }

    @Override
    public int delete(int id) {
        return notificationsrepository.delete(id);
    }
}
