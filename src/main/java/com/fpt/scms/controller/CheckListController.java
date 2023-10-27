package com.fpt.scms.controller;

import com.fpt.scms.model.dto.CheckListResponseDTO;
import com.fpt.scms.services.CheckListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "httpl//localhost:3000")
@PreAuthorize("hasRole('ROLE_TEACHER')")
@RequestMapping("/api/checklist")
public class CheckListController {
    @Autowired
    private CheckListService checkListService;

    @GetMapping("teacher/all")
    public List<CheckListResponseDTO> getAllCheckList(){
        return checkListService.getAllCheckLists();
    }

    @PostMapping("teacher/create")
    public CheckListResponseDTO createCheckList(@RequestBody CheckListResponseDTO responseDTO){
        return checkListService.createCheckList(responseDTO);
    }
    @PutMapping("teacher/update")
    public CheckListResponseDTO updateCheckList(@RequestBody CheckListResponseDTO responseDTO){
        return checkListService.updateCheckList(responseDTO);
    }

    @PostMapping("teacher/delete")
    public CheckListResponseDTO deleteCheckList(@RequestBody CheckListResponseDTO responseDTO){
        return checkListService.deleteCheckList(responseDTO);
    }

}
