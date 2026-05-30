package com.example.employeemanegement.model;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class EmployeDTO {
    private Integer emp_id;
    private String name;
    private LocalDate attendance_date;
    private String status;
}

