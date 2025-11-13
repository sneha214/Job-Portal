package com.jobPortal.job_portal.Repository;


import com.jobPortal.job_portal.Entity.InvoiceItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceItemRepository extends JpaRepository<InvoiceItem, Long> {
}
