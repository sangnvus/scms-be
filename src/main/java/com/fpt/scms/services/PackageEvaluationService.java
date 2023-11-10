package com.fpt.scms.services;

import com.fpt.scms.model.dto.PackageEvaluationDTO;
import com.fpt.scms.model.entity.PackageEvaluation;

import java.util.List;

public interface PackageEvaluationService {
    List<PackageEvaluation> getAllEvaluationCriteria(Long semesterId);
    void updateIterationWeights(List<PackageEvaluationDTO> packageEvaluationDTOS);

    List<PackageEvaluation> getPackageEvaluationByClassUserId(Long classUserId);
}
