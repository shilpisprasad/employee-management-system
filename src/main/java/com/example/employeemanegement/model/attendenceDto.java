package com.example.employeemanegement.model;

import java.time.LocalDate;
import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class attendenceDto {
        private LocalDate attendance_date;
        private List<Attendance> attendence;
}

