package com.fpt.scms.services;

import com.fpt.scms.model.dto.TeamDTO;

public interface TeamService {
    TeamDTO getTeamByStudentId(Long id);
    Long createTeamForImport(String teamName, Long classId);
    TeamDTO updateTeam(TeamDTO teamDTO);
}
