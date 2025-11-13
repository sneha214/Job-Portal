package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.SubscriptionPlanDTO;
import com.jobPortal.job_portal.Service.SubscriptionPlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscription/plans")
public class SubscriptionPlanController {

    @Autowired
    private SubscriptionPlanService subscriptionPlanService;

    // Get all subscription plans
    @GetMapping("/all")
    public ResponseEntity<List<SubscriptionPlanDTO>> getAllPlans() {
        List<SubscriptionPlanDTO> plans = subscriptionPlanService.getAllSubscriptionPlan();
        return ResponseEntity.ok(plans);
    }


    @PostMapping("/create")
    public ResponseEntity<SubscriptionPlanDTO> createPlan(@RequestBody SubscriptionPlanDTO dto) {
        SubscriptionPlanDTO createdPlan = subscriptionPlanService.createPlan(dto);
        return ResponseEntity.ok(createdPlan);
    }
}
