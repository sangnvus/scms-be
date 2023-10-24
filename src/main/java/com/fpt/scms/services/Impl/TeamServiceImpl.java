package com.fpt.scms.services.Impl;

import com.fpt.scms.model.dto.TeamDTO;
import com.fpt.scms.model.entity.Team;
import com.fpt.scms.repository.TeamRepository;
import com.fpt.scms.services.TeamService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TeamServiceImpl implements TeamService {

    @Autowired
    private  TeamRepository teamRepository;
    private final ModelMapper modelMapper = new ModelMapper();
    @Override
    public TeamDTO getTeamByStudentId(Long id) {
        Team team = teamRepository.findByStudentId(id);
        return modelMapper.map(team, TeamDTO.class);
    }

    @Override
    public TeamDTO crateTeam(String teamName) {
        return null;
    }

    @Override
    public TeamDTO updateTeam(TeamDTO teamDTO) {
        return null;
    }
}
