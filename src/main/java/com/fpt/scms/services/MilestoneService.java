package com.fpt.scms.services;

import com.fpt.scms.model.dto.MilestoneDTO;

import java.sql.Date;
import java.util.List;

public interface MilestoneService {
    List<MilestoneDTO> getAllMilestone();
    MilestoneDTO createMilestone(MilestoneDTO milestoneDTO);
    MilestoneDTO updateMilestone(MilestoneDTO milestoneDTO);
    List<MilestoneDTO> getAllActiveMilestone();
    MilestoneDTO getMilestoneByClassId(long classId);
}
