package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Milestone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Date;

public interface MilestoneRepository extends JpaRepository<Milestone, Long> {

    @Query("select m from Milestone m where m.classId.classId=:classId and m.fromDate<=CURRENT_DATE()and m.toDate>=CURRENT_DATE()")
    Milestone getMilestoneByClassId(@Param("classId") long classId);
}
