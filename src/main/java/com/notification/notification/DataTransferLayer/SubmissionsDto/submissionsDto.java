package com.notification.notification.DataTransferLayer.SubmissionsDto;

import java.time.LocalDateTime;

public class submissionsDto {
    int submissionid;
    int studentid;
    int documentid;
    LocalDateTime submissiondate;
    String submissionstatus;
    String comment;
    String reviewedby;
    LocalDateTime reviewdate;

    public int getSubmissionid() {
        return submissionid;
    }

    public void setSubmissionid(int submissionid) {
        this.submissionid = submissionid;
    }

    public int getStudentid() {
        return studentid;
    }

    public void setStudentid(int studentid) {
        this.studentid = studentid;
    }

    public int getDocumentid() {
        return documentid;
    }

    public void setDocumentid(int documentid) {
        this.documentid = documentid;
    }

    public LocalDateTime getSubmissiondate() {
        return submissiondate;
    }

    public void setSubmissiondate(LocalDateTime submissiondate) {
        this.submissiondate = submissiondate;
    }

    public String getSubmissionstatus() {
        return submissionstatus;
    }

    public void setSubmissionstatus(String submissionstatus) {
        this.submissionstatus = submissionstatus;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public String getReviewedby() {
        return reviewedby;
    }

    public void setReviewedby(String reviewedby) {
        this.reviewedby = reviewedby;
    }

    public LocalDateTime getReviewdate() {
        return reviewdate;
    }

    public void setReviewdate(LocalDateTime reviewdate) {
        this.reviewdate = reviewdate;
    }
}
