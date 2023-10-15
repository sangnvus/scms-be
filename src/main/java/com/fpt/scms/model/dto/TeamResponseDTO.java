package com.fpt.scms.model.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TeamResponseDTO {

    private Long teamId;
    private String teamName;
    private Long classId;
    private Long projectId;
    private String gitlabUrl;
    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
