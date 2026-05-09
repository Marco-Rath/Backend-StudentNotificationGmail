package com.notification.notification.BusinessLayer.DocumentsBusiness;


import com.notification.notification.DataAccesLayer.DocumentsDao.documentsDao;
import com.notification.notification.RepositoryLayer.DocumentsRepository.documentsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class documentsBusiness implements IdocumentsBusiness{
    @Autowired
    private documentsRepository documentsrepository;

    @Override
    public List<documentsDao> getall() {
        return documentsrepository.getall();
    }

    @Override
    public int save(documentsDao document) {
        return documentsrepository.save(document);
    }

    @Override
    public int update(documentsDao document) {
        return documentsrepository.update(document);
    }

    @Override
    public int delete(int id) {
        return documentsrepository.delete(id);
    }
}
