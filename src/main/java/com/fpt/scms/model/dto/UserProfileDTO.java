package com.fpt.scms.model.dto;

import java.time.LocalDateTime;
import java.util.List;

public class UserProfileDTO {
    private Long id;              // ID
    private String fullName;     // Full Name
    private String email;        // Email
    private String image;        // Image (assuming it's a URL to the image)

    private String rollNumber;
    private String gender;
    private LocalDateTime dateOfBirth;
    private String phoneNumber;
    private String facebookLink;
    private String gitlabToken;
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

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDateTime getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDateTime dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getFacebookLink() {
        return facebookLink;
    }

    public void setFacebookLink(String facebookLink) {
        this.facebookLink = facebookLink;
    }

    public String getGitlabToken() {
        return gitlabToken;
    }

    public void setGitlabToken(String gitlabToken) {
        this.gitlabToken = gitlabToken;
    }

    public UserProfileDTO(Long id, String fullName, String email, String image, String rollNumber, String gender, LocalDateTime dateOfBirth, String phoneNumber, String facebookLink, String gitlabToken) {
        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.image = image;
        this.rollNumber = rollNumber;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.facebookLink = facebookLink;
        this.gitlabToken = gitlabToken;
    }
}
