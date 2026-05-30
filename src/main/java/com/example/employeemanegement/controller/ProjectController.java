package com.example.employeemanegement.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employeemanegement.Service.JwtService;
import com.example.employeemanegement.Service.ProjectService;
import com.example.employeemanegement.model.ApiResponse;
import com.example.employeemanegement.model.Project;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/project")
public class ProjectController {
    
JwtService jwtService;
ProjectService projectService;
public ProjectController(JwtService jwtService, ProjectService projectService) {
    this.jwtService = jwtService;
    this.projectService = projectService;
}

@GetMapping("/Project-list")
public ResponseEntity<ApiResponse> getProjectList(@RequestHeader("Authorization") String token){
    token = token.replace("Bearer ", "");
    jwtService.validateRole(token, "ADMIN");
    int adminId = jwtService.extractId(token);
    List<Project> projects = projectService.getProjectList(adminId);
    return ResponseEntity.ok(new ApiResponse("Project list retrieved successfully", projects));
}

@PostMapping("/add")
public ResponseEntity<ApiResponse> addProject(@RequestHeader("Authorization") String token, 
                                                         @Valid  @RequestBody Project project){
    token = token.replace("Bearer ", "");
    jwtService.validateRole(token, "ADMIN");
    int adminId = jwtService.extractId(token);
    project.setAdminId(adminId);
    projectService.addProject(project);
    return ResponseEntity.ok(new ApiResponse("Project added successfully"));
}
@GetMapping("/{name}")
public ResponseEntity<ApiResponse> getProjectbyname(@RequestHeader("Authorization") String token,
                                                    @PathVariable String name){
       token = token.replace("Bearer ", "");
       jwtService.validateRole(token, "ADMIN");
       int adminId= jwtService.extractId(token);
       List project= projectService.findProject(adminId, name);
       return ResponseEntity.ok(
            new ApiResponse("Total " + project.size() + " projects found", project)
        );
}
@PutMapping("/{id}")
public ResponseEntity<ApiResponse> updateProject(@RequestHeader("Authorization") String token, 
                                                        @PathVariable int id, 
                                                        @Valid @RequestBody Project project){
    token = token.replace("Bearer ", "");
    jwtService.validateRole(token, "ADMIN");
    int adminId = jwtService.extractId(token);
    project.setAdminId(adminId);
    project.setId(id);
    projectService.updateProject(project);
    return ResponseEntity.ok(new ApiResponse("Project updated successfully"));
}

@DeleteMapping("/{id}")
public ResponseEntity<ApiResponse> deleteProject(@RequestHeader("Authorization") String token, @PathVariable int id){
    token = token.replace("Bearer ", "");
    jwtService.validateRole(token, "ADMIN");
    int adminId = jwtService.extractId(token);
    projectService.deleteProject(adminId, id);
    return ResponseEntity.ok(new ApiResponse("Project deleted successfully"));
}
}

