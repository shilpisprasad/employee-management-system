package com.example.employeemanegement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "project")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer  id;

    @Column(name = "admin_id")
    private Integer  adminId;

    @NotNull(message= "Project name is required")
    @Column(name = "project_name")
    private String projectName;

    @NotNull(message= "Admin id is required")
    @Column(name = "client_name")
    private String clientName;

    @Column(name = "client_address")
    private String clientAddress;

    @NotNull(message= "contect no is required")
    @Column(name = "client_contact")
    private String clientContact;

    @Column(name = "status")
    private String status = "Ongoing";

    @NotNull(message= "start date  is required")
    @Column(name = "start_date", nullable = false)
    private LocalDate startDate;

    @Column(name = "expected_end_date")
    private LocalDate expectedEndDate;
        
    @NotNull(message= "total amount is required")
    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    @Column(name = "amount_paid")
    private BigDecimal amountPaid = BigDecimal.ZERO;

    @UpdateTimestamp
    private String mtime;
}
