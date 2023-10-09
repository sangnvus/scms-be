package com.fpt.scms.services;

import com.fpt.scms.model.dto.UserProfileDTO;
import com.fpt.scms.model.dto.UserResponseDTO;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<UserProfileDTO> findByEmail(String email);
    List<UserResponseDTO> getAllUser();

}
