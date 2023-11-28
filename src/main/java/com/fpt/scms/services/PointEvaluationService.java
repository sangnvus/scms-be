package com.fpt.scms.services;

import com.fpt.scms.model.entity.PointEvaluation;

public interface PointEvaluationService {
    PointEvaluation getPointEvaluationByTeamIdAndReviewerId( Long teamId, Long reviewerId,boolean isResit);

    PointEvaluation save(PointEvaluation pointEvaluation);



}
