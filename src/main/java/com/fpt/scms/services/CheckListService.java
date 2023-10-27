package com.fpt.scms.services;

import com.fpt.scms.model.dto.CheckListResponseDTO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface CheckListService {
    public List<CheckListResponseDTO> getAllCheckLists();

    public CheckListResponseDTO createCheckList(CheckListResponseDTO checkListResponseDTO );

    public CheckListResponseDTO updateCheckList(CheckListResponseDTO checkListResponseDTO);

    public CheckListResponseDTO deleteCheckList(CheckListResponseDTO checkListResponseDTO);
//    List<String> importFromExcel(MultipartFile file) throws Exception;

}
