package com.fpt.scms.repository;

import com.fpt.scms.model.dto.TeamDTO;
import com.fpt.scms.model.entity.Team;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TeamRepository extends JpaRepository<Team, Long> {
    @Query("SELECT t FROM Team t JOIN ClassUser cu ON t.teamId = cu.teamId.teamId WHERE cu.userId.userId = :studentId")
    Team findByStudentId(Long studentId);
}
