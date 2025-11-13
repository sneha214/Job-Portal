package com.jobPortal.job_portal.Controller;

import com.jobPortal.job_portal.DTO.SystemuserDTO;
import com.jobPortal.job_portal.Enum.Role;
import com.jobPortal.job_portal.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;


    @PostMapping("/users/block")
    public ResponseEntity<String> blockUser(@RequestParam Long id) {
        adminService.blockUser(id);
        return ResponseEntity.ok("User blocked successfully");
    }


    @PostMapping("/users/unblock")
    public ResponseEntity<String> unblockUser(@RequestParam Long id) {
        adminService.unblockUser(id);
        return ResponseEntity.ok("User unblocked successfully");
    }


    @PostMapping("/users")
    public ResponseEntity<SystemuserDTO> createUser(@RequestBody SystemuserDTO userDTO) {
        SystemuserDTO createdUser = adminService.createUser(userDTO);
        return ResponseEntity.ok(createdUser);
    }


    @GetMapping("/users")
    public ResponseEntity<List<SystemuserDTO>> getAllUsers() {
        return ResponseEntity.ok(adminService.getAllUser());
    }

    @GetMapping("/users/role/{role}")
    public ResponseEntity<List<SystemuserDTO>> getByRole(@PathVariable Role role) {
        return ResponseEntity.ok(adminService.getUserByRole(role));
    }


    @PutMapping("/status/{email}")
    public ResponseEntity<SystemuserDTO> updateUserStatus(@PathVariable String email,
                                                          @RequestParam boolean active) {
        return ResponseEntity.ok(adminService.updateStatus(email, active));
    }
}
