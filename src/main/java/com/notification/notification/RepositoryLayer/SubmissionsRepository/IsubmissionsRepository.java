package com.notification.notification.RepositoryLayer.SubmissionsRepository;


import com.notification.notification.DataAccesLayer.SubmissionsDao.submissionsDao;

import java.util.List;

public interface IsubmissionsRepository {
    List<submissionsDao> getall();
    int save(submissionsDao submissions);
    int update(submissionsDao submissions);
    int delete(int id);
}
