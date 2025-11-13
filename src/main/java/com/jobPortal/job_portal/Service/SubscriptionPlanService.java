package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.SubscriptionPlanDTO;
import com.jobPortal.job_portal.Entity.SubscriptionPlan;
import com.jobPortal.job_portal.Repository.SubscriptionPlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubscriptionPlanService {

    @Autowired
    private SubscriptionPlanRepository subscriptionPlanRepository;

    // Create a new subscription plan
    public SubscriptionPlanDTO createPlan(SubscriptionPlanDTO dto) {
        SubscriptionPlan plan = new SubscriptionPlan();
        plan.setId(dto.getId());
        plan.setName(dto.getName());
        plan.setPrice(dto.getPrice());
        plan.setDescription(dto.getDescription());
        plan.setDurationInDays(dto.getDurationInDays());

        SubscriptionPlan saved = subscriptionPlanRepository.save(plan);
        dto.setId(saved.getId());
        return dto;
    }

    // Get all subscription plans
    public List<SubscriptionPlanDTO> getAllSubscriptionPlan() {
        return subscriptionPlanRepository.findAll()
                .stream()
                .map(sub -> {
                    SubscriptionPlanDTO dto = new SubscriptionPlanDTO();
                    dto.setId(sub.getId());
                    dto.setName(sub.getName());
                    dto.setPrice(sub.getPrice());
                    dto.setDescription(sub.getDescription());
                    dto.setDurationInDays(sub.getDurationInDays());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}
