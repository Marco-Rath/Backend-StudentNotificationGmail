package com.notification.notification.BusinessLayer.SubmissionsBusiness;

import com.notification.notification.DataAccesLayer.SubmissionsDao.submissionsDao;
import com.notification.notification.RepositoryLayer.SubmissionsRepository.submissionsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class submissionsBusiness implements IsubmissionsBusiness {
    @Autowired
    private submissionsRepository submissionsrepository;


    @Override
    public List<submissionsDao> getall() {
        return submissionsrepository.getall();
    }

    @Override
    public int save(submissionsDao submission) {
        return submissionsrepository.save(submission);
    }

    @Override
    public int update(submissionsDao submission) {
        return submissionsrepository.update(submission);
    }

    @Override
    public int delete(int id) {
        return submissionsrepository.delete(id);
    }
}
