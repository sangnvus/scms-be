package com.fpt.scms.repository;

import com.fpt.scms.model.entity.ClassUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ClassUserRepository extends JpaRepository<ClassUser, Long> {
    @Query("SELECT COUNT(cu) FROM ClassUser cu WHERE cu.classId.classId= :classId")
    int countByClassId(@Param("classId") Long classId);
}
