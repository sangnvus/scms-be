package com.fpt.scms.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private Long userId;         // ID
    private String fullName;     // Full Name
    private String email;        // Email
    private String image;        // Image (assuming it's a URL or path to the image)
    private String status;       // Status
    private String rollNumber;
    private List<String> role;
}
