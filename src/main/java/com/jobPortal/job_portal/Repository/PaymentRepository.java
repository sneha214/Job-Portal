package com.jobPortal.job_portal.Repository;

import com.jobPortal.job_portal.Entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long>  {



}

