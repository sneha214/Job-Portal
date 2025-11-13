package com.jobPortal.job_portal.Service;

import com.jobPortal.job_portal.DTO.SystemuserDTO;
import com.jobPortal.job_portal.Entity.SystemUser;
import com.jobPortal.job_portal.Enum.Role;
import com.jobPortal.job_portal.Repository.SystemUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private SystemUserRepository systemUserRepository;

    public List<SystemuserDTO> getAllUser() {
        return systemUserRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public List<SystemuserDTO> getUserByRole(Role role) {
        return systemUserRepository.findByRole(role)
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public SystemuserDTO updateStatus(String email, boolean isActive) {
        SystemUser user = systemUserRepository.findByEmail(email);
        if (user == null) throw new RuntimeException("User not found");
        user.setIsActive(isActive);
        systemUserRepository.save(user);
        return toDTO(user);
    }

    public void blockUser(Long id) {
        SystemUser user = systemUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setIsActive(false);
        systemUserRepository.save(user);
    }

    public void unblockUser(Long id) {
        SystemUser user = systemUserRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setIsActive(true);
        systemUserRepository.save(user);
    }

    public SystemuserDTO createUser(SystemuserDTO userDTO) {
        SystemUser user = new SystemUser();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setRole(userDTO.getRole());
        user.setIsActive(userDTO.isActive());

        systemUserRepository.save(user);
        return toDTO(user);
    }

    private SystemuserDTO toDTO(SystemUser user) {
        return new SystemuserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.isActive()
        );
    }
}
