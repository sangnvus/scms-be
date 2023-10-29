package com.fpt.scms.services;

import com.fpt.scms.model.dto.ProjectBacklog4UpdateDTO;
import com.fpt.scms.model.dto.ProjectBacklogDTO;
import com.fpt.scms.model.dto.ProjectDTO;
import com.fpt.scms.model.dto.ProjectWBS_DTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;

import javax.transaction.Transactional;
import java.util.List;

public interface ProjectBacklogService {
    Page<ProjectBacklogDTO> getAll(Long semesterId, Long classId, Long teamId, Pageable pageable);
    Page<ProjectWBS_DTO> getAllByProjectId(Long projectId, Pageable pageable);
    List<String> create(List<ProjectBacklogDTO> projectBacklogDTOs);
    List<String> importFromExcel(MultipartFile file) throws Exception;
    List<String> updateProjectBacklogs(Long projectId, Long featureId, String functionName, List<ProjectBacklog4UpdateDTO> projectBacklog4UpdateDTOS);
    @Transactional
    void deleteProjectBacklogs(String functionName, Long featureId, Long projectId);
}
