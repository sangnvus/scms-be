package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.dto.UserProfileDTO;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.dto.UserUpdateDTO;
import com.fpt.scms.model.entity.*;
import com.fpt.scms.repository.RoleRepository;
import com.fpt.scms.repository.UserRepository;
import com.fpt.scms.services.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;
    @Autowired
    RoleRepository roleRepository;

    ModelMapper modelMapper = new ModelMapper();
    @Override
    public Optional<UserProfileDTO> findByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(this::mapToDTOForProfile);
    }
//    @Override
//    public List<UserResponseDTO> getAllUser() {
//        return userRepository.findAll().stream()
//                .map(this::mapToDTO)
//                .collect(Collectors.toList());
//    }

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

    @Override
    public Page<UserResponseDTO> getAllUser(int page, int size, String keyword) {
        Pageable pageable = PageRequest.of(page, size);
        return userRepository.searchByNameOrEmail(keyword, pageable)
                .map(this::mapToDTO);
    }

    @Override
    public void updateUserRoles(Long userId, List<String> roleNames) {
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Set<Role> newRoles = roleRepository.findByRoleNameIn(roleNames);
        user.setRoles(newRoles);
        userRepository.save(user);
    }

    @Override
    @Transactional
    public void updateUserStatus(Long userId, String status) {
        if (!Arrays.stream(Status.values()).anyMatch(e -> e.name().equals(status))) {
            throw new IllegalArgumentException("Invalid status value: " + status);
        }
        userRepository.updateUserStatus(userId, Status.valueOf(status));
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
