package com.fpt.scms.services.Impl;

import com.fpt.scms.model.Enum.Complexity;
import com.fpt.scms.model.Enum.PackageStatus;
import com.fpt.scms.model.dto.ProjectBacklog4UpdateDTO;
import com.fpt.scms.model.dto.ProjectBacklogDTO;
import com.fpt.scms.model.dto.ProjectWBS_DTO;
import com.fpt.scms.model.entity.*;
import com.fpt.scms.repository.*;
import com.fpt.scms.security.UserPrincipal;
import com.fpt.scms.services.ProjectBacklogService;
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

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@Service
public class ProjectBacklogServiceImpl implements ProjectBacklogService {

    @Autowired
    private ProjectBacklogRepository backlogRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private FeatureRepository featureRepository;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private TeamRepository teamRepository;

    private final ModelMapper modelMapper = new ModelMapper();

    private static final Logger log = LoggerFactory.getLogger(ProjectBacklogServiceImpl.class);

    @Override
    public Page<ProjectBacklogDTO> getAll(Long semesterId, Long classId, Long teamId, Pageable pageable) {
        return backlogRepository.findAllByFilters(semesterId, classId, teamId, pageable)
                .map(entity -> modelMapper.map(entity, ProjectBacklogDTO.class));
    }
    @Override
    public Page<ProjectBacklogDTO> getAllForStudent(Long semesterId, Long classId, Long teamId, Pageable pageable) {
        UserPrincipal currentUserPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        User currentUser = userRepository.findById(currentUserPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("Current User not found"));
        return backlogRepository.findAllByFiltersForStudent(semesterId, classId, teamId,currentUser.getUserId(), pageable)
                .map(entity -> modelMapper.map(entity, ProjectBacklogDTO.class));
    }

    @Override
    public Page<ProjectWBS_DTO> getAllByProjectId(Long projectId , Pageable pageable) {
        return backlogRepository.findAllByProjectID(projectId, pageable)
                .map(entity -> modelMapper.map(entity, ProjectWBS_DTO.class));
    }

    public List<String> create(List<ProjectBacklogDTO> projectBacklogDTOs) {
         UserPrincipal currentUserPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
         User currentUser = userRepository.findById(currentUserPrincipal.getId())
                .orElseThrow(() -> new RuntimeException("Current User not found"));

        List<String> feedback = new ArrayList<>();
        List<ProjectBacklog> projectBacklogs = new ArrayList<>();

        for (ProjectBacklogDTO dto : projectBacklogDTOs) {
            ProjectBacklog projectBacklog = modelMapper.map(dto, ProjectBacklog.class);
            if (isDuplicate(dto)) {
                feedback.add("Duplicate Function: " + "'"+ dto.getFunctionName());
                continue;
            }
            projectBacklog.setCreatedBy(currentUser);
            projectBacklogs.add(projectBacklog);
        }

        Iterable<ProjectBacklog> savedBacklogs = backlogRepository.saveAll(projectBacklogs);
        long savedCount = StreamSupport.stream(savedBacklogs.spliterator(), false).count();
        feedback.add("Import Successfully "+savedCount+"!");

        return feedback;
    }


    public boolean isDuplicate(ProjectBacklogDTO backlogDTO) {
        List<ProjectBacklog> existingEntries = backlogRepository.findByFunctionNameAndFeatureAndActorAndProjectAndTeam(
                backlogDTO.getFunctionName(),
                backlogDTO.getFeature(),
                backlogDTO.getActor(),
                backlogDTO.getProject(),
                backlogDTO.getTeam()
        );
        return !existingEntries.isEmpty();
    }

