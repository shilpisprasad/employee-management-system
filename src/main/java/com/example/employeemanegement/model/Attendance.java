package com.example.employeemanegement.model;

import java.time.LocalDate;

import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "attendences")
@Getter
@Setter
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "attendence_id")
    private Integer attendenceId;

    @Column(name = "emp_id")
    private Integer empId;

    @UpdateTimestamp
    private String mtime;
    private String status;

    @Column(name = "attendance_date")
    private LocalDate attendanceDate;
}

