package com.fpt.scms.model.dto;

import com.fpt.scms.model.entity.Class;
import com.fpt.scms.model.entity.Project;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TeamDTO {
    private Long teamId;
    private String teamName;
    private Class classEntity;
    private Project project;
    private String gitlabUrl;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
