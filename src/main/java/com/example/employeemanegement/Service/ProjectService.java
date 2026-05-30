package com.example.employeemanegement.Service;

import java.util.List;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.example.employeemanegement.Exception.UserException;
import com.example.employeemanegement.model.Admin;
import com.example.employeemanegement.model.Project;
import com.example.employeemanegement.repository.AdminRepository;
import com.example.employeemanegement.repository.ProjectRepository;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final AdminRepository adminRepository;

    public ProjectService(ProjectRepository projectRepository, AdminRepository adminRepository) {
        this.projectRepository = projectRepository;
        this.adminRepository = adminRepository;
    }

    public List<Project> getProjectList(Integer adminId) {
        getActiveAdmin(adminId);
        return projectRepository.findByAdminId(adminId);
    }

    public void addProject(Project project) {
        getActiveAdmin(project.getAdminId());
        List<Project> existingProjects = projectRepository.findByAdminIdAndProjectName(project.getAdminId(), project.getProjectName());
        if (!existingProjects.isEmpty()) {
            throw new UserException("Project with the same name already exists for this admin");
        }

        projectRepository.save(project);
    }

    public List<Project> findProject(int adminId, String name) {
        getActiveAdmin(adminId);
        return projectRepository.findByAdminIdAndProjectName(adminId, name);
    }

    public void deleteProject(int adminId, int id) {
        getActiveAdmin(adminId);
        Project project= projectRepository.findByAdminIdAndId(adminId, id);
        if(project !=null){
            projectRepository.deleteById(id);
        }   
        else{
            throw new UserException("project not Found");
        }
    }

    public void updateProject(Project project) {
        getActiveAdmin(project.getAdminId());
        Project existingProject = projectRepository.findByAdminIdAndId(project.getAdminId(), project.getId());
        if (existingProject == null) {
            throw new UserException("Project not found");
        }

        boolean updated = false;

        if (project.getProjectName() != null && !Objects.equals(project.getProjectName(), existingProject.getProjectName())) {
            existingProject.setProjectName(project.getProjectName());
            updated = true;
        }

        if (project.getClientName() != null && !Objects.equals(project.getClientName(), existingProject.getClientName())) {
            existingProject.setClientName(project.getClientName());
            updated = true;
        }

        if (project.getClientAddress() != null && !Objects.equals(project.getClientAddress(), existingProject.getClientAddress())) {
            existingProject.setClientAddress(project.getClientAddress());
            updated = true;
        }

        if (project.getClientContact() != null && !Objects.equals(project.getClientContact(), existingProject.getClientContact())) {
            existingProject.setClientContact(project.getClientContact());
            updated = true;
        }

        if (project.getStatus() != null && !Objects.equals(project.getStatus(), existingProject.getStatus())) {
            existingProject.setStatus(project.getStatus());
            updated = true;
        }

        if (project.getStartDate() != null && !Objects.equals(project.getStartDate(), existingProject.getStartDate())) {
            existingProject.setStartDate(project.getStartDate());
            updated = true;
        }

        if (project.getExpectedEndDate() != null && !Objects.equals(project.getExpectedEndDate(), existingProject.getExpectedEndDate())) {
            existingProject.setExpectedEndDate(project.getExpectedEndDate());
            updated = true;
        }

        if (project.getTotalAmount() != null && !Objects.equals(project.getTotalAmount(), existingProject.getTotalAmount())) {
            existingProject.setTotalAmount(project.getTotalAmount());
            updated = true;
        }

        if (project.getAmountPaid() != null && !Objects.equals(project.getAmountPaid(), existingProject.getAmountPaid())) {
            existingProject.setAmountPaid(project.getAmountPaid());
            updated = true;
        }

        if (!updated) {
            throw new UserException("No changes found");
        }

        projectRepository.save(existingProject);
    }

    private Admin getActiveAdmin(Integer adminId) {
        Admin admin = adminRepository.findById(adminId)
                .orElseThrow(() -> new UserException("Admin Not Found"));
        if (!admin.isActive()) {
            throw new UserException("Admin account is deactivated");
        }
        return admin;
    }

}

