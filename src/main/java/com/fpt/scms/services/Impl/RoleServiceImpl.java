package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.RoleResponseDTO;
import com.fpt.scms.model.entity.Role;
import com.fpt.scms.repository.RoleRepository;
import com.fpt.scms.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
@Service
public class RoleServiceImpl implements RoleService {
    @Autowired
    RoleRepository roleRepository;

    @Override
    public List<RoleResponseDTO> getAllRole() {
        return roleRepository.findAll().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public RoleResponseDTO createRole(RoleResponseDTO roleDTO) {
        Role role = new Role();
        role.setRoleName(roleDTO.getRoleName());
        role.setStatus(roleDTO.getStatus());

        Role savedRole = roleRepository.save(role);
        return mapToDTO(savedRole);
    }

    @Override
    public RoleResponseDTO getRoleById(Integer roleId) {
        Optional<Role> roleOptional = roleRepository.findById(roleId);
        if (roleOptional.isPresent()) {
            return mapToDTO(roleOptional.get());
        }
        throw new IllegalArgumentException("Role not found with ID: " + roleId);
    }

    @Override
    public RoleResponseDTO updateRole(Integer roleId, RoleResponseDTO roleDTO) {
        Optional<Role> roleOptional = roleRepository.findById(roleId);
        if (roleOptional.isPresent()) {
            Role role = roleOptional.get();
            role.setRoleName(roleDTO.getRoleName());
            role.setStatus(roleDTO.getStatus());

            Role updatedRole = roleRepository.save(role);
            return mapToDTO(updatedRole);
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

    private RoleResponseDTO mapToDTO(Role role) {
        ;
        return new RoleResponseDTO(
                role.getRoleId(),
                role.getRoleName(),
                role.getStatus()
        );
    }
}
