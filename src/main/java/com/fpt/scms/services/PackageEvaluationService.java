package com.fpt.scms.services;

import com.fpt.scms.model.dto.OngoingDataDTO;
import com.fpt.scms.model.entity.PackageEvaluation;

import java.util.List;

public interface PackageEvaluationService {
    List<PackageEvaluation> getAllEvaluationCriteria(Long semesterId);
    void updatePackageEvaluationOG(OngoingDataDTO ongoingDataDTO);

    double getupdateOgGrade(double ogGrade);

    PackageEvaluation getPackageWeightByClassUser(Long semesterId,String classType,String iterationName,Long classUserId);

    List<PackageEvaluation> getPackageEvaluationByClassUserId(Long classUserId);
}
