package com.fpt.scms.services.Impl;

import com.fpt.scms.model.entity.PointEvaluation;
import com.fpt.scms.repository.PointEvaluationRepository;
import com.fpt.scms.services.PointEvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PointEvaluationImpl implements PointEvaluationService {
    @Autowired
    PointEvaluationRepository pointEvaluationRepository;
    @Override
    public PointEvaluation getPointEvaluationByTeamIdAndReviewerId(Long teamId, Long reviewerId,boolean isResit) {
        return pointEvaluationRepository.getPointEvaluationByTeamIdAndReviewerId(teamId,reviewerId,isResit);
    }

    @Override
    public PointEvaluation save(PointEvaluation pointEvaluation) {
        return pointEvaluationRepository.save(pointEvaluation);
    }
}
