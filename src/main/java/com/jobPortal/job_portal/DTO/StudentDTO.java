package com.jobPortal.job_portal.DTO;

public class StudentDTO {
    public Long id;
    public String name;
    public String email;
    public String phone;
    public String qualifiaction;
    public String resumeURL;

    public StudentDTO() {}

    public StudentDTO(Long id, String name, String email, String phone, String qualifiaction, String resumeURL) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.qualifiaction = qualifiaction;
        this.resumeURL = resumeURL;
    }
}
