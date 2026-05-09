package com.notification.notification.RepositoryLayer.AdminsRepository;



import com.notification.notification.DataAccesLayer.AdminsDao.adminsDao;

import java.util.List;

public interface IadminsRepository {
    List<adminsDao> getall();
    int save(adminsDao admins);
    int update(adminsDao admins);
    int delete(int id);
    adminsDao login(adminsDao admins);
}
