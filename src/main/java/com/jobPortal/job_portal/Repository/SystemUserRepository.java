package com.jobPortal.job_portal.Repository;

import com.jobPortal.job_portal.Entity.SystemUser;
import com.jobPortal.job_portal.Enum.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SystemUserRepository extends JpaRepository<SystemUser, Long> {
    SystemUser findByEmail(String email);
    List<SystemUser> findByRole(Role role);
}
