package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.JobPostDTO;
import com.jobPortal.job_portal.Entity.JobPost;
import com.jobPortal.job_portal.Enum.JobType;
import com.jobPortal.job_portal.Repository.JobPostRepository;
import com.jobPortal.job_portal.Service.JobPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/jobPosts")
public class JobPostController {

    @Autowired
    private JobPostService jobPostService;

    // ✅ Create job post via service
    @PostMapping
    public ResponseEntity<JobPost> createJobPost(@RequestBody JobPost jobPost) {
        JobPost saved = jobPostService.createJobPost(jobPost);
        return ResponseEntity.ok(saved);
    }

    @GetMapping("/recruiter")
    public ResponseEntity<List<JobPostDTO>> getByPostedEmail(@RequestParam String email) {
        return ResponseEntity.ok(jobPostService.getByPostedByEmail(email));
    }

    @GetMapping("/jobTitle")
    public ResponseEntity<List<JobPostDTO>> getByJobTitle(@RequestParam String jobTitle) {
        return ResponseEntity.ok(jobPostService.getByJobTitle(jobTitle));
    }

    @GetMapping("/jobType")
    public ResponseEntity<List<JobPostDTO>> getByJobType(@RequestParam String jobType) {
        return ResponseEntity.ok(jobPostService.getByJobType(jobType));
    }

    @GetMapping("/companyName")
    public ResponseEntity<List<JobPostDTO>> getByCompanyName(@RequestParam String companyName) {
        return ResponseEntity.ok(jobPostService.getByCompanyName(companyName));
    }
}
