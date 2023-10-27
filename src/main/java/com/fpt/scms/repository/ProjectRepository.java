package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    @Query("SELECT p FROM Project p WHERE p.createdBy.userId = ?1")
    Page<Project> findByCreatedBy(Long userId, Pageable pageable);

    @Query("SELECT p FROM Project p WHERE p.createdBy.userId = ?1 AND (p.topicName LIKE %?2% OR p.description LIKE %?2% OR p.topicCode LIKE %?2%)")
    Page<Project> findByCreatedByWithParams(  Long userId,  String searchText, Pageable pageable);

    @Query("SELECT p FROM Project p WHERE p.createdBy.userId = ?3 AND (p.topicName LIKE %?2%  OR p.topicCode LIKE %?1%)")
    Optional<Project> findExistProjectByUser(String topicCode, String topicName, Long userId);
    @Query("SELECT p FROM Project p WHERE p.createdBy.userId = ?2 AND p.topicName LIKE %?1% ")
    Project findByUserAndProjectName(String topicName, Long userId);

}

