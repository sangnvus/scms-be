package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.dto.IterationResponseDTO;
import com.fpt.scms.model.entity.Iteration;
import com.fpt.scms.repository.IterationRepository;
import com.fpt.scms.services.IterationService;
import com.fpt.scms.services.SettingService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class IterationServiceImpl implements IterationService {

    @Autowired
    private IterationRepository iterationRepository;
    @Autowired
    private SettingService settingService;
    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public Page<IterationResponseDTO> getAllIterations(int page, int size, String keyword) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Iteration> iterationsPage = iterationRepository.searchByName(keyword, pageable);
        return iterationsPage.map(iteration -> modelMapper.map(iteration, IterationResponseDTO.class));
    }

    @Override
    public IterationResponseDTO createIteration(IterationResponseDTO iterationDTO) {
        Iteration iteration = modelMapper.map(iterationDTO, Iteration.class);
        Iteration savedIteration = iterationRepository.save(iteration);
        return modelMapper.map(savedIteration, IterationResponseDTO.class);
    }

    @Override
    public IterationResponseDTO updateIteration(IterationResponseDTO iterationDTO) {
        Iteration iteration = iterationRepository.findById(iterationDTO.getIterationId())
                .orElseThrow(() -> new ResourceNotFoundException("Iteration", String.valueOf(iterationDTO.getIterationId()), ""));
        modelMapper.map(iterationDTO, iteration);
        Iteration updatedIteration = iterationRepository.save(iteration);
        return modelMapper.map(updatedIteration, IterationResponseDTO.class);
    }
    @Override
    public List<IterationResponseDTO> getAllIterationActive() {
        List<Iteration> activeIterations = iterationRepository.findActiveIterations();
        return activeIterations.stream()
                .map(iteration -> modelMapper.map(iteration, IterationResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<IterationResponseDTO> getFirstNActiveIterations(int count) {
        return null;
    }

    @Override
    public List<IterationResponseDTO> getAllIterationActive(Long semesterId, com.fpt.scms.model.Enum.Setting classType) {
        int number = settingService.getNumberIteration(semesterId, classType);
        List<Iteration> allActiveIterations = iterationRepository.findActiveIterations();
        List<Iteration> activeIterations = allActiveIterations.subList(0, Math.min(number, allActiveIterations.size()));
        return activeIterations.stream()
                .map(iteration -> modelMapper.map(iteration, IterationResponseDTO.class))
                .collect(Collectors.toList());
    }

}
