package com.example.employeemanegement.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class AttendanceDTO {
    private int emp_id;
    private LocalDate attendance_date;
    private String status;
    private String mtime;

    public AttendanceDTO(LocalDate attendance_date, String status, String mtime) {
        this.attendance_date = attendance_date;
        this.status = status;
        this.mtime = mtime;
    }

}
