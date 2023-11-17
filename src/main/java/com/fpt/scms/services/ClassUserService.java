package com.fpt.scms.services;

import com.fpt.scms.model.dto.ClassResponseDTO;
import com.fpt.scms.model.dto.ClassUserDTO;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.List;

public interface ClassUserService {
    int getCountTotalUser( Long id);
    List<ClassUserDTO> getAllClassUser(Long id);
    void importFromExcel(MultipartFile file, Long classId) throws Exception;
    List<ClassUserDTO> getClassForStudent(Long id);
    ClassUserDTO updateClassUserDTO(ClassUserDTO classUserDTO);
    ClassUserDTO deleteClassUserDTO(ClassUserDTO classUserDTO);
    @Transactional
    void deleteSelectedClassUsers(List<Long> classUserIds);
}
