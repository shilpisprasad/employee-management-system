package com.example.employeemanegement.model;

import java.math.BigDecimal;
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
@Table(name = "salary_payment")
@Getter
@Setter
public class SalaryPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
 
    @Column(name = "admin_id")
    private int adminId;

    @Column(name = "employee_id")
    private int employeeId;

    @Column(name = "total_salary")
    private BigDecimal totalSalary;

    @Column(name = "advance_deducted")
    private BigDecimal advanceDeducted;

    @Column(name = "paid_after_deduction")
    private BigDecimal paidAfterDeduction;

    @Column(name = "payment_date")
    private LocalDate paymentDate;

    @Column(name = "salary_month")
    private int salaryMonth;

    @Column(name = "salary_year")
    private int salaryYear;



    @UpdateTimestamp
    private String mtime;
}

