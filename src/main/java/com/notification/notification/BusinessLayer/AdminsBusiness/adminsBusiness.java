package com.notification.notification.BusinessLayer.AdminsBusiness;

import com.notification.notification.DataAccesLayer.AdminsDao.adminsDao;
import com.notification.notification.RepositoryLayer.AdminsRepository.adminsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class adminsBusiness implements  IadminsBusiness{

    @Autowired
    private adminsRepository adminsrepository;


    @Override
    public List<adminsDao> getall() {
        return adminsrepository.getall();
    }

    @Override
    public int save(adminsDao admin) {
        return adminsrepository.save(admin);
    }

    @Override
    public int update(adminsDao admin) {
        return adminsrepository.update(admin);
    }

    @Override
    public int delete(int id) {
        return adminsrepository.delete(id);
    }

    @Override
    public adminsDao login(adminsDao admin) {
        return adminsrepository.login(admin);
    }
}
