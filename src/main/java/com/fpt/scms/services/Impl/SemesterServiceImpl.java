package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.SemesterResponseDTO;
import com.fpt.scms.model.entity.Semester;
import com.fpt.scms.repository.SemesterRepository;
import com.fpt.scms.services.SemesterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SemesterServiceImpl implements SemesterService {

    @Autowired
    private SemesterRepository semesterRepository;

    @Override
    public List<SemesterResponseDTO> getAllSemester() {
        return semesterRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SemesterResponseDTO createSemester(SemesterResponseDTO semesterDTO) {
        Semester semester = new Semester();
        semester.setSemesterName(semesterDTO.getSemesterName());
        semester.setStartDate(semesterDTO.getStartDate());
        semester.setEndDate(semesterDTO.getEndDate());
        semester.setStatus(semesterDTO.getStatus());
        Semester savedSemester = semesterRepository.save(semester);
        return mapToDTO(savedSemester);
    }

    @Override
    public SemesterResponseDTO getSemesterById(Long semesterId) {
        Optional<Semester> semesterOptional = semesterRepository.findById(semesterId);
        if (semesterOptional.isPresent()) {
            return mapToDTO(semesterOptional.get());
        }
        throw new IllegalArgumentException("Semester not found with ID: " + semesterId);
    }

    @Override
    public SemesterResponseDTO updateSemester(Long semesterId, SemesterResponseDTO semesterDTO) {
        Optional<Semester> semesterOptional = semesterRepository.findById(semesterId);
        if (semesterOptional.isPresent()) {
            Semester semester = semesterOptional.get();
            semester.setSemesterName(semesterDTO.getSemesterName());
            semester.setStartDate(semesterDTO.getStartDate());
            semester.setEndDate(semesterDTO.getEndDate());
            semester.setStatus(semesterDTO.getStatus());

            Semester updatedSemester = semesterRepository.save(semester);
            return mapToDTO(updatedSemester);
        }
        throw new IllegalArgumentException("Semester not found with ID: " + semesterId);
    }

    @Override
    public void deleteSemester(Long semesterId) {
        Optional<Semester> semesterOptional = semesterRepository.findById(semesterId);
        if (semesterOptional.isPresent()) {
            semesterRepository.deleteById(semesterId);
        } else {
            throw new IllegalArgumentException("Semester not found with ID: " + semesterId);
        }
    }

    private SemesterResponseDTO mapToDTO(Semester semester) {
        return new SemesterResponseDTO(
                semester.getSemesterId(),
                semester.getSemesterName(),
                semester.getStartDate(),
                semester.getEndDate(),
                semester.getStatus()
        );
    }
}
