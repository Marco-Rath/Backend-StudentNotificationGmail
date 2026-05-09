package com.notification.notification.ServiceLayer.SubmissionsService;

import com.notification.notification.DataTransferLayer.SubmissionsDto.submissionsDto;

import java.util.List;

public interface IsubmissionsService {
    List<submissionsDto> getall();
    int save(submissionsDto submission);
    int update(submissionsDto submission);
    int delete(int id);
}
