package com.fpt.scms.model.dto;

import com.fpt.scms.model.Enum.Complexity;
import com.fpt.scms.model.Enum.PackageStatus;
import com.fpt.scms.model.Enum.Priority;
import com.fpt.scms.model.entity.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectBacklogDTO {
    private Long projectBacklogId;
    private User assignee;
    private Team team;
    private Project project;
    private Feature feature;
    private String functionName;
    private String actor;
    private Complexity complexity;
    private Integer loc;
    private Priority priority;
    private Iteration plannedCodeIteration;
    private Iteration actualCodeIteration;
    private Iteration completedIteration;
    private Float completePercentLoc;
    private Integer locIter;
    private Float locGrade;
    private String commentIter;
    private Float percentAddIter;
    private PackageStatus srsStatus;
    private PackageStatus sdsStatus;
    private PackageStatus codingStatus;
    private PackageStatus testingStatus;
    private Float documentGradeIter;
    private User createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private int rowNumber;
}
