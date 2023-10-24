package com.fpt.scms.services;

import com.fpt.scms.model.dto.TeamDTO;

public interface TeamService {
    TeamDTO getTeamByStudentId(Long id);
    TeamDTO crateTeam(String teamName);
    TeamDTO updateTeam(TeamDTO teamDTO);
}
