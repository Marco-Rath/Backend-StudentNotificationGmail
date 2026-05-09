package com.notification.notification.ServiceLayer.AdminsService;

import com.notification.notification.DataTransferLayer.AdminsDto.adminsDto;

import java.util.List;

public interface IadminsService {
    List<adminsDto> getall();
    int save(adminsDto admin);
    int update(adminsDto admin);
    int delete(int id);
    adminsDto login(adminsDto admin);
}
