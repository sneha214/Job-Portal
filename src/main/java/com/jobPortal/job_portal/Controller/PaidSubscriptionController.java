package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.PaidSubscriptionDTO;
import com.jobPortal.job_portal.Service.PaidSubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.ByteArrayInputStream;
import java.util.List;

@RestController
@RequestMapping("/api/paid-subscriptions")
public class PaidSubscriptionController {

    @Autowired
    private PaidSubscriptionService paidSubscriptionService;


    @PostMapping
    public ResponseEntity<PaidSubscriptionDTO> create(@RequestBody PaidSubscriptionDTO dto) {
        return ResponseEntity.ok(paidSubscriptionService.createSubscription(dto));
    }


    @GetMapping("/all")
    public ResponseEntity<List<PaidSubscriptionDTO>> getAll() {
        return ResponseEntity.ok(paidSubscriptionService.getAll());
    }


    @GetMapping("/by-email/{userEmail}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getByEmail(@PathVariable String userEmail) {
        return ResponseEntity.ok(paidSubscriptionService.getSubscriptionByUserEmail(userEmail));
    }


    @GetMapping("/by-employee/{employeeId}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getByEmployeeId(@PathVariable Long employeeId) {
        return ResponseEntity.ok(paidSubscriptionService.getSubscriptionByEmployeeId(employeeId));
    }


    @GetMapping("/by-recruiter/{recruiterId}")
    public ResponseEntity<List<PaidSubscriptionDTO>> getByRecruiterId(@PathVariable Long recruiterId) {
        return ResponseEntity.ok(paidSubscriptionService.getSubscriptionByRecruiterId(recruiterId));
    }


    @GetMapping("/invoice/{id}")
    public ResponseEntity<InputStreamResource> downloadInvoice(@PathVariable Long id) {
        ByteArrayInputStream invoice = paidSubscriptionService.generateInvoice(id);
        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "inline; filename=invoice.pdf");
        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_PDF)
                .body(new InputStreamResource(invoice));
    }
}
