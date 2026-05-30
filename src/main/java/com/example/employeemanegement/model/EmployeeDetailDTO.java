package com.example.employeemanegement.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeDetailDTO {

    private Integer emp_id;
    private String name;
    private String address;
    private String contact;
    private String role;
    private LocalDate dateOfBirth;
    private BigDecimal dailySalary;
    private LocalDate joinDate;
    private boolean isActive;
    private BigDecimal advance;
    private BigDecimal totalSalary;
}

