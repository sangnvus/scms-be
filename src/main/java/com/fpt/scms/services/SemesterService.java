package com.fpt.scms.services;

import com.fpt.scms.model.dto.SemesterResponseDTO;
import org.springframework.data.domain.Page;

public interface SemesterService {
    Page<SemesterResponseDTO> getAllSemester(int page, int size, String keyword);
    SemesterResponseDTO createSemester(SemesterResponseDTO semesterDTO);
    SemesterResponseDTO updateSemester(SemesterResponseDTO semesterDTO);

}
