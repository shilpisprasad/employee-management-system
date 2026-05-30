package com.example.employeemanegement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanegement.Service.AdminService;
import com.example.employeemanegement.Service.JwtService;
import com.example.employeemanegement.model.Admin;
import com.example.employeemanegement.model.ApiResponse;
import com.example.employeemanegement.model.LoginRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin")
public class AdminController {

    private final AdminService adminService;
    private final JwtService jwtService;

    public AdminController(AdminService adminService, JwtService jwtService) {
        this.adminService = adminService;
        this.jwtService = jwtService;
    }

    @PostMapping("/sign-up")
    public ResponseEntity<ApiResponse> signUp(@Valid @RequestBody Admin admin) {
        adminService.signUp(admin);
        return ResponseEntity.ok(new ApiResponse("Admin registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest request) {
        adminService.sendOtp(request.getContect_no());
        return ResponseEntity.ok(new ApiResponse("OTP sent successfully"));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse> verifyOtp(@RequestBody LoginRequest request) {
        Integer adminId = adminService.verifyOtp(request.getContect_no(), request.getOtp());
        String token = jwtService.generateToken(adminId);
        return ResponseEntity.ok(new ApiResponse("Login successful", token));
    }

    @DeleteMapping("/me")
    public ResponseEntity<ApiResponse> deleteAdmin(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        adminService.deleteAdmin(adminId);
        return ResponseEntity.ok(new ApiResponse("Admin account deactivated successfully"));
    }
}

