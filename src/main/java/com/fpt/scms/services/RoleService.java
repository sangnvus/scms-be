package com.fpt.scms.services;

import com.fpt.scms.model.dto.RoleResponseDTO;

import java.util.List;

public interface RoleService {
    List<RoleResponseDTO> getAllRole();
    RoleResponseDTO createRole(RoleResponseDTO roleDTO);

    RoleResponseDTO getRoleById(Integer roleId);

    RoleResponseDTO updateRole(Integer roleId, RoleResponseDTO roleDTO);

    void deleteRole(Integer roleId);
    List<RoleResponseDTO> getAllActiveRole();
}
