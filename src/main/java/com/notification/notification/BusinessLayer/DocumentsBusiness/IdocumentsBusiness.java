package com.notification.notification.BusinessLayer.DocumentsBusiness;

import com.notification.notification.DataAccesLayer.DocumentsDao.documentsDao;

import java.util.List;

public interface IdocumentsBusiness {
    List<documentsDao> getall();
    int save(documentsDao document);
    int update(documentsDao document);
    int delete(int id);
}
