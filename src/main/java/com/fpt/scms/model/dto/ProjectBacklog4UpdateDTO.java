package com.fpt.scms.model.dto;

import com.fpt.scms.model.Enum.Complexity;
import com.fpt.scms.model.entity.Feature;
import com.fpt.scms.model.entity.Project;
import lombok.*;

@Getter
@Setter
@EqualsAndHashCode
@NoArgsConstructor
@AllArgsConstructor

public class ProjectBacklog4UpdateDTO {
    private Long projectId;
    private Long featureId;
    private String functionName;
    private String screenName;
    private String actor;
    private Complexity complexity;
    private Integer loc;
}
