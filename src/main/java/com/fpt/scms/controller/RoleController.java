package com.fpt.scms.controller;

import com.fpt.scms.model.dto.RoleResponseDTO;
import com.fpt.scms.services.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/role")
public class RoleController {

    @Autowired
    RoleService roleService;

    @RequestMapping(value = "hod/all", method = RequestMethod.GET, produces = "application/json")
    public List<RoleResponseDTO> getAllRoleForHOD() {

        return roleService.getAllRole();
    }
    @RequestMapping(value = "hod/active", method = RequestMethod.GET, produces = "application/json")
    public List<RoleResponseDTO> getAllRoleActive() {

        return roleService.getAllActiveRole();
    }

    @RequestMapping(value = "hod/add", method = RequestMethod.POST, produces = "application/json")
    public RoleResponseDTO createRole(@RequestBody RoleResponseDTO roleDTO) {
        return roleService.createRole(roleDTO);
    }

    @RequestMapping(value = "hod/getById/{roleId}", method = RequestMethod.GET, produces = "application/json")
    public RoleResponseDTO getRoleById(@PathVariable Integer roleId) {

        return roleService.getRoleById(roleId);
    }

    @RequestMapping(value = "hod/edit/{roleId}", method = RequestMethod.PUT, produces = "application/json")
    public RoleResponseDTO updateRole(@PathVariable Integer roleId, @RequestBody RoleResponseDTO roleDTO) {
        return roleService.updateRole(roleId, roleDTO);
    }

    @RequestMapping(value = "hod/delete/{roleId}", method = RequestMethod.DELETE)
    public void deleteRole(@PathVariable Integer roleId) {
        roleService.deleteRole(roleId);
    }
}
