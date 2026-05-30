package com.example.employeemanegement.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employeemanegement.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer>{

    List<Project> findByAdminId(Integer adminId);
    List<Project> findByAdminIdAndProjectName(Integer adminId, String projectName);
    Project findByAdminIdAndId(int adminId, int id);

}

