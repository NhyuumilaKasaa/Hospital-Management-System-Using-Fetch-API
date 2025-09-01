package com.HospitalManagementSystem.HospitalManagementSystem.Controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.HospitalManagementSystem.HospitalManagementSystem.Model.Admin;
import com.HospitalManagementSystem.HospitalManagementSystem.Repository.AdminRepository;
import com.HospitalManagementSystem.HospitalManagementSystem.Service.AdminService;

@RestController
public class AdminController {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private AdminService adminService;

    // Using fetch api.
    @PostMapping("/admin")
    public ResponseEntity<Admin> submitAdmin(@RequestBody Admin admin) {
        Admin saved = adminRepository.save(admin);
        return ResponseEntity.ok(saved);
    }

    // Find admin by username.
    @GetMapping("/admin/{username}")
    public ResponseEntity<Admin> getAdminByUsername(@PathVariable String username) {
        Admin admin = adminService.getAdminByUsername(username);
        return ResponseEntity.ok(admin);
    }
}
