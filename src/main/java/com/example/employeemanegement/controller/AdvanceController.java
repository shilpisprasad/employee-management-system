package com.example.employeemanegement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanegement.Service.AdvanceService;
import com.example.employeemanegement.Service.JwtService;
import com.example.employeemanegement.model.Advance;
import com.example.employeemanegement.model.ApiResponse;

import jakarta.validation.Valid; 
@RestController
@RequestMapping("/admin/advances")
public class AdvanceController {
    
    private final AdvanceService advanceService;
    private final JwtService jwtService;


    public AdvanceController(AdvanceService advanceService, JwtService jwtService){
        this.advanceService = advanceService;
        this.jwtService= jwtService;
    }

    @GetMapping("/{emp_id}")
    public ResponseEntity<ApiResponse> getAdvanceDetails(@RequestHeader("Authorization") String authHeader,
                                                         @PathVariable int emp_id){
        String token = authHeader.replace("Bearer ", "");
        Advance advanceDetails = advanceService.getAdvanceDetails(emp_id);
        return ResponseEntity.ok(new ApiResponse("Advance details retrieved successfully", advanceDetails));

    }

    @PostMapping("/{emp_id}")
    public ResponseEntity<ApiResponse> saveAdvance(@RequestHeader("Authorization")String Token,
                                                    @PathVariable int emp_id,
                                                @Valid @RequestBody Advance advance ){
            String token = Token.replace("Bearer ", "");
            jwtService.validateRole(token, "ADMIN");
            int adminId= jwtService.extractId(token);      
            advanceService.saveAdvance(adminId, emp_id, advance );                                  
             return ResponseEntity.ok(new ApiResponse("Advance details save successfully"));
                                                }
}

