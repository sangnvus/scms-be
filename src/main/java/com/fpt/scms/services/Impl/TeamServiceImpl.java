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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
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
        List<ProjectBacklog> projectBacklogs = backlogRepository.getByProjectId(team.getProject().getProjectId());
        for (ProjectBacklog backlog : projectBacklogs) {
            if (backlog.getTeam() == null) {
                backlog.setTeam(team);
                backlog.setProject(team.getProject());
                backlogRepository.save(backlog);
            } else if (!team.equals(backlog.getTeam())) {
                ProjectBacklog copyBacklog = new ProjectBacklog();
                copyBacklog.setTeam(team);
                copyBacklog.setProject(backlog.getProject());
                copyBacklog.setFeature(backlog.getFeature());
                copyBacklog.setFunctionName(backlog.getFunctionName());
                copyBacklog.setActor(backlog.getActor());
                copyBacklog.setComplexity(backlog.getComplexity());
                copyBacklog.setLoc(backlog.getLoc());
                copyBacklog.setCreatedBy(backlog.getCreatedBy());
                copyBacklog.setCreatedAt(backlog.getCreatedAt());
                copyBacklog.setUpdatedAt(backlog.getUpdatedAt());
                System.err.println(">>>>>>>>>>"+ copyBacklog.getTeam());
                System.err.println("pppppppppppp"+ copyBacklog.getFeature());
                backlogRepository.save(copyBacklog);
            }
        }
        List<ProjectBacklog> teamProjectBacklogs = backlogRepository.getByTeamId(team.getTeamId());
        for (ProjectBacklog backlog : teamProjectBacklogs) {
            if (backlog.getProject() != team.getProject()) {
                backlog.setTeam(null);
                backlogRepository.save(backlog);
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
