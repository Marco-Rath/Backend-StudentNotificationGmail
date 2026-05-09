package com.notification.notification.HelperLayer.DocumentsDao;


import com.notification.notification.DataAccesLayer.DocumentsDao.documentsDao;
import com.notification.notification.DataTransferLayer.DocumentsDto.documentsDto;

public class MapperHelperDocuments {


    public static documentsDto toDto(documentsDao dao){
        documentsDto dto = new documentsDto();
        dto.setDocumentid(dao.getDocumentid());
        dto.setDocumentname(dao.getDocumentname());
        dto.setDescription(dao.getDescription());
        dto.setIsmandatory(dao.isIsmandatory());
        dto.setFaculty(dao.getFaculty());
        return dto;
    }

    public static documentsDao toDao(documentsDto dto){
        documentsDao dao = new documentsDao();
        dao.setDocumentid(dto.getDocumentid());
        dao.setDocumentname(dto.getDocumentname());
        dao.setDescription(dto.getDescription());
        dao.setIsmandatory(dto.isIsmandatory());
        dao.setFaculty(dto.getFaculty());
        return dao;
    }

}
