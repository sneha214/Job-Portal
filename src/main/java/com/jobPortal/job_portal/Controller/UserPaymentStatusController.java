package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.UserPaymentStatusDTO;
import com.jobPortal.job_portal.Service.UserPaymentStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user_subscription_status") // fixed typo in URL
public class UserPaymentStatusController {

    @Autowired
    private UserPaymentStatusService userPaymentStatusService;

    @PostMapping
    public ResponseEntity<UserPaymentStatusDTO>assignSubscriptionPlan(@RequestBody UserPaymentStatusDTO dto) {
        return ResponseEntity.ok(userPaymentStatusService.assignSubscriptionPlan(dto));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserPaymentStatusDTO> getStatus(@PathVariable Long userId) {
        return userPaymentStatusService.getStatusByUserId(userId)
                .map(ResponseEntity::ok) // Found → return 200 with body
                .orElse(ResponseEntity.notFound().build());
    }

}
