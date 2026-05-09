package com.notification.notification.ServiceLayer.SubmissionsService;

import com.notification.notification.BusinessLayer.SubmissionsBusiness.submissionsBusiness;
import com.notification.notification.DataTransferLayer.SubmissionsDto.submissionsDto;
import com.notification.notification.HelperLayer.SubmissionsDao.MapperHelperSubmission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class submissionsService implements  IsubmissionsService{

    @Autowired
    private submissionsBusiness submissionsbusiness;

    @Override
    public List<submissionsDto> getall() {
        return submissionsbusiness.getall()
                .stream()
                .map(MapperHelperSubmission::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public int save(submissionsDto submission) {
        return submissionsbusiness.save(MapperHelperSubmission.toDao(submission));
    }

    @Override
    public int update(submissionsDto submission) {
        return submissionsbusiness.update(MapperHelperSubmission.toDao(submission));
    }

    @Override
    public int delete(int id) {
        return submissionsbusiness.delete(id);
    }
}
