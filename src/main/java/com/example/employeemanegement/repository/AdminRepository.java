package com.example.employeemanegement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.employeemanegement.model.Admin;

public interface AdminRepository  extends JpaRepository<Admin, Integer >{
       Optional<Admin> findByEmail(String email);

       @Query("select a from Admin a where a.contect_no = :contactNo")
       Optional<Admin> findByContect_no(@Param("contactNo") String contactNo);
       
}

