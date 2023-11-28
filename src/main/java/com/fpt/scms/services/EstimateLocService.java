package com.fpt.scms.services;

import com.fpt.scms.model.entity.EstimateLoc;

import java.util.List;

public interface EstimateLocService {
    EstimateLoc addEstimateLoc(EstimateLoc estimateLoc);

    List<EstimateLoc> getAllEstimateLocs();

    void deleteEstimateLocById(int estimateId);

    List<EstimateLoc> findEstimateLocByLanguage(String language);

    EstimateLoc findNumberOfLocInputByLanguageAndFunction( String functionType,String language);
}
