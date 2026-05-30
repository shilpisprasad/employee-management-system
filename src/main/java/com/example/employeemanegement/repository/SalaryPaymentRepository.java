package com.example.employeemanegement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employeemanegement.model.SalaryPayment;

public interface SalaryPaymentRepository extends JpaRepository<SalaryPayment, Integer>{

    //boolean existsByEmployeeIdAndSalaryMonthAndSalaryYear(int employeeId, int month, int year);
   
}