    @Override
    public List<String> importFromExcel(MultipartFile file) throws Exception {
        List<String> feedback = new ArrayList<>();
        List<ProjectBacklogDTO> backlogBatch = new ArrayList<>();
        try (Workbook workbook = new XSSFWorkbook(file.getInputStream())) {
            Sheet sheet = workbook.getSheetAt(0);
            Row firstRow = sheet.getRow(0);
            String projectName = firstRow.getCell(1).getStringCellValue();
            if (projectName == null) {
                throw new RuntimeException("Missing Project Name");
            }
            UserPrincipal currentUserPrincipal = (UserPrincipal) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
            User currentUser = userRepository.findById(currentUserPrincipal.getId())
                    .orElseThrow(() -> new RuntimeException("Current User not found"));
            Project project = projectRepository.findByUserAndProjectName(projectName, currentUser.getUserId());
            if (project == null ) {
                throw new IllegalArgumentException("Not found project with name "+"'"+projectName+"'"+". Please create first!");
            }
            Row headerRow = sheet.getRow(3);
            String header = headerRow.getCell(0).getStringCellValue()
                    + " " + headerRow.getCell(1).getStringCellValue()
                    + " " + headerRow.getCell(2).getStringCellValue()
                    + " " + headerRow.getCell(3).getStringCellValue()
                    + " " + headerRow.getCell(4).getStringCellValue();
            if (!header.equals("Function Name Feature Actor(Users) Complexity LOC")) {
                throw new RuntimeException("Your file uploaded is wrong format. Please download the template!");
            }

            List<Team> teams = teamRepository.findAllByProject_ProjectIdIs(project.getProjectId());
            int firstDataRowIndex = 4;
            for (Team team : teams) {
                for (int i = firstDataRowIndex; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    if (row == null) {
                        continue;
                    }
                    Cell functionCell = row.getCell(0);
                    Cell featureCell = row.getCell(1);
                    Cell actorCell = row.getCell(2);
                    Cell complexityCell = row.getCell(3);
                    Cell locCell = row.getCell(4);

                    String function = functionCell.getStringCellValue();
                    String featureName = featureCell.getStringCellValue();
                    String actor = actorCell.getStringCellValue();
                    String complexity = complexityCell.getStringCellValue();
                    int loc = (int) locCell.getNumericCellValue();

                    // Check if feature exists, create if not
                    Feature feature = featureRepository.findFeatureByFeatureName(featureName);
                    if (feature == null) {
                        feature = new Feature();
                        feature.setFeatureName(featureName);
                        featureRepository.save(feature);
                    }

                    ProjectBacklogDTO backlog = new ProjectBacklogDTO();
                    backlog.setFunctionName(function);
                    backlog.setFeature(feature);
                    backlog.setActor(actor);
                    backlog.setComplexity(Complexity.valueOf(complexity.toUpperCase()));
                    backlog.setLoc(loc);
                    backlog.setProject(project);
                    backlog.setTeam(team);
                    backlogBatch.add(backlog);
                }
            }
            if (teams.isEmpty()){
                for (int i = firstDataRowIndex; i <= sheet.getLastRowNum(); i++) {
                    Row row = sheet.getRow(i);
                    if (row == null) {
                        continue;
                    }
                    Cell functionCell = row.getCell(0);
                    Cell featureCell = row.getCell(1);
                    Cell actorCell = row.getCell(2);
                    Cell complexityCell = row.getCell(3);
                    Cell locCell = row.getCell(4);

                    String function = functionCell.getStringCellValue();
                    String featureName = featureCell.getStringCellValue();
                    String actor = actorCell.getStringCellValue();
                    String complexity = complexityCell.getStringCellValue();
                    int loc = (int) locCell.getNumericCellValue();

                    // Check if feature exists, create if not
                    Feature feature = featureRepository.findFeatureByFeatureName(featureName);
                    if (feature == null) {
                        feature = new Feature();
                        feature.setFeatureName(featureName);
                        featureRepository.save(feature);
                    }

                    ProjectBacklogDTO backlog = new ProjectBacklogDTO();
                    backlog.setFunctionName(function);
                    backlog.setFeature(feature);
                    backlog.setActor(actor);
                    backlog.setComplexity(Complexity.valueOf(complexity.toUpperCase()));
                    backlog.setLoc(loc);
                    backlog.setProject(project);
                    backlogBatch.add(backlog);
                }
            }
            try {
                List<String> createFeedback = create(backlogBatch);
                feedback.addAll(createFeedback);
            } catch (RuntimeException e) {
                feedback.add("Error: " + e.getMessage());
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed: " + e.getMessage());
        }

        return feedback;

    }
    public List<String> updateProjectBacklogs(
            Long projectId,
            Long featureId,
            String functionName,
            List<ProjectBacklog4UpdateDTO> backlog4UpdateDTOS) {

        List<String> feedback = new ArrayList<>();
        try {
            ProjectBacklog4UpdateDTO firstDto = backlog4UpdateDTOS.get(0);

            // The projectId, featureId, and functionName are now passed as arguments.
            List<ProjectBacklog> existingBacklogs = backlogRepository.findAllByProject_ProjectIdAndFeature_FeatureIdAndFunctionName(
                    projectId, featureId, functionName);
            List<ProjectBacklog> updatedBacklogs = existingBacklogs.stream()
                    .peek(existingBacklog -> {
                        mapDtoToEntity(firstDto, existingBacklog);
                    })
                    .collect(Collectors.toList());

            backlogRepository.saveAll(updatedBacklogs);
            feedback.add("Successfully updated " + updatedBacklogs.size() + " backlogs for project ID " + projectId);
        } catch (RuntimeException e) {
            log.error("Error updating backlogs", e);
            feedback.add(e.toString());
        }
        return feedback;
}
    @Transactional
    @Override
    public void deleteProjectBacklogs(String functionName, Long featureId, Long projectId) {

        backlogRepository.deleteProjectBacklogsByFunctionNameAndFeature_FeatureIdAndProjectProjectId(functionName, featureId, projectId );
    }


    private void mapDtoToEntity(ProjectBacklog4UpdateDTO dto, ProjectBacklog entity) {
        Long featureId = dto.getFeatureId();
        if (featureId == null) {
            throw new IllegalArgumentException("Feature ID cannot be null");
        }
        Feature feature = featureRepository.getReferenceById(featureId);
        entity.setFunctionName(dto.getFunctionName());
        entity.setFeature(feature);
        entity.setActor(dto.getActor());
        entity.setComplexity(dto.getComplexity());
        entity.setLoc(dto.getLoc());
    }
    @Override
    public List<User> getAllUsersByTeamId(Long teamId) {
        return backlogRepository.findAllActiveUsersByTeamId(teamId);
    }

    public String updateProjectBacklog(ProjectBacklogDTO dto) {
        ProjectBacklog backlog = modelMapper.map(dto, ProjectBacklog.class);

        backlogRepository.save(backlog);
        return "Backlog updated successfully";
    }
    public   String updatePkgStatus(Long projectBacklogId, PackageStatus srsStatus, PackageStatus sdsStatus, PackageStatus codingStatus, PackageStatus testingStatus){
        ProjectBacklog backlog = backlogRepository.findById(projectBacklogId)
                .orElseThrow(() -> new EntityNotFoundException("ProjectBacklog not found with id: " + projectBacklogId));

        backlog.setSrsStatus(srsStatus);
        backlog.setSdsStatus(sdsStatus);
        backlog.setCodingStatus(codingStatus);
        backlog.setTestingStatus(testingStatus);
        backlog.setUpdatedAt(LocalDateTime.now());

        backlogRepository.save(backlog);
        return "Package status updated successfully";
    }
}
