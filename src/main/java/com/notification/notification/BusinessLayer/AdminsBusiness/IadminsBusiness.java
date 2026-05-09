package com.notification.notification.BusinessLayer.AdminsBusiness;

import com.notification.notification.DataAccesLayer.AdminsDao.adminsDao;

import java.util.List;

public interface IadminsBusiness {
    List<adminsDao> getall();
    int save(adminsDao admin);
    int update(adminsDao admin);
    int delete(int id);
    adminsDao login(adminsDao admin);

}
