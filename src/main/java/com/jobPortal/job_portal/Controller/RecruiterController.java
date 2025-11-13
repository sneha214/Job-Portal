package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.RecruiterDTO;
import com.jobPortal.job_portal.Entity.Recruiter;
import com.jobPortal.job_portal.Service.RecruiterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiter")
public class RecruiterController {

    @Autowired
    private RecruiterService recruiterService;

   @PostMapping("/register")
    public ResponseEntity<RecruiterDTO> register(@RequestBody RecruiterDTO dto){
       return ResponseEntity.ok(recruiterService.createRecruiter(dto));
   }
   @GetMapping("/{email}")
    public  ResponseEntity<RecruiterDTO> getByEmail(@PathVariable String email){
       return ResponseEntity.ok(recruiterService.getRecruiterByEmail(email));

   }
   @GetMapping("/{id}")
    public ResponseEntity<RecruiterDTO> getById(@PathVariable Long id){
       return  ResponseEntity.ok(recruiterService.getRecruiterById(id));
   }

}


