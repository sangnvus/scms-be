package com.fpt.scms.model.dto;

import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.entity.Semester;
import com.fpt.scms.model.entity.User;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ClassResponseDTO {
    private Long classId;
    private String classCode;
    private UserResponseDTO trainer;
    private UserResponseDTO reviewer1;
    private UserResponseDTO reviewer2;
    private SemesterResponseDTO semester;
    private Boolean isBlock5;
    private Status status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private User createdBy;
    private User updatedBy;
}
