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
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    @Autowired
    private ProjectService projectService;

    @GetMapping("/teacher/all")
    public ResponseEntity<Page<ProjectDTO>> getAllProjects(
            Pageable pageable,
            @RequestParam(name = "search", required = false) String searchText) {
        System.out.println(pageable.getSort());  // In ra giá trị của sort
        return ResponseEntity.ok(projectService.findAll(pageable, searchText));
    }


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
            projectService.importFromExcel(file);
            return ResponseEntity.ok().body("Projects imported successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error importing projects: " + e.getMessage());
        }
    }

}
