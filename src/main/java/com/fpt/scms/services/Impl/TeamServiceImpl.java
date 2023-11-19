package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.dto.TeamDTO;
import com.fpt.scms.model.entity.Class;
import com.fpt.scms.model.entity.ProjectBacklog;
import com.fpt.scms.model.entity.Team;
import com.fpt.scms.repository.ClassRepository;
import com.fpt.scms.repository.ProjectBacklogRepository;
import com.fpt.scms.repository.TeamRepository;
import com.fpt.scms.services.TeamService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private  TeamRepository teamRepository;
    @Autowired
    private ClassRepository classRepository;
    @Autowired
    private ProjectBacklogRepository backlogRepository;
    private final ModelMapper modelMapper = new ModelMapper();
    @Override
    public TeamDTO getTeamByStudentId(Long userId, Long classId) {
        Team team = teamRepository.findByStudentId(userId, classId);
        return modelMapper.map(team, TeamDTO.class);
    }
    public Team createTeamForImport(String teamName, Long classId) {
        Team existingTeam = teamRepository.findByTeamName(teamName, classId);
        if (existingTeam != null) {
            return existingTeam;
        } else {
            Team newTeam = new Team();
            newTeam.setTeamName(teamName);
            Class classEntity = classRepository.findById(classId).orElse(null);
            newTeam.setClassEntity(classEntity);
            newTeam.setCreatedAt(LocalDateTime.now());
            newTeam.setStatus("ACTIVE");
            teamRepository.save(newTeam);
            return newTeam;
        }
    }

    @Override
    public TeamDTO updateTeam(TeamDTO teamDTO) {
        Team team = teamRepository.findById(teamDTO.getTeamId())
                .orElseThrow(() -> new ResourceNotFoundException("team", String.valueOf(teamDTO.getTeamId()), ""));
        modelMapper.map(teamDTO, team);
        team.setUpdatedAt(LocalDateTime.now());

        if (team.getProject() != null) {
            List<ProjectBacklog> projectBacklogs = backlogRepository.getByProjectId(team.getProject().getProjectId());
            Team newTeam = teamRepository.findTeamByTeamId(team.getTeamId());
            for (ProjectBacklog backlog : projectBacklogs) {
                if (backlog.getTeam() == null) {
                    backlog.setTeam(team);
                    backlog.setProject(team.getProject());
                    backlogRepository.save(backlog);
                } else if (!team.equals(backlog.getTeam())) {
                    ProjectBacklog copyBacklog = new ProjectBacklog();
                    copyBacklog.setTeam(newTeam);
                    copyBacklog.setProject(backlog.getProject());
                    copyBacklog.setFeature(backlog.getFeature());
                    copyBacklog.setFunctionName(backlog.getFunctionName());
                    copyBacklog.setActor(backlog.getActor());
                    copyBacklog.setComplexity(backlog.getComplexity());
                    copyBacklog.setLoc(backlog.getLoc());
                    copyBacklog.setCreatedBy(backlog.getCreatedBy());
                    copyBacklog.setCreatedAt(backlog.getCreatedAt());
                    copyBacklog.setUpdatedAt(backlog.getUpdatedAt());

                    System.err.println("teamId: " + newTeam.getTeamId());
                    System.err.println("teamId in project backlog: " + copyBacklog.getTeam().getTeamId());
                    backlogRepository.save(copyBacklog);

                    List<ProjectBacklog> pb = backlogRepository.getByTeamId(copyBacklog.getTeam().getTeamId());
                    System.err.println(pb.toString());
                }
            }

            List<ProjectBacklog> teamProjectBacklogs = backlogRepository.getByTeamId(team.getTeamId());
            for (ProjectBacklog backlog : teamProjectBacklogs) {
                if (backlog.getProject() != null && !backlog.getProject().equals(team.getProject())) {
                    backlog.setTeam(null);
                    backlog.setAssignee(null);
                    backlog.setPlannedCodeIteration(null);
                    backlog.setActualCodeIteration(null);
                    backlog.setCompleted_iteration(null);
                    backlog.setSdsStatus(null);
                    backlog.setCodingStatus(null);
                    backlog.setCompletePercentLoc(null);
                    backlog.setLocIter1(null);
                    backlog.setLocIter2(null);
                    backlog.setLocIter3(null);
                    backlog.setLocIter4(null);
                    backlog.setLocIter5(null);
                    backlog.setLocIter6(null);
                    backlogRepository.save(backlog);
                }
            }
        }

        Team updatedTeam = teamRepository.save(team);
        return modelMapper.map(updatedTeam, TeamDTO.class);
    }


    @Override
    public List<TeamDTO> getTeamByClass(Long classId) {
       return teamRepository.findAllByClassEntity_ClassIdAndStatusIs(classId, "ACTIVE")
               .stream()
               .map(Team -> modelMapper.map(Team, TeamDTO.class))
               .collect(Collectors.toList());
    }
}
