package com.fpt.scms.model.entity;

import lombok.*;

import javax.persistence.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Table(name = "package_evaluation")
public class PackageEvaluation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "package_evaluation_id")
    private Long packageEvaluationId;

    @ManyToOne
    @JoinColumn(name = "class_user_id", referencedColumnName = "class_user_id")
    private ClassUser classUserId;

    @ManyToOne
    @JoinColumn(name = "criteria_id", referencedColumnName = "criteria_id")
    private EvaluationCriteria evaluationCriteria;

    @Column(name = "Tracking_grade")
    private Long trackingGrade;

    @Column(name = "SRS_grade")
    private Double srsGrade;

    @Column(name = "SDS_grade")
    private Double sdsGrade;

    @Column(name = "Issue_grade")
    private Double issueGrade;

    @Column(name = "Team_grade")
    private Double teamGrade;

    @Column(name = "LOC")
    private Double loc;

    @Column(name = "Loc_grade")
    private Double locGrade;

    @Column(name = "Final_tracking_grade")
    private Long finalTrackingGrade;

    @Column(name = "Final_SRS_grade")
    private Double finalSrsGrade;

    @Column(name = "Final_SDS_grade")
    private Double finalSdsGrade;

    @Column(name = "Final_issue_grade")
    private Double finalIssueGrade;

    @Column(name = "Final_team_grade")
    private Double finalTeamGrade;

    @Column(name = "Final_LOC")
    private Double finalLoc;

    @Column(name = "Final_Loc_grade")
    private Double finalLocGrade;

    @Column(name = "presentation1")
    private Float presentation1;

    @Column(name = "presentation2")
    private Float presentation2;

    @Column(name = "presentation3")
    private Float presentation3;

    @Column(name = "presentation4")
    private Float presentation4;

    @Column(name = "presentation_resit1")
    private Float presentationResit1;

    @Column(name = "presentation_resit2")
    private Float presentationResit2;

    @Column(name = "presentation_resit3")
    private Float presentationResit3;

    @Column(name = "presentation_resit4")
    private Float presentationResit4;

}
