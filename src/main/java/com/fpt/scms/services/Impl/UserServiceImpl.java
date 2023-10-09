package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.UserProfileDTO;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.entity.*;
import com.fpt.scms.repository.UserRepository;
import com.fpt.scms.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    @Override
    public Optional<UserProfileDTO> findByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(user -> {

                    Long id = user.getUserId();
                    String fullName = user.getFullName();
                    String userEmail = user.getEmail();
                    String image = user.getAvatarImage();
                    String rollNumber = user.getRollNumber();
                    String gender = user.getGender();
                    LocalDateTime dateOfBirth = user.getDateOfBirth();
                    String phoneNumber = user.getPhoneNumber();
                    String facebookLink = user.getFacebookLink();
                    String gitlabToken = user.getGitlabToken();

                    return new UserProfileDTO(id, fullName, userEmail, image, rollNumber, gender, dateOfBirth, phoneNumber, facebookLink, gitlabToken);
                });
    }


    @Override
    public List<UserResponseDTO> getAllUser() {
        return userRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }



    private UserResponseDTO mapToDTO(User user) {
        List<String> roleNames = user.getRoles().stream()
                .map(Role::getRoleName)
                .collect(Collectors.toList());

        return new UserResponseDTO(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getAvatarImage(),
                user.getStatus(),
                roleNames
        );
    }
}
