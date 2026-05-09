package com.notification.notification.ServiceLayer.NotificationsService;

import com.notification.notification.BusinessLayer.NotificationsBusiness.notificationsBusiness;
import com.notification.notification.DataTransferLayer.NotificationsDto.notificationsDto;
import com.notification.notification.HelperLayer.NotificationsDao.MapperHelperNotification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class notificationsService implements  InotificationsService{

    @Autowired
    private notificationsBusiness notificationsbusiness;


    @Override
    public List<notificationsDto> getall() {
        return notificationsbusiness.getall()
                .stream()
                .map(MapperHelperNotification::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public int save(notificationsDto notification) {
        return notificationsbusiness.save(MapperHelperNotification.toDao(notification));
    }

    @Override
    public int update(notificationsDto notification) {
        return notificationsbusiness.update(MapperHelperNotification.toDao(notification));
    }

    @Override
    public int delete(int id) {
        return notificationsbusiness.delete(id);
    }
}
