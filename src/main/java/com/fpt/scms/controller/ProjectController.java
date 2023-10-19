package com.fpt.scms.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fpt.scms.model.dto.ProjectDTO;
import com.fpt.scms.services.ProjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
    @PreAuthorize("hasRole('ROLE_TEACHER')")
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectService projectService;

    @GetMapping("/teacher/all")
    public ResponseEntity<Page<ProjectDTO>> getAllProjects(
            Pageable pageable,
            @RequestParam(name = "search", required = false) String searchText) {

        return ResponseEntity.ok(projectService.findAll(pageable, searchText));
    }
//    @PreAuthorize("hasRole('ROLE_HEADOFDEPARTMENT')")
//    @GetMapping("/test")
//    public ResponseEntity<String> testEndpoint() {
//        return ResponseEntity.ok("Test successful");
//    }

    @PostMapping("teacher/create")
    public ResponseEntity<?> createProject(@RequestBody ProjectDTO projectDTO) {
        try {
            return ResponseEntity.ok(projectService.create(projectDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PutMapping("teacher/update")
    public ResponseEntity<?> updateProject(@RequestBody ProjectDTO projectDTO) {
        try {
            return ResponseEntity.ok(projectService.update(projectDTO));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("teacher/delete")
    public ResponseEntity<Void> deleteProject(@RequestBody ProjectDTO projectDTO) {
        projectService.delete(projectDTO.getProjectId());
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/teacher/import-project")
    public ResponseEntity<?> importProjects(@RequestParam("file") MultipartFile file) {
        try {
            List<String> feedback = projectService.importFromExcel(file);
            return ResponseEntity.ok().body(feedback);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(" "+e.getMessage());
        }
    }
    @GetMapping("/details")
    public ResponseEntity<ProjectDTO> getProjectById(@RequestParam("id") Long projectId) {
        ProjectDTO projectDTO = projectService.findById(projectId);
        if (projectDTO != null) {
            return ResponseEntity.ok(projectDTO);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}
