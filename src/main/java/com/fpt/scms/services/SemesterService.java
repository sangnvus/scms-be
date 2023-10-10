package com.fpt.scms.services;

import com.fpt.scms.model.dto.SemesterResponseDTO;
import java.util.List;

public interface SemesterService {
    List<SemesterResponseDTO> getAllSemester();
    SemesterResponseDTO createSemester(SemesterResponseDTO semesterDTO);

    SemesterResponseDTO getSemesterById(Long semesterId);

    SemesterResponseDTO updateSemester(Long semesterId, SemesterResponseDTO semesterDTO);

    void deleteSemester(Long semesterId);
}
