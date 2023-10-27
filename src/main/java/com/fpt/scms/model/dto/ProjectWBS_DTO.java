package com.fpt.scms.model.dto;

import com.fpt.scms.model.Enum.Complexity;
import com.fpt.scms.model.entity.Feature;
import com.fpt.scms.model.entity.Project;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class ProjectWBS_DTO {
    private Feature feature;
    private String functionName;
    private String actor;
    private Complexity complexity;
    private Integer loc;
    public ProjectWBS_DTO(Feature featureId, String functionName, String actor, Complexity complexity, Integer loc) {
        this.feature = featureId;
        this.functionName = functionName;
        this.actor = actor;
        this.complexity = complexity;
        this.loc = loc;
    }
}
