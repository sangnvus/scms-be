package com.fpt.scms.controller;

import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.dto.ProjectDTO;
import com.fpt.scms.model.dto.TeamDTO;
import com.fpt.scms.services.ProjectService;
import com.fpt.scms.services.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@PreAuthorize("hasRole('ROLE_TEACHER')")
@RequestMapping("/api/team")
public class TeamController {

    @Autowired
    private TeamService teamService;
    @Autowired
    private ProjectService projectService;
    @GetMapping("student")
    public TeamDTO getTeamByStudent(@RequestParam Long studentId){
    return teamService.getTeamByStudentId(studentId);
    }

    @RequestMapping(value = "/update", method = RequestMethod.POST, produces = "application/json")
    public TeamDTO updateSTeam(@RequestBody TeamDTO teamDTO) {
        return teamService.updateTeam(teamDTO);
    }
    @RequestMapping(value = "/getAllProject", method = RequestMethod.GET, produces = "application/json")
    public List<ProjectDTO> getAllProject() {
        return projectService.getAllProject();
    }
    @PreAuthorize("hasRole('ROLE_TEACHER') OR hasRole('ROLE_STUDENT')")
    @GetMapping("teacher/allByClass")
    public List<TeamDTO> getAllClassBySemester(@RequestParam(required = false)  Long classId) {
        return teamService.getTeamByClass(classId);
    }

}
