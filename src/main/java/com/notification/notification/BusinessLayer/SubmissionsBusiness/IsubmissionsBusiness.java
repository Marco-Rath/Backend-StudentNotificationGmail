package com.notification.notification.BusinessLayer.SubmissionsBusiness;

import com.notification.notification.DataAccesLayer.SubmissionsDao.submissionsDao;

import java.util.List;

public interface IsubmissionsBusiness {
    List<submissionsDao> getall();
    int save(submissionsDao submission);
    int update(submissionsDao submission);
    int delete(int id);
}
