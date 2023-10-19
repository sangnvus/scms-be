package com.fpt.scms.services;

import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.dto.ClassRequestDTO;

import java.util.List;

public interface ClassService {
    List<ClassResponseDTO> getAllClasses();
    List<ClassResponseDTO> getAllClassesByTrainer(Long trainerId);
    ClassResponseDTO createClass(ClassRequestDTO classEntity, Long userId);
    ClassResponseDTO updateClass(ClassRequestDTO classEntity, Long userId);
}
