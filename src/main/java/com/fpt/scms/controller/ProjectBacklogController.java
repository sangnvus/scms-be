package com.fpt.scms.controller;

import com.fpt.scms.model.dto.ProjectBacklog4UpdateDTO;
import com.fpt.scms.model.dto.ProjectBacklogDTO;
import com.fpt.scms.model.dto.ProjectWBS_DTO;
import com.fpt.scms.services.ProjectBacklogService;
import org.springframework.beans.factory.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import com.fpt.scms.model.entity.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


@RestController

@RequestMapping("/api/project-backlog")
public class ProjectBacklogController {

    @Autowired
    private ProjectBacklogService service;

    @GetMapping("/teacher/all")
    public ResponseEntity<Page<ProjectBacklogDTO>> getAll(
            @RequestParam(required = false) Long semesterId,
            @RequestParam(required = false) Long classId,
            @RequestParam(required = false) Long teamId,
            Pageable pageable) {

        Page<ProjectBacklogDTO> projectBacklogDTOS = service.getAll(semesterId, classId, teamId, pageable);
        return ResponseEntity.ok().body(projectBacklogDTOS);
    }
    @GetMapping("/student/all")
    public ResponseEntity<Page<ProjectBacklogDTO>> getAllForStudent(
            @RequestParam(required = false) Long semesterId,
            @RequestParam(required = false) Long classId,
            @RequestParam(required = false) Long teamId,
            Pageable pageable) {

        Page<ProjectBacklogDTO> projectBacklogDTOS = service.getAllForStudent(semesterId, classId, teamId, pageable);
        return ResponseEntity.ok().body(projectBacklogDTOS);
    }
    @GetMapping("/teacher/allByProject")
    public ResponseEntity<Page<ProjectWBS_DTO>> getAllByProject(
            @RequestParam Long projectId, Pageable pageable) {

        Page<ProjectWBS_DTO> projectWBSDtos = service.getAllByProjectId(projectId, pageable);
        return ResponseEntity.ok().body(projectWBSDtos);
    }

    @PostMapping("/teacher/import-project-backlog")
    public ResponseEntity<?> importProjects(@RequestParam("file") MultipartFile file) {
        try {
            List<String> feedback = service.importFromExcel(file);
            return ResponseEntity.ok().body(feedback);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(" " + e.getMessage());
        }
    }
    @PutMapping("/update-backlogs")
    public ResponseEntity<List<String>> updateProjectBacklogs(
            @RequestParam Long projectId,
            @RequestParam Long featureId,
            @RequestParam String functionName,
            @RequestBody List<ProjectBacklog4UpdateDTO> projectBacklogDTOs) {

        List<String> feedback = service.updateProjectBacklogs(projectId, featureId, functionName, projectBacklogDTOs);
        return ResponseEntity.ok(feedback);
    }
    @PutMapping("/update-backlog")
    public ResponseEntity<String> updateProjectBacklog(
            @RequestBody ProjectBacklogDTO projectBacklogDTO) {
        String feedback = service.updateProjectBacklog(projectBacklogDTO);
        return ResponseEntity.ok(feedback);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<Void> deleteProjectBacklogs(
            @RequestParam String functionName,
            @RequestParam Long featureId,
            @RequestParam Long projectId)
    {
         service.deleteProjectBacklogs(functionName, featureId, projectId);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/{teamId}/users")
    public ResponseEntity<List<User>> getUsersByTeamId(@PathVariable Long teamId) {
        List<User> users = service.getAllUsersByTeamId(teamId);
        return ResponseEntity.ok(users);
    }
    @PutMapping("/{id}/pkg-status")
    public ResponseEntity<String> updatePkgStatus(
            @PathVariable Long id,
            @RequestBody ProjectBacklogDTO backlogDTO) {
        String response = service.updatePkgStatus(
                id,
                backlogDTO.getSrsStatus(),
                backlogDTO.getSdsStatus(),
                backlogDTO.getCodingStatus(),
                backlogDTO.getTestingStatus()
        );
        return ResponseEntity.ok(response);
    }
}