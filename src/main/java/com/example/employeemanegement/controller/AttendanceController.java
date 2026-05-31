package com.example.employeemanegement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

import com.example.employeemanegement.Service.AttendanceService;
import com.example.employeemanegement.Service.JwtService;
import com.example.employeemanegement.model.ApiResponse;
import com.example.employeemanegement.model.Attendance;
import com.example.employeemanegement.model.AttendanceDTO;
import com.example.employeemanegement.model.EmployeDTO;
import com.example.employeemanegement.model.attendenceDto;

@RestController
@RequestMapping("/admin/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final JwtService jwtService;

    public AttendanceController(AttendanceService attendanceService, JwtService jwtService) {
        this.attendanceService = attendanceService;
        this.jwtService = jwtService;
    }

    @GetMapping("/home")
    public ResponseEntity<ApiResponse> home(@RequestHeader("Authorization") String authHeader,
                                            @RequestParam(required = false) String date) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        List<EmployeDTO> employees = attendanceService.getEmployeeStatus(adminId, date);
        return ResponseEntity.ok(new ApiResponse("Attendance home fetched successfully", employees));
    }

    // @PostMapping("/status")
    // public ResponseEntity<ApiResponse> employeeStatus(@RequestHeader("Authorization") String authHeader,
    //                                                   @RequestBody attendenceDto attendence) {
    //     String token = authHeader.replace("Bearer ", "");
    //     jwtService.validateRole(token, "ADMIN");
    //     Integer adminId = jwtService.extractId(token);
    //     attendanceService.saveStatus(adminId, attendence);
    //     return ResponseEntity.ok(new ApiResponse("Employee attendance saved successfully"));
    // }
    @PostMapping("/status")
    public ResponseEntity<ApiResponse> employeeStatus(@RequestHeader("Authorization") String authHeader,
                                                      @RequestBody AttendanceDTO attendence) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        attendanceService.saveStatus(adminId, attendence);
        return ResponseEntity.ok(new ApiResponse("Employee attendance saved successfully"));
    }
    @PutExchange("/status")
    public  ResponseEntity<ApiResponse> updateEmployeeStatus(@RequestHeader("Authorization") String authHeader,
                                                            @RequestBody Attendance attendence ){
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        attendanceService.saveEmployeeStatus(adminId, attendence);
        return ResponseEntity.ok(new ApiResponse("Employee attendance saved successfully"));                                                    
    }

    @GetMapping("/monthly")
    public ResponseEntity<ApiResponse> getMonthlyReport(@RequestHeader("Authorization") String authHeader,
                                                        @RequestParam int month,
                                                        @RequestParam int year) {
        String token = authHeader.replace("Bearer ", "");
        jwtService.validateRole(token, "ADMIN");
        Integer adminId = jwtService.extractId(token);
        List<EmployeDTO> report = attendanceService.getMonthlyReport(adminId, month, year);
        return ResponseEntity.ok(new ApiResponse("Monthly report: " + month + " " + year, report));
    }
    @GetMapping("/employee/{emp_id}")
    public ResponseEntity<ApiResponse> getAttendence(@RequestHeader("Authorization") String authHeader,
                                                    @PathVariable int emp_id){
         String token = authHeader.replace("Bearer ", "");
         String role= jwtService.extractRole(token);  
         Integer id = jwtService.extractId(token);
         List<AttendanceDTO> attendence=attendanceService.getEmployeeAllattendence(id, role, emp_id);
        
         return ResponseEntity.ok(new ApiResponse("Attendance fetched successfully",attendence));                                              
                                                    }
}

