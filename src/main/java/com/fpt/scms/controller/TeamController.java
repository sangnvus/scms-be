package com.fpt.scms.controller;

import com.fpt.scms.model.dto.TeamDTO;
import com.fpt.scms.services.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@PreAuthorize("hasRole('ROLE_TEACHER')")
@RequestMapping("/api/team")
public class TeamController {

    @Autowired
    private TeamService teamService;

    @GetMapping("student")
    public TeamDTO getTeamByStudent(@RequestParam Long studentId){
    return teamService.getTeamByStudentId(studentId);
    }

}
