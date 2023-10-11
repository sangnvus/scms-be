package com.fpt.scms.controller;

import com.fpt.scms.model.dto.SemesterResponseDTO;
import com.fpt.scms.services.SemesterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/semester")
public class SemesterController {
    @Autowired
    SemesterService semesterService;

    @RequestMapping(value = "hod/all", method = RequestMethod.GET, produces = "application/json")
    public List<SemesterResponseDTO> getAllSemesterForHOD() {
        return semesterService.getAllSemester();
    }

    @RequestMapping(value = "hod/add", method = RequestMethod.POST, produces = "application/json")
    public SemesterResponseDTO createSemester(@RequestBody SemesterResponseDTO semesterDTO) {
        return semesterService.createSemester(semesterDTO);
    }

    @RequestMapping(value = "hod/getById/{semesterId}", method = RequestMethod.GET, produces = "application/json")
    public SemesterResponseDTO getSemesterById(@PathVariable Long semesterId) {
        return semesterService.getSemesterById(semesterId);
    }

    @RequestMapping(value = "hod/edit/{semesterId}", method = RequestMethod.PUT, produces = "application/json")
    public SemesterResponseDTO updateSemester(@PathVariable Long semesterId, @RequestBody SemesterResponseDTO semesterDTO) {
        return semesterService.updateSemester(semesterId, semesterDTO);
    }

    @RequestMapping(value = "hod/delete/{semesterId}", method = RequestMethod.DELETE)
    public void deleteSemester(@PathVariable Long semesterId) {
        semesterService.deleteSemester(semesterId);
    }

}
