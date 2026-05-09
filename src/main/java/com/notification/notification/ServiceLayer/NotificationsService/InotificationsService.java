package com.notification.notification.ServiceLayer.NotificationsService;

import com.notification.notification.DataTransferLayer.NotificationsDto.notificationsDto;

import java.util.List;

public interface InotificationsService {
    List<notificationsDto> getall();
    int save(notificationsDto notification);
    int update(notificationsDto notification);
    int delete(int id);
}
