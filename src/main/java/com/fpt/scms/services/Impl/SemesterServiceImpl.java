package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.dto.SemesterResponseDTO;
import com.fpt.scms.model.entity.Semester;
import com.fpt.scms.repository.SemesterRepository;
import com.fpt.scms.services.SemesterService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SemesterServiceImpl implements SemesterService {

    @Autowired
    private SemesterRepository semesterRepository;


    private final ModelMapper modelMapper = new ModelMapper();


    @Override
    public List<SemesterResponseDTO> getAllSemester() {
        List<Semester> semesters = semesterRepository.findAll();
        return semesters.stream()
                .map(semester -> modelMapper.map(semester, SemesterResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public SemesterResponseDTO createSemester(SemesterResponseDTO semesterDTO) {
        Semester semester = modelMapper.map(semesterDTO, Semester.class);
        Semester savedSemester = semesterRepository.save(semester);
        return modelMapper.map(savedSemester, SemesterResponseDTO.class);
    }

    @Override
    public SemesterResponseDTO getSemesterById(Long semesterId) {
        Optional<Semester> semesterOptional = semesterRepository.findById(semesterId);
        if (semesterOptional.isPresent()) {
            return modelMapper.map(semesterOptional.get(), SemesterResponseDTO.class);
        }
        throw new IllegalArgumentException("Semester not found with ID: " + semesterId);
    }

    @Override
    public SemesterResponseDTO updateSemester(Long semesterId, SemesterResponseDTO semesterDTO) {
        Semester semester = semesterRepository.findById(semesterId)
                .orElseThrow(() -> new ResourceNotFoundException("Semester", "id", semesterId));
        semester.setSemesterName(semesterDTO.getSemesterName());
        semester.setStartDate(semesterDTO.getStartDate());
        semester.setEndDate(semesterDTO.getEndDate());
        semesterRepository.save(semester);
        return modelMapper.map(semester, SemesterResponseDTO.class);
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
}
