package com.example.employeemanegement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanegement.Service.JwtService;
import com.example.employeemanegement.Service.SalaryPaymentService;
import com.example.employeemanegement.model.ApiResponse;
import com.example.employeemanegement.model.SalaryPayment;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/salary")
public class SalaryPaymentController {
    
  
JwtService jwtService;
SalaryPaymentService salaryPaymentService;
public SalaryPaymentController(JwtService jwtService, SalaryPaymentService salaryPaymentService) {
    this.jwtService = jwtService;
    this.salaryPaymentService = salaryPaymentService;
}

@PostMapping("/paid/{id}")
public ResponseEntity<ApiResponse> saveSalary(@RequestHeader("Authorization") String Token,
                                                @PathVariable int id,
                                                @Valid @RequestBody SalaryPayment salaryPayment ){
       String token = Token.replace("Bearer ", "");
       jwtService.validateRole(token, "ADMIN");
       int adminId= jwtService.extractId(token);
       SalaryPayment salary= salaryPaymentService.saveSalary(adminId, id, salaryPayment);                                             
        return ResponseEntity.ok(new ApiResponse("salary details save successfully", salary));
}
}

