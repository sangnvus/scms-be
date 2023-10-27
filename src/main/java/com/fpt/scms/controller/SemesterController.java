package com.fpt.scms.controller;

import com.fpt.scms.model.dto.RoleResponseDTO;
import com.fpt.scms.model.dto.SemesterResponseDTO;
import com.fpt.scms.services.SemesterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@PreAuthorize("hasRole('ROLE_HEADOFDEPARTMENT')")
@RequestMapping("/api/semester")
public class SemesterController {
    @Autowired
    SemesterService semesterService;

    @RequestMapping(value = "hod/all", method = RequestMethod.GET, produces = "application/json")
    public Page<SemesterResponseDTO> getAllSemesterHOD(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String keyword) {
        return semesterService.getAllSemester(page,size,keyword);
    }

    @RequestMapping(value = "hod/add", method = RequestMethod.POST, produces = "application/json")
    public SemesterResponseDTO createSemester(@RequestBody SemesterResponseDTO semesterDTO) {
        return semesterService.createSemester(semesterDTO);
    }
    @RequestMapping(value = "hod/update", method = RequestMethod.POST, produces = "application/json")
    public SemesterResponseDTO updateSemester( @RequestBody SemesterResponseDTO semesterDTO) {
        return semesterService.updateSemester( semesterDTO);
    }
    @PreAuthorize("hasRole('ROLE_TEACHER')")
    @RequestMapping(value = "hod/allActive", method = RequestMethod.GET, produces = "application/json")
    public List<SemesterResponseDTO> getAllSemesterActive(){
        return  semesterService.getAllSemesterActive();
    }

    @PreAuthorize("hasAnyRole( 'ROLE_HEADOFDEPARTMENT','ROLE_TEACHER')")
    @RequestMapping(value = "hod/years", method = RequestMethod.GET, produces = "application/json")
    public List<String> getAllSemesterYear() {
        return semesterService.getAllSemesterYear();
    }

}
