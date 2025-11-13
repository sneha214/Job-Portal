package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.RecruiterDTO;
import com.jobPortal.job_portal.Entity.Recruiter;
import com.jobPortal.job_portal.Repository.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class RecruiterService {
    @Autowired
    private RecruiterRepository recruiterRepository;
public RecruiterDTO createRecruiter(RecruiterDTO dto){
    Recruiter recruiter=new Recruiter(dto.id,dto.name,dto.email,dto.phone,dto.companyName, dto.companydescription,dto.companyWebsite);
recruiter=recruiterRepository.save(recruiter);
//dto.setId(recruiter.getId());
    return  dto;
}
public RecruiterDTO getRecruiterByEmail(String email) {
    Recruiter recruiter = recruiterRepository.findByEmail(email).orElse(null);

    if (recruiter == null) return null;
    return new RecruiterDTO(
            recruiter.getId(),
            recruiter.getName(),
            recruiter.getEmail(),
            recruiter.getPhone(),
            recruiter.getCompanyName(),
            recruiter.getCompanydescription(),
            recruiter.getCompanyWebsite());

}
    public RecruiterDTO getRecruiterById(Long id) {
        Recruiter recruiter = recruiterRepository.findById(id).orElse(null);
        if (recruiter == null) return null;

        return new RecruiterDTO(
                recruiter.getId(),
                recruiter.getName(),
                recruiter.getEmail(),
                recruiter.getPhone(),
                recruiter.getCompanyName(),
                recruiter.getCompanydescription(),
                recruiter.getCompanyWebsite()
        );
    }


    }


