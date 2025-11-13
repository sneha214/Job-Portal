package com.jobPortal.job_portal.Repository;

import com.jobPortal.job_portal.Entity.PaidSubscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PaidSubscriptionRepository extends JpaRepository<PaidSubscription, Long> {
    List<PaidSubscription> findByRecruiterId(Long recruiterId);
    List<PaidSubscription> findByEmployeeId(Long employeeId);
    List<PaidSubscription> findByUserEmail(String userEmail);
}
