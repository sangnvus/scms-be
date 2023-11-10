package com.fpt.scms.controller;

import com.fpt.scms.model.entity.PackageEvaluation;
import com.fpt.scms.services.PackageEvaluationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/packageEvaluation")
public class PackageEvaluationController {
    @Autowired
    PackageEvaluationService packageEvaluationService;
    @RequestMapping(value = "/getPackageEvaluationByClassUserId/{classUserId}", method = RequestMethod.GET, produces ="application/json")
    public List<PackageEvaluation> getPackageEvaluationByClassUserId(@PathVariable Long classUserId) {
        return packageEvaluationService.getPackageEvaluationByClassUserId(classUserId);
    }
}
