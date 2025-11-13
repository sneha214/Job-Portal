package com.jobPortal.job_portal.Repository;


import com.jobPortal.job_portal.Entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
