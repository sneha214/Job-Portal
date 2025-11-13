package com.jobPortal.job_portal.Repository;

import com.jobPortal.job_portal.Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,Long>{
    List<Application> findByStudentId(Long studentId);
    List<Application>findByJobId(long jobId);
    Optional<Application> findById(Long id);


}
