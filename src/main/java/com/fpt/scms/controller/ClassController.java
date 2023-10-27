package com.fpt.scms.controller;

import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.dto.ClassRequestDTO;
import com.fpt.scms.security.CurrentUser;
import com.fpt.scms.security.UserPrincipal;
import com.fpt.scms.services.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@PreAuthorize("hasRole('ROLE_HEADOFDEPARTMENT')")
@RequestMapping("/api/class")
public class ClassController {

    @Autowired
    private ClassService classService;

    @GetMapping("/hod/all")
    public List<ClassResponseDTO> getAllClasses() {
        return classService.getAllClasses();
    }

    @PostMapping("/hod/create")
    public ClassResponseDTO createClass(@CurrentUser UserPrincipal userPrincipal, @RequestBody ClassRequestDTO request) {
        return classService.createClass(request, userPrincipal.getId());
    }

    @PutMapping("/hod/update")
    public ClassResponseDTO updateClass(@CurrentUser UserPrincipal userPrincipal, @RequestBody ClassRequestDTO request) {
        return classService.updateClass(request, userPrincipal.getId());
    }
    @PreAuthorize("hasRole('ROLE_TEACHER')")
    @GetMapping("teacher/allByTrainer")
    public List<ClassResponseDTO> getAllClassesByTrainer(@RequestParam Long trainerId) {
        return classService.getAllClassesByTrainer(trainerId);
    }
    @GetMapping("teacher/allBySemester")
    public List<ClassResponseDTO> getAllClassBySemester(@RequestParam(required = false)  Long semesterId) {
        return classService.getAllClassesBySemester(semesterId, "ACTIVE");
    }
}