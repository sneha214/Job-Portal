package com.jobPortal.job_portal.Repository;

import com.jobPortal.job_portal.Entity.UserPaymentStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserPaymentStatusRepository extends JpaRepository<UserPaymentStatus, Long> {
    Optional<UserPaymentStatus> findByUserId(Long userId);
}
