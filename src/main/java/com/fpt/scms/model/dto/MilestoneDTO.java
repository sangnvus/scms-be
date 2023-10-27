package com.fpt.scms.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MilestoneDTO {
    private Long milestoneId;
    private String milestoneName;
    private Long iterationId;
    private Long classId;
    private LocalDateTime fromDate;
    private LocalDateTime toDate;
    private String status;

}
