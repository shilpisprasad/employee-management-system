package com.example.employeemanegement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanegement.Service.EmployeeService;
import com.example.employeemanegement.Service.JwtService;
import com.example.employeemanegement.model.ApiResponse;
import com.example.employeemanegement.model.Employee;
import com.example.employeemanegement.model.EmployeeDetailDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/admin/employees")
public class AdminEmployeeController {

    private final EmployeeService employeeService;
    private final JwtService jwtService;

    public AdminEmployeeController(EmployeeService employeeService, JwtService jwtService) {
        this.employeeService = employeeService;
        this.jwtService = jwtService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> addEmployee(@RequestHeader("Authorization") String authHeader,
                                                   @Valid @RequestBody Employee employee) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        employeeService.addEmployee(adminId, employee);
        return ResponseEntity.ok(new ApiResponse("Employee added successfully"));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse> searchEmployees(@RequestHeader("Authorization") String authHeader,
                                                       @RequestParam String name) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        List<Employee> employees = employeeService.searchEmployees(adminId, name);
        return ResponseEntity.ok(new ApiResponse("Employee fetched successfully", employees));
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<ApiResponse> getEmployeeDetail(@RequestHeader("Authorization") String authHeader,
                                                         @PathVariable int id) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        EmployeeDetailDTO employee = employeeService.getEmployeeDetail(adminId, id);
        return ResponseEntity.ok(new ApiResponse("Employee detail fetched successfully", employee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse> updateEmployee(@RequestHeader("Authorization") String authHeader,
                                                      @PathVariable int id,
                                                      @Valid @RequestBody Employee employee) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        Employee updatedEmployee = employeeService.updateEmployee(adminId, id, employee);
        return ResponseEntity.ok(new ApiResponse("Employee data updated successfully", updatedEmployee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> deleteEmployee(@RequestHeader("Authorization") String authHeader,
                                                      @PathVariable int id) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        Employee employee = employeeService.deleteEmployee(adminId, id);
        return ResponseEntity.ok(new ApiResponse("Employee id: " + id + " deleted successfully", employee));
    }
}
