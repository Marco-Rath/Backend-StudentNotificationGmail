package com.notification.notification.RepositoryLayer.DocumentsRepository;


import com.notification.notification.DataAccesLayer.DocumentsDao.documentsDao;

import java.util.List;

public interface IdocumentsRepository {
    List<documentsDao> getall();
    int save(documentsDao documents);
    int update(documentsDao documents);
    int delete(int id);
}
