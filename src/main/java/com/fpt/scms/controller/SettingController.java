package com.fpt.scms.controller;

import com.fpt.scms.model.dto.ClassSettingDTO;
import com.fpt.scms.model.dto.SettingDTO;
import com.fpt.scms.services.SettingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@PreAuthorize("hasRole('ROLE_HEADOFDEPARTMENT')")
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api/setting")
public class SettingController {
    @Autowired
    private SettingService settingService;
    @RequestMapping(value = "class-block5-setting/{semesterId}", method = RequestMethod.GET, produces = "application/json")
    public SettingDTO ClassBlock5Setting( @PathVariable Long semesterId) {
        return settingService.findSettingForClassBlock5(semesterId );
    }
    @RequestMapping(value = "class-block10-setting/{semesterId}", method = RequestMethod.GET, produces = "application/json")
    public SettingDTO ClassBlock10Setting( @PathVariable Long semesterId) {
        return settingService.findSettingForClassBlock10(semesterId);
    }
    @RequestMapping(value = "update",  method = RequestMethod.POST, produces = "application/json")
    public ResponseEntity<?> updateSettings(@RequestBody ClassSettingDTO classSettingDTO) {
        try {
            settingService.updateClassSetting(classSettingDTO.getBlock5Setting(), classSettingDTO.getBlock10Setting(), classSettingDTO.getSemesterId());
            return ResponseEntity.ok("Settings updated successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update settings: " + e.getMessage());
        }
    }
    @PreAuthorize(" hasRole('ROLE_STUDENT')")
    @RequestMapping(value = "iterations/{semesterId}",  method = RequestMethod.GET, produces = "application/json")
    public ResponseEntity<List<SettingDTO>> getIterationSettingsBySemesterId(@PathVariable(required = false) Long semesterId) {
        List<SettingDTO> iterationSettings = settingService.findIterationSettingsBySemesterId(semesterId);
        return ResponseEntity.ok(iterationSettings);
    }
}
