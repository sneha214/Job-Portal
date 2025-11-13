package com.jobPortal.job_portal.DTO;

import com.jobPortal.job_portal.Enum.Role;

public class SystemuserDTO {
    public long id;
    public String name;
    public String email;
    public Role role;
    public boolean isActive;

    public SystemuserDTO() {
    }

    public SystemuserDTO(long id, String name, String email, Role role, boolean isActive) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.isActive = isActive;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public SystemuserDTO(Long id, String name, String email, Role role, boolean isActive) {
        this.id = id;
        this.name=name;
        this.email=email;
        this.role=role;
        this.isActive=isActive;

    }

}
