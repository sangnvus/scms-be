package com.fpt.scms.services;

import com.fpt.scms.model.dto.UserProfileDTO;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.dto.UserUpdateDTO;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<UserProfileDTO> findByEmail(String email);
    List<UserResponseDTO> getAllUser();
    UserProfileDTO  updateUser(Long userId, UserUpdateDTO userUpdateDTO);


}
