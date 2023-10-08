package com.fpt.scms.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


public class UserResponseDTO {
    private Long id;              // ID
    private String fullName;     // Full Name
    private String email;        // Email
    private String image;        // Image (assuming it's a URL or path to the image)
    private String status;       // Status
    private List<String> role;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getRole() {
        return role;
    }

    public void setRole(List<String> role) {
        this.role = role;
    }

    public UserResponseDTO(Long id, String fullName, String email, String image, String status, List<String> role) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.image = image;
        this.status = status;
        this.role = role;
    }
}
