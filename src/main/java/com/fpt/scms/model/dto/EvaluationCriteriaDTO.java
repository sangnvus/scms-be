package com.fpt.scms.model.dto;

import com.fpt.scms.model.entity.Iteration;
import com.fpt.scms.model.entity.Semester;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EvaluationCriteriaDTO {
    private Long criteriaId;
    private Semester semester;
    private Iteration iteration;
    private String classType;
    private PackageEvaluationDTO packageEvaluation;
    private Double evaluationWeight;
    private Double ongoingSRSWeight;
    private Double ongoingSDSWeight;
    private Double ongoingCodingWeight;
    private Double maxLoc;
    private Double projectImplementation;
    private Double finalSRSWeight;
    private Double finalSDSWeight;
    private Double teamWorkingWeight;
    private Double finalMaxLoc;
    private String status;
    private String description;
}
