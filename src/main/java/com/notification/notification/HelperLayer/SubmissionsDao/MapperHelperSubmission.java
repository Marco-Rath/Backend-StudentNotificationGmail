package com.notification.notification.HelperLayer.SubmissionsDao;


import com.notification.notification.DataAccesLayer.SubmissionsDao.submissionsDao;
import com.notification.notification.DataTransferLayer.SubmissionsDto.submissionsDto;

public class MapperHelperSubmission {
    public static submissionsDto toDto(submissionsDao dao){
        submissionsDto dto = new submissionsDto();

        dto.setSubmissionid(dao.getSubmissionid());
        dto.setStudentid(dao.getStudentid());
        dto.setDocumentid(dao.getDocumentid());
        dto.setSubmissiondate(dao.getSubmissiondate());
        dto.setSubmissionstatus(dao.getSubmissionstatus());
        dto.setComment(dao.getComment());
        dto.setReviewedby(dao.getReviewedby());
        dto.setReviewdate(dao.getReviewdate());
        return dto;
    }

    public static submissionsDao toDao(submissionsDto dto){
        submissionsDao dao = new submissionsDao();

        dao.setSubmissionid(dto.getSubmissionid());
        dao.setStudentid(dto.getStudentid());
        dao.setDocumentid(dto.getDocumentid());
        dao.setSubmissiondate(dto.getSubmissiondate());
        dao.setSubmissionstatus(dto.getSubmissionstatus());
        dao.setComment(dto.getComment());
        dao.setReviewedby(dto.getReviewedby());
        dao.setReviewdate(dto.getReviewdate());
        return dao;
    }
}
