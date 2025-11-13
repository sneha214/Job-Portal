package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.PaymentDTO;
import com.jobPortal.job_portal.Entity.Payment;
import com.jobPortal.job_portal.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public PaymentDTO makePayment(PaymentDTO dto) {
        Payment pay = new Payment();
        pay.setUserId(dto.getUserId());
        pay.setPlanId(dto.getPlanId());
        pay.setAmount(dto.getAmount());
        pay.setCurrency(dto.getCurrency());
        pay.setPaymentType(dto.getPaymentType());
        pay.setPaymentStatus(dto.getPaymentStatus());
        pay.setTransactionId(dto.getTransactionId());
        pay.setPaymentDate(dto.getPaymentDate() != null ? dto.getPaymentDate() : LocalDateTime.now());

        Payment saved = paymentRepository.save(pay);

        dto.setId(saved.getId());
        dto.setPaymentDate(saved.getPaymentDate());
        dto.setPaymentStatus(saved.getPaymentStatus());
        return dto;
    }

    public List<PaymentDTO> getAllPayments() {
        return paymentRepository.findAll().stream().map(p -> {
            PaymentDTO dto = new PaymentDTO();
            dto.setId(p.getId());
            dto.setPlanId(p.getPlanId());
            dto.setUserId(p.getUserId());
            dto.setAmount(p.getAmount());
            dto.setCurrency(p.getCurrency());
            dto.setPaymentType(p.getPaymentType());
            dto.setPaymentStatus(p.getPaymentStatus());
            dto.setPaymentDate(p.getPaymentDate());
            dto.setTransactionId(p.getTransactionId());
            return dto;
        }).collect(Collectors.toList());
    }
}
