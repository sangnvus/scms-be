package com.fpt.scms.controller;

import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.dto.ClassRequestDTO;
import com.fpt.scms.security.CurrentUser;
import com.fpt.scms.security.UserPrincipal;
import com.fpt.scms.services.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/class/hod")
public class ClassController {

    @Autowired
    private ClassService classService;

    @GetMapping("/all")
    public List<ClassResponseDTO> getAllClasses() {
        return classService.getAllClasses();
    }

    @GetMapping("/allByTrainer")
    public List<ClassResponseDTO> getAllClassesByTrainer(@RequestParam Long trainerId) {
        return classService.getAllClassesByTrainer(trainerId);
    }
    @PostMapping("create")
    public ClassResponseDTO createClass(@CurrentUser UserPrincipal userPrincipal, @RequestBody ClassRequestDTO request) {
        return classService.createClass(request, userPrincipal.getId());
    }

    @PutMapping("/update")
    public ClassResponseDTO updateClass(@CurrentUser UserPrincipal userPrincipal, @RequestBody ClassRequestDTO request) {
        return classService.updateClass(request, userPrincipal.getId());
    }
}