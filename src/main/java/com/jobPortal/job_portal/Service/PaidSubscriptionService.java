package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.PaidSubscriptionDTO;
import com.jobPortal.job_portal.Entity.PaidSubscription;
import com.jobPortal.job_portal.Repository.PaidSubscriptionRepository;
import com.jobPortal.job_portal.Security.InvoiceGenerator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaidSubscriptionService {

    @Autowired
    private PaidSubscriptionRepository paidSubscriptionRepository;

    // Create a subscription
    public PaidSubscriptionDTO createSubscription(PaidSubscriptionDTO dto) {
        PaidSubscription sub = new PaidSubscription();
        sub.setId(dto.id);
        sub.setEmployeeId(dto.employeeId);
        sub.setRecruiterId(dto.recruiterId);
        sub.setPlanId(dto.planId);
        sub.setAmount(dto.amount);
        sub.setCurrency(dto.currency);
        sub.setUserEmail(dto.userEmail);
        sub.setPaymentStatus(dto.paymentStatus);
        sub.setStartDate(dto.startDate);
        sub.setEndDate(dto.endDate);
        sub.setInvoiceUrl(dto.invoiceUrl);

        PaidSubscription saved = paidSubscriptionRepository.save(sub);
        return mapToDTO(saved);
    }

    // Get all subscriptions
    public List<PaidSubscriptionDTO> getAll() {
        return paidSubscriptionRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<PaidSubscriptionDTO> getSubscriptionByUserEmail(String userEmail) {
        return paidSubscriptionRepository.findByUserEmail(userEmail)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<PaidSubscriptionDTO> getSubscriptionByEmployeeId(Long employeeId) {
        return paidSubscriptionRepository.findByEmployeeId(employeeId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    public List<PaidSubscriptionDTO> getSubscriptionByRecruiterId(Long recruiterId) {
        return paidSubscriptionRepository.findByRecruiterId(recruiterId)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // Generate invoice PDF
    public ByteArrayInputStream generateInvoice(Long id) {
        PaidSubscription subscription = paidSubscriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));
        return InvoiceGenerator.generateInvoice(subscription);
    }

    private PaidSubscriptionDTO mapToDTO(PaidSubscription sub) {
        return new PaidSubscriptionDTO(sub.getId(), sub.getRecruiterId(), sub.getEmployeeId(),
                sub.getPlanId(), sub.getAmount(), sub.getCurrency(), sub.getUserEmail(),
                sub.getStartDate(), sub.getEndDate(), sub.getPaymentStatus(), sub.getInvoiceUrl());
    }
}
