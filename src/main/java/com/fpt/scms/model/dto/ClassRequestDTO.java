package com.fpt.scms.model.dto;

import lombok.Getter;
import lombok.Setter;


import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
@Getter
@Setter
public class ClassRequestDTO {
    private Long classId;
    @NotBlank
    private String classCode;
    @NotNull
    private Long trainerId;
    private Long semesterId;
    private Long reviewer1Id;
    private Long reviewer2Id;
    private String status;
}
