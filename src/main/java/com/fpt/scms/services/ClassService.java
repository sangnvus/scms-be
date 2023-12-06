package com.fpt.scms.services;

import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.dto.ClassRequestDTO;

import java.util.List;

public interface ClassService {
    List<ClassResponseDTO> getAllClasses();
    ClassResponseDTO createClass(ClassRequestDTO classEntity, Long userId);
    ClassResponseDTO updateClass(ClassRequestDTO classEntity, Long userId);
    List<ClassResponseDTO> getAllClassesByTrainer(Long trainerId, Long semesterId);
    List<ClassResponseDTO> getAllClassesBySemester(Long semesterId, String status);
    List<ClassResponseDTO> getAllClassesBySemesterForReviewer(Long semesterId, String status);
    List<ClassResponseDTO> getAllClassesByReviewer(Long reviewerId, Long semesterId);
    ClassResponseDTO getDetailClass(Long id);
}
