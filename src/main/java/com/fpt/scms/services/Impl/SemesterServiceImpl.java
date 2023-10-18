package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.dto.SemesterResponseDTO;
import com.fpt.scms.model.entity.Semester;
import com.fpt.scms.repository.SemesterRepository;
import com.fpt.scms.services.SemesterService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class SemesterServiceImpl implements SemesterService {

    @Autowired
    private SemesterRepository semesterRepository;

    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<SemesterResponseDTO> getAllSemesterActive(){
        List<Semester> semesters = semesterRepository.findAllActive();
        List<SemesterResponseDTO> responseDTOs = semesters.stream()
                .map(semester -> modelMapper.map(semester, SemesterResponseDTO.class))
                .collect(Collectors.toList());
        return responseDTOs;
    }

    @Override
    public Page<SemesterResponseDTO> getAllSemester(int page, int size, String keyword, Integer year) {
        Sort sort = Sort.by(
                Sort.Order.asc("status"),
                Sort.Order.desc("id")
        );
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Semester> semestersPage;

        if (year == null) {
            semestersPage = semesterRepository.searchByName(keyword, pageable);
        } else {
            semestersPage = semesterRepository.searchByNameAndYear(keyword, year, pageable);
        }

        return semestersPage.map(semester -> modelMapper.map(semester, SemesterResponseDTO.class));
    }



    @Override
    @Transactional
    public SemesterResponseDTO createSemester(SemesterResponseDTO semesterDTO) {
        Semester semester = modelMapper.map(semesterDTO, Semester.class);
        Semester savedSemester = semesterRepository.save(semester);
        return modelMapper.map(savedSemester, SemesterResponseDTO.class);
    }

    @Override
    @Transactional
    public SemesterResponseDTO updateSemester(SemesterResponseDTO semesterDTO) {
        Semester semester = semesterRepository.findById(semesterDTO.getSemesterId())
                .orElseThrow(() -> new ResourceNotFoundException("Semester", String.valueOf(semesterDTO.getSemesterId()), ""));
        modelMapper.map(semesterDTO, semester);
        Semester updatedSemester = semesterRepository.save(semester);
        return modelMapper.map(updatedSemester, SemesterResponseDTO.class);
    }
    @Override
    public List<String> getAllSemesterYear() {
        List<Integer> years = this.findAllDistinctYears();
        return years.stream().map(String::valueOf).collect(Collectors.toList());
    }
    @Override
    public List<Integer> findAllDistinctYears() {
        List<Integer> startYears = semesterRepository.findAllDistinctStartYears();
        List<Integer> endYears = semesterRepository.findAllDistinctEndYears();

        // Combine and deduplicate the lists
        Set<Integer> combinedYears = new HashSet<>(startYears);
        combinedYears.addAll(endYears);

        // Convert the set back to a list and sort it
        List<Integer> sortedYears = new ArrayList<>(combinedYears);
        Collections.sort(sortedYears);

        return sortedYears;
    }
}
