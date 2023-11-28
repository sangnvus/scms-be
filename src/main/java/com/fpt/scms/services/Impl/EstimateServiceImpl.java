package com.fpt.scms.services.Impl;

import com.fpt.scms.model.entity.EstimateLoc;
import com.fpt.scms.repository.EstimateLocRepository;
import com.fpt.scms.services.EstimateLocService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstimateServiceImpl implements EstimateLocService {

    @Autowired
    private EstimateLocRepository estimateLocRepository;

    @Override
    public EstimateLoc addEstimateLoc(EstimateLoc estimateLoc) {
        if (estimateLocRepository.findEstimateLocByFunctionTypeAndLanguage(estimateLoc.getFunctionType(), estimateLoc.getLanguage()) == null) {
            return estimateLocRepository.save(estimateLoc);
        } else {
            estimateLocRepository.updateEstimateLoc(estimateLoc.getNumberOfLocInput(), estimateLoc.getFunctionType(), estimateLoc.getLanguage());
            return estimateLoc;
        }
    }

    @Override
    public List<EstimateLoc> getAllEstimateLocs() {
        return estimateLocRepository.findAll();
    }

    @Override
    public void deleteEstimateLocById(int estimateId) {
        estimateLocRepository.deleteById(estimateId);
    }

    @Override
    public List<EstimateLoc> findEstimateLocByLanguage(String language) {
        return estimateLocRepository.findEstimateLocByLanguage(language);
    }

    @Override
    public EstimateLoc findNumberOfLocInputByLanguageAndFunction( String functionType,String language) {
        return estimateLocRepository.findEstimateLocByFunctionTypeAndLanguage(functionType, language);
    }
}
