package com.fpt.scms.controller;


import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.dto.UserProfileDTO;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.entity.User;
import com.fpt.scms.security.CurrentUser;
import com.fpt.scms.security.UserPrincipal;
import com.fpt.scms.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    UserService userService;

    @RequestMapping(value= "hod/all", method = RequestMethod.GET, produces = "application/json")
    public List<UserResponseDTO> getAllUserForAdmin() {
        return userService.getAllUser();
    }

    @RequestMapping("/me")
    public UserProfileDTO getCurrentUser(@CurrentUser UserPrincipal userPrincipal) {
        return userService.findByEmail(userPrincipal.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userPrincipal.getId()));
    }
}