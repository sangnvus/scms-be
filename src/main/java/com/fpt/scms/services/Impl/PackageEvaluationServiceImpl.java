package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.PackageEvaluationDTO;
import com.fpt.scms.model.entity.PackageEvaluation;
import com.fpt.scms.repository.PackageEvaluationRepository;
import com.fpt.scms.services.PackageEvaluationService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PackageEvaluationServiceImpl implements PackageEvaluationService {
    @Autowired
    private PackageEvaluationRepository packageEvaluationRepository;
    ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<PackageEvaluation> getAllEvaluationCriteria(Long semesterId) {
        return null;
    }

    @Override
    public void updateIterationWeights(List<PackageEvaluationDTO> packageEvaluationDTOS) {

    }

    @Override
    public List<PackageEvaluation> getPackageEvaluationByClassUserId(Long classUserId) {
        return packageEvaluationRepository.getPackageEvaluationByClassUserId(classUserId);
    }
}
