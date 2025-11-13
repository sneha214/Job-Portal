package com.jobPortal.job_portal.Repository;

import com.jobPortal.job_portal.Entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {
    Optional<Recruiter> findByEmail(String email);
    // ✅ No need to override findById — it's inherited correctly
}
