package com.example.employeemanegement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employeemanegement.model.OtpRecord;

public interface otpRepository extends JpaRepository<OtpRecord, Long>{
    Optional<OtpRecord> findByPhoneNumber(String phoneNumber);              
}

