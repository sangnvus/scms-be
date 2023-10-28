package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Milestone;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.sql.Date;

public interface MilestoneRepository extends JpaRepository<Milestone, Long> {

    @Query(nativeQuery = true,value = "select * from milestone where class_id=1 and (from_date<=CURDATE()and to_date>=CURDATE())")
    Milestone getMilestoneByClassId(@Param("classId") long classId);
}
