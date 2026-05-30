package com.example.employeemanegement.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {
    private String contect_no;
    private String otp;
}

