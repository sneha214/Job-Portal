package com.jobPortal.job_portal.Controller;


import com.jobPortal.job_portal.DTO.AnalysticsResponse;
import com.jobPortal.job_portal.Service.AnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api/analystics/server")
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    @GetMapping("/summery")
    public ResponseEntity<AnalysticsResponse> getSummey(){
        return ResponseEntity.ok(analyticsService.collectData());
    }

}
