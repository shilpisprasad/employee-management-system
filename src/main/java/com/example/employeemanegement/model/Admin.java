package com.example.employeemanegement.model;

import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "admins")
@Getter
@Setter
public class Admin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "contect No. is required")
    private String contect_no;
    
    @NotBlank(message = "name. is required")
    private String name;
    
    private String password;

    @NotBlank(message = "email is required")
    private String email;

    @Column(name = "business_name")
    @JsonProperty("business_name")
    @NotBlank(message = "business name is required")
    private String businessName;

    @Column(name = "is_active")
    @JsonProperty("is_active")
    private boolean active = true;

    @UpdateTimestamp
    private String mtime;
}

