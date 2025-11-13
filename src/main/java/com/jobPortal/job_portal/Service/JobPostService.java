package com.jobPortal.job_portal.Service;


import java.util.List;
import java.util.stream.Collectors;

import com.jobPortal.job_portal.DTO.JobPostDTO;
import com.jobPortal.job_portal.Entity.JobPost;
import com.jobPortal.job_portal.Repository.JobPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;



@Service

public class JobPostService {

    @Autowired
    private JobPostRepository jobPostRepository;

    public JobPostDTO postJob(JobPostDTO dto) {
        JobPost jobPost = new JobPost(
                dto.getId(),
                dto.getJobTitle(),
                dto.getJobType(),
                dto.getJobDescription(),
                dto.getJobLocation(),
                dto.getCompanyName(),
                dto.getPostedByEmail(),
                dto.getPostedDate());

        JobPost saved =jobPostRepository.save(jobPost);
        return mapToDTO(saved);
    }
    public JobPost createJobPost(JobPost jobPost) {
        return jobPostRepository.save(jobPost);
    }


    public List<JobPostDTO>getByPostedByEmail(String email){
        return jobPostRepository.findByPostedByEmail(email).stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    public List<JobPostDTO>getByJobTitle(String jobTitle){
        return jobPostRepository.findByJobTitle(jobTitle).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    public List<JobPostDTO>getByJobType(String jobType){
        return jobPostRepository.findByJobType(jobType).stream().map(this::mapToDTO).collect(Collectors.toList());
    }
    public List<JobPostDTO>getByCompanyName(String companyName){
        return jobPostRepository.findByCompanyName(companyName).stream().map(this::mapToDTO).collect(Collectors.toList());
    }

    private JobPostDTO mapToDTO(JobPost jobPost) {
        return new JobPostDTO(
                jobPost.getId(),
                jobPost.getJobTitle(),
                jobPost.getJobType(),
                jobPost.getJobDescription(),
                jobPost.getJobLocation(),
                jobPost.getCompanyName(),
                jobPost.getPostedByEmail(),
                jobPost.getPostedDate()
        );
    }
}
