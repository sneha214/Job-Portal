package com.jobPortal.job_portal.DTO;

import com.jobPortal.job_portal.Enum.Status;

import java.time.LocalDate;
import java.util.Date;

public class ApplicationDTO {


    public Long id;

    public  Long studentId;
    public Long jobId;
    public String resumeURL;
    public Status status;

    public LocalDate appliedDate;


    public ApplicationDTO(Long id, Long studentId, Long jobId, String resumeURL, Status status, LocalDate appliedDate) {
        this.id=id;
        this.studentId=studentId;
        this.jobId=jobId;
        this.resumeURL=resumeURL;
        this.status= status;
        this.appliedDate=appliedDate;
    }

}
