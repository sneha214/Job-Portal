package com.jobPortal.job_portal.DTO;

public class RecruiterDTO {
    public  Long id;
    public String name;
    public  String email;
    public String phone;
    public String companyName;
    public String companydescription;
    public  String companyWebsite;

    public RecruiterDTO(Long id,String name,String email,String phone,String companyName,String companydescription,String companyWebsite){
        this.id=id;
        this.name=name;
        this.email=email;
        this.phone=phone;
        this.companyName=companyName;
        this.companydescription=companydescription;
        this.companyWebsite=companyWebsite;
    }
    public void setId(Long id) {

    }
}
