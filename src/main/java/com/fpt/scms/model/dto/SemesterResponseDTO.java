package com.fpt.scms.model.dto;

import java.time.LocalDateTime;

public class SemesterResponseDTO {
    private Long semesterId;

    private String semesterName;

    private LocalDateTime startDate;

    private  LocalDateTime endDate;

    private String status;

    public SemesterResponseDTO() {
    }

    public SemesterResponseDTO(Long semesterId, String semesterName, LocalDateTime startDate, LocalDateTime endDate, String status) {
        this.semesterId = semesterId;
        this.semesterName = semesterName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public Long getSemesterId() {
        return semesterId;
    }

    public void setSemesterId(Long semesterId) {
        this.semesterId = semesterId;
    }

    public String getSemesterName() {
        return semesterName;
    }

    public void setSemesterName(String semesterName) {
        this.semesterName = semesterName;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
