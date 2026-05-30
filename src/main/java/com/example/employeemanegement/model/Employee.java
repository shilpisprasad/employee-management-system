package com.example.employeemanegement.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "employees")
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "emp_id")
    private Integer empId;

    @NotBlank(message = "Name is required")
    private String name;

    private Integer adminId;
    private String address;

    @NotBlank(message = "contect No. is required")
    private String contact_no;

    
    @Column(name = "Role")
    private String role;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @NotNull(message = "daily Salary is required")
    private BigDecimal dailySalary;

    @NotNull(message = "join date is required")
    private LocalDate joinDate;

    @Column(name = "is_active")
    private boolean isActive;
}

