package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.RoleResponseDTO;
import com.fpt.scms.model.entity.Role;
import com.fpt.scms.repository.RoleRepository;
import com.fpt.scms.services.RoleService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    private RoleRepository roleRepository;

    private final ModelMapper modelMapper = new ModelMapper();

    @Override
    public List<RoleResponseDTO> getAllRole() {
        List<Role> roles = roleRepository.findAll();
        return roles.stream()
                .map(role -> modelMapper.map(role, RoleResponseDTO.class))
                .collect(Collectors.toList());
    }

    @Override
    public RoleResponseDTO createRole(RoleResponseDTO roleDTO) {
        Role role = modelMapper.map(roleDTO, Role.class);
        Role savedRole = roleRepository.save(role);
        return modelMapper.map(savedRole, RoleResponseDTO.class);
    }

    @Override
    public RoleResponseDTO getRoleById(Integer roleId) {
        Optional<Role> roleOptional = roleRepository.findById(roleId);
        if (roleOptional.isPresent()) {
            return modelMapper.map(roleOptional.get(), RoleResponseDTO.class);
        }
        throw new IllegalArgumentException("Role not found with ID: " + roleId);
    }

    @Override
    public RoleResponseDTO updateRole(Integer roleId, RoleResponseDTO roleDTO) {
        Optional<Role> roleOptional = roleRepository.findById(roleId);
        if (roleOptional.isPresent()) {
            Role role = roleOptional.get();
            modelMapper.map(roleDTO, role);
            Role updatedRole = roleRepository.save(role);
            return modelMapper.map(updatedRole, RoleResponseDTO.class);
        }
        throw new IllegalArgumentException("Role not found with ID: " + roleId);
    }

    @Override
    public void deleteRole(Integer roleId) {
        Optional<Role> roleOptional = roleRepository.findById(roleId);
        if (roleOptional.isPresent()) {
            roleRepository.deleteById(roleId);
        } else {
            throw new IllegalArgumentException("Role not found with ID: " + roleId);
        }
    }

    @Override
    public List<RoleResponseDTO> getAllActiveRole() {
        List<Role> roles = roleRepository.getActiveRole();
        return roles.stream()
                .map(role -> modelMapper.map(role, RoleResponseDTO.class))
                .collect(Collectors.toList());
    }
}
