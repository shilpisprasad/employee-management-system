package com.example.employeemanegement.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Advance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;

    @Column(name = "employee_id")
    private Integer employeeId;

    @NotNull(message = "Amount is required")
    private BigDecimal amount;
    
    @Column(name = "advance_date")
    @NotNull(message = "Date is required")
    private LocalDate date;

    public Advance(Integer employeeId, BigDecimal amount) {
        this.employeeId = employeeId;
        this.amount = amount;
    }
}

