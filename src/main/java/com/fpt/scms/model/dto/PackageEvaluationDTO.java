package com.fpt.scms.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
    public class PackageEvaluationDTO {
        private Long packageEvaluationId;
        private ClassUserDTO classUser;
        private Long trackingGrade;
        private Double srsGrade;
        private Double sdsGrade;
        private Double issueGrade;
        private Double teamGrade;
        private Double loc;
        private Double locGrade;
        private Long finalTrackingGrade;
        private Double finalSrsGrade;
        private Double finalSdsGrade;
        private Double finalIssueGrade;
        private Double finalTeamGrade;
        private Double finalLoc;
        private Double finalLocGrade;
        private Double presentation1;
        private Double presentation2;
}
