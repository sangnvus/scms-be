package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.dto.UserProfileDTO;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.dto.UserUpdateDTO;
import com.fpt.scms.model.entity.*;
import com.fpt.scms.repository.UserRepository;
import com.fpt.scms.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    ModelMapper modelMapper = new ModelMapper();
    @Override
    public Optional<UserProfileDTO> findByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(this::mapToDTOForProfile);
    }
    @Override
    public List<UserResponseDTO> getAllUser() {
        return userRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserProfileDTO updateUser(Long userId, UserUpdateDTO userUpdateDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userId));

        user.setFullName(userUpdateDTO.getFullName());
        user.setGender((userUpdateDTO.getGender()));
        user.setDateOfBirth(userUpdateDTO.getDateOfBirth());
        user.setPhoneNumber(userUpdateDTO.getPhoneNumber());
        user.setFacebookLink(userUpdateDTO.getFacebookLink());
        user.setGitlabToken(userUpdateDTO.getGitlabToken());
        userRepository.save(user);
        return modelMapper.map(user, UserProfileDTO.class);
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
                user.getRollNumber(),
                roleNames
        );
    }
    private UserProfileDTO mapToDTOForProfile(User user) {
        List<String> roleNames = user.getRoles().stream()
                .map(Role::getRoleName)
                .collect(Collectors.toList());

        return new UserProfileDTO(
                user.getUserId(),
                user.getFullName(),
                user.getEmail(),
                user.getAvatarImage(),
                roleNames,
                user.getRollNumber(),
                user.getGender(),
                user.getDateOfBirth(),
                user.getPhoneNumber(),
                user.getFacebookLink(),
                user.getGitlabToken()


        );
    }
}
