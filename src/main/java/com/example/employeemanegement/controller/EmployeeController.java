package com.example.employeemanegement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanegement.Service.EmployeeService;
import com.example.employeemanegement.Service.JwtService;
import com.example.employeemanegement.model.ApiResponse;
import com.example.employeemanegement.model.EmployeeDetailDTO;
import com.example.employeemanegement.model.LoginRequest;

@RestController
@RequestMapping("/employee")
public class EmployeeController {
    private final EmployeeService employeeService;
    private final JwtService jwtService; 
    public EmployeeController(EmployeeService employeeService, JwtService jwtService){
        this.employeeService = employeeService;
        this.jwtService= jwtService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse> login(@RequestBody LoginRequest  request){
        employeeService.sendOtp(request.getContect_no());
        return ResponseEntity.ok(new ApiResponse("OTP sent successfully"));
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponse> verifyOtp(@RequestBody LoginRequest request){
        Integer employeeId = employeeService.verifyOtp(request.getContect_no(), request.getOtp());
        String token = jwtService.generateToken(employeeId, "EMPLOYEE");
        return ResponseEntity.ok(new ApiResponse("Login successful", token));
       }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse> getEmployeeDetail(@RequestHeader("Authorization") String authHeader) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "EMPLOYEE");
        Integer employeeId = jwtService.extractId(token);
        EmployeeDetailDTO employee = employeeService.getEmployeeDetail(employeeId);
        return ResponseEntity.ok(new ApiResponse("Employee detail fetched successfully", employee));
    }
}
