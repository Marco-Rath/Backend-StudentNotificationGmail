package com.notification.notification.ServiceLayer.DocumentsService;

import com.notification.notification.DataTransferLayer.DocumentsDto.documentsDto;

import java.util.List;

public interface IdocumentsService {
    List<documentsDto> getall();
    int save(documentsDto document);
    int update(documentsDto document);
    int delete(int id);
}
