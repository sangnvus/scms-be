package com.fpt.scms.services.Impl;

import com.fpt.scms.execption.ResourceNotFoundException;
import com.fpt.scms.model.dto.TeamDTO;
import com.fpt.scms.model.entity.Class;
import com.fpt.scms.model.entity.Team;
import com.fpt.scms.repository.ClassRepository;
import com.fpt.scms.repository.TeamRepository;
import com.fpt.scms.services.TeamService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private  TeamRepository teamRepository;
    @Autowired
    private ClassRepository classRepository;
    private final ModelMapper modelMapper = new ModelMapper();
    @Override
    public TeamDTO getTeamByStudentId(Long userId, Long classId) {
        Team team = teamRepository.findByStudentId(userId, classId);
        return modelMapper.map(team, TeamDTO.class);
    }
    public Long createTeamForImport(String teamName, Long classId) {
        Team existingTeam = teamRepository.findByTeamName(teamName, classId);
        if (existingTeam != null) {
            return existingTeam.getTeamId();
        } else {
            Team newTeam = new Team();
            newTeam.setTeamName(teamName);
            Class classEntity = classRepository.findById(classId).orElse(null);
            newTeam.setClassEntity(classEntity);
            newTeam.setCreatedAt(LocalDateTime.now());
            teamRepository.save(newTeam);
            return newTeam.getTeamId();
        }
    }

    @Override
    public TeamDTO updateTeam(TeamDTO teamDTO) {
        Team team = teamRepository.findById(teamDTO.getTeamId())
                .orElseThrow(() -> new ResourceNotFoundException("team", String.valueOf(teamDTO.getTeamId()), ""));
        modelMapper.map(teamDTO, team);
        team.setUpdatedAt(LocalDateTime.now());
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
