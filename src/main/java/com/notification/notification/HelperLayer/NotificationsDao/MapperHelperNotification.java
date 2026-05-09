package com.notification.notification.HelperLayer.NotificationsDao;


import com.notification.notification.DataAccesLayer.NotificationsDao.notificationsDao;
import com.notification.notification.DataTransferLayer.NotificationsDto.notificationsDto;

public class MapperHelperNotification {
    public static notificationsDto toDto(notificationsDao dao){
        notificationsDto dto = new notificationsDto();

        dto.setNotificationid(dao.getNotificationid());
        dto.setStudentid(dao.getStudentid());
        dto.setMessage(dao.getMessage());
        dto.setSentdate(dao.getSentdate());
        dto.setSentbysystem(dao.isSentbysystem());
        return dto;
    }

    public static notificationsDao toDao(notificationsDto dto){
        notificationsDao dao = new notificationsDao();

        dao.setNotificationid(dto.getNotificationid());
        dao.setStudentid(dto.getStudentid());
        dao.setMessage(dto.getMessage());
        dao.setSentdate(dto.getSentdate());
        dao.setSentbysystem(dto.isSentbysystem());
        return dao;
    }

}
