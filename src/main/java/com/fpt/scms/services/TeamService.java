package com.fpt.scms.services;
import com.fpt.scms.model.dto.TeamResponseDTO;
import org.springframework.data.domain.Page;

import java.util.List;

public interface TeamService {

    Page<TeamResponseDTO> getAllTeams(int page, int size, String keyword);

    TeamResponseDTO createTeam(TeamResponseDTO teamDTO);

    TeamResponseDTO updateTeam(TeamResponseDTO teamDTO);

    TeamResponseDTO getTeamById(Long teamId);

    void deleteTeam(Long teamId);
}