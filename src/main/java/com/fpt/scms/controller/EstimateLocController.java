package com.fpt.scms.controller;

import com.fpt.scms.model.entity.EstimateLoc;
import com.fpt.scms.services.EstimateLocService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estimateLoc")
public class EstimateLocController {

    @Autowired
    EstimateLocService estimateLocService;

    @RequestMapping(value = "/getAll",method = RequestMethod.GET,produces = "application/json")
    public List<EstimateLoc> getAllEstimateLocs(){
        return estimateLocService.getAllEstimateLocs();
    }

    @RequestMapping(value = "/add",method = RequestMethod.POST,produces = "application/json")
    public EstimateLoc addEstimateLoc(@RequestBody EstimateLoc estimateLoc){
        return estimateLocService.addEstimateLoc(estimateLoc);
    }

    @RequestMapping(value = "/delete/{estimateLocId}",method = RequestMethod.GET,produces = "application/json")
    public void addEstimateLoc(@PathVariable int estimateLocId){
        estimateLocService.deleteEstimateLocById(estimateLocId);
    }

    @RequestMapping(value = "/findEstimateLocByLanguage/{language}",method = RequestMethod.GET,produces = "application/json")
    public List<EstimateLoc> findEstimateLocByLanguage(@PathVariable String language){
        return estimateLocService.findEstimateLocByLanguage(language);
    }
    @RequestMapping(value = "/findNumberOfLocInputByLanguageAndFunction/{language}/{functionType}",method = RequestMethod.GET,produces = "application/json")
    public EstimateLoc findNumberOfLocInputByLanguageAndFunction(@PathVariable String language,@PathVariable String functionType){
        return estimateLocService.findNumberOfLocInputByLanguageAndFunction(functionType,language);
    }
}


