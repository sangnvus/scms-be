package com.fpt.scms.controller;


import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.Enum.Status;
import com.fpt.scms.model.dto.UserProfileDTO;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.dto.UserUpdateDTO;
import com.fpt.scms.model.entity.User;
import com.fpt.scms.security.CurrentUser;
import com.fpt.scms.security.UserPrincipal;
import com.fpt.scms.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    UserService userService;

    @RequestMapping(value= "hod/all", method = RequestMethod.GET, produces = "application/json")
    public Page<UserResponseDTO> getAllUserForAdmin(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "") String keyword) {
        return userService.getAllUser(page, size, keyword);
    }

    @RequestMapping("/me")
    public UserProfileDTO getCurrentUser(@CurrentUser UserPrincipal userPrincipal) {
        return userService.findByEmail(userPrincipal.getEmail())
                .orElseThrow(() -> new ResourceNotFoundException("User", "id", userPrincipal.getId()));
    }
    @PutMapping("/me")
    public ResponseEntity<?> updateCurrentUser(@CurrentUser UserPrincipal userPrincipal, @RequestBody UserUpdateDTO userUpdateDTO) {
        UserProfileDTO updatedUser = userService.updateUser(userPrincipal.getId(), userUpdateDTO);
        return ResponseEntity.ok().body(updatedUser);
    }
    @PostMapping("/hod/updateRoles")
    public ResponseEntity<?> updateUserRoles(@RequestBody UserResponseDTO userResponseDTO) {
        try {
            userService.updateUserRoles(userResponseDTO, userResponseDTO.getRole());
            System.out.println("Role names: " + userResponseDTO.getRole());
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/hod/updateStatus")
    public ResponseEntity<?> updateUserStatus( @RequestBody UserResponseDTO userResponseDTO) {

        try {
            userService.updateUserStatus(userResponseDTO , String.valueOf(userResponseDTO.getStatus()));
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}