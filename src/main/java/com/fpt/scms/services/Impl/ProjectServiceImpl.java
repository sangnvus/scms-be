package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.ProjectDTO;
import com.fpt.scms.model.dto.UserResponseDTO;
import com.fpt.scms.model.entity.Project;
import com.fpt.scms.model.entity.User;
import com.fpt.scms.repository.ProjectRepository;
import com.fpt.scms.repository.UserRepository;
import com.fpt.scms.security.UserPrincipal;
import com.fpt.scms.services.ProjectService;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.modelmapper.ModelMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private UserRepository userRepository;
    ModelMapper modelMapper = new ModelMapper();
    private static final Logger log = LoggerFactory.getLogger(ProjectServiceImpl.class);

    @Override
    public ProjectDTO findById(Long id) {
        Project project = projectRepository.findById(id).orElseThrow(() -> new RuntimeException("Project not found"));
        return modelMapper.map(project, ProjectDTO.class);
    }

    @Override
    public Page<ProjectDTO> findAll(Pageable pageable, String searchText){


        Page<Project> projects;
        if(searchText == null || searchText.trim().isEmpty()) {
            projects = projectRepository.findAll(pageable);
        } else {
            projects = projectRepository.findByTopicNameContainingOrDescriptionContainingOrTopicCodeContaining(searchText, searchText, searchText, pageable);
        }

        return projects.map(project -> {
            ProjectDTO dto = modelMapper.map(project, ProjectDTO.class);
            dto.setCreatedBy(createUserResponseFromUser(project.getCreatedBy()));
            dto.setUpdatedBy(createUserResponseFromUser(project.getUpdatedBy()));
            return dto;
        });
    }
    private UserResponseDTO createUserResponseFromUser(User user) {
        if (user == null) {
            return null;
        }

        UserResponseDTO userResponse = new UserResponseDTO();
        userResponse.setUserId(user.getUserId());
        userResponse.setFullName(user.getFullName());
        // if you need other attributes, set them here
        return userResponse;
    }

    @Override
    public ProjectDTO create(ProjectDTO projectDTO) {
        Optional<Project> existingProject = projectRepository.findByTopicCodeOrTopicName(projectDTO.getTopicCode(), projectDTO.getTopicName());

        if(existingProject.isPresent()) {
            throw new RuntimeException("Project with this topicCode or topicName already exists!");
        }
        UserPrincipal currentUserPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User currentUser = userRepository.findById(currentUserPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("Current User not found"));

        Project project = modelMapper.map(projectDTO, Project.class);
        project.setCreatedBy(currentUser);
        project.setUpdatedBy(currentUser);
        project = projectRepository.save(project);

        return modelMapper.map(project, ProjectDTO.class);
    }

    @Override
    public ProjectDTO update(ProjectDTO projectDTO) {
        Optional<Project> existingProject = projectRepository.findByTopicCodeOrTopicName(projectDTO.getTopicCode(), projectDTO.getTopicName());

        Project project = projectRepository.findById(projectDTO.getProjectId()).orElseThrow(() -> new RuntimeException("Project not found"));

        if(existingProject.isPresent() && !existingProject.get().getProjectId().equals(projectDTO.getProjectId())) {
            throw new RuntimeException("Project with this topicCode or topicName already exists!");
        }

        UserPrincipal currentUserPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User currentUser = userRepository.findById(currentUserPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("Current User not found"));

        project.setTopicCode(projectDTO.getTopicCode());
        project.setTopicName(projectDTO.getTopicName());
        project.setDescription(projectDTO.getDescription());

        project.setCreatedBy(currentUser);
        project.setUpdatedBy(currentUser);
        project = projectRepository.save(project);
        return modelMapper.map(project, ProjectDTO.class);
    }


    @Override
    public void delete(Long id) {
        projectRepository.deleteById(id);
    }

    @Override
    public void importFromExcel(MultipartFile file) throws Exception {
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            int firstDataRowIndex = 1;

            for (int i = firstDataRowIndex; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) {
                    continue;
                }
                
                Cell cellTopicCode = row.getCell(1);
                Cell cellTopicName = row.getCell(2);
                Cell cellDescription = row.getCell(3);

                ProjectDTO projectDTO = getProjectDTO(cellTopicCode, cellTopicName, cellDescription);
                create(projectDTO);
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to import data from Excel file: " + e.getMessage());
        }
    }

    private static ProjectDTO getProjectDTO(Cell cellTopicCode, Cell cellTopicName, Cell cellDescription) {
        String topicCode = cellTopicCode.getStringCellValue();
        String topicName = cellTopicName.getStringCellValue();
        // Set to empty string if description is blank or null
        DataFormatter formatter = new DataFormatter();
        String description = formatter.formatCellValue(cellDescription);

        ProjectDTO projectDTO = new ProjectDTO();
        projectDTO.setTopicCode(topicCode);
        projectDTO.setTopicName(topicName);
        projectDTO.setDescription(description);
        return projectDTO;
    }
}
