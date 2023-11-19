package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.Enum.Setting;
import com.fpt.scms.model.dto.SemesterResponseDTO;
import com.fpt.scms.model.dto.SettingDTO;
import com.fpt.scms.model.entity.Semester;
import com.fpt.scms.repository.SemesterRepository;
import com.fpt.scms.repository.SettingRepository;
import com.fpt.scms.services.SemesterService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.fpt.scms.services.SettingService;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class SemesterServiceImpl implements SemesterService {

    @Autowired
    private SemesterRepository semesterRepository;
    @Autowired
   private SettingService settingService;
    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public Page<SemesterResponseDTO> getAllSemester(int page, int size, String keyword , Integer year) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Semester> semestersPage = semesterRepository.searchByNameAndYear(keyword, year, pageable);
        return semestersPage.map(semester -> modelMapper.map(semester, SemesterResponseDTO.class));
    }

    @Override
    public SemesterResponseDTO createSemester(SemesterResponseDTO semesterDTO) {
        Semester semester = modelMapper.map(semesterDTO, Semester.class);
        Semester savedSemester = semesterRepository.save(semester);

        Long semesterId = savedSemester.getSemesterId();

        SettingDTO settingIterForClassBlock10 = new SettingDTO();
        settingIterForClassBlock10.setTypeId(semesterId);
        settingIterForClassBlock10.setSettingTitle(Setting.ITERATION_BLOCK10);
        // make default iteration of block 10 class is 3
        settingIterForClassBlock10.setSettingValue("3");
        settingService.createClassSetting(settingIterForClassBlock10, semester.getSemesterId());

        SettingDTO settingIterForClassBlock5 = new SettingDTO();
        settingIterForClassBlock5.setTypeId(semesterId);
        settingIterForClassBlock5.setSettingTitle(Setting.ITERATION_BLOCK5);
        // make default iteration of block 5 class is 3
        settingIterForClassBlock5.setSettingValue("3");
        settingService.createClassSetting(settingIterForClassBlock5, semester.getSemesterId());
        return modelMapper.map(savedSemester, SemesterResponseDTO.class);
    }

    @Override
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
    @Override
    public List<SemesterResponseDTO> getAllSemesterActive(){
        List<Semester> semesters = semesterRepository.findAllActive();
        return semesters.stream()
                .map(semester -> modelMapper.map(semester, SemesterResponseDTO.class))
                .collect(Collectors.toList());
    }
    @Override
    public SemesterResponseDTO findCurrentSemester() {
        Semester currentSemester = semesterRepository.findActiveSemester()
                .orElseThrow(() -> new ResourceNotFoundException("Semester", "Current", "No active semester found"));

        return modelMapper.map(currentSemester, SemesterResponseDTO.class);
    }
}
