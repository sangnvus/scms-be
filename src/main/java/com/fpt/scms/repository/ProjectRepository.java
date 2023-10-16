package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Project;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    Page<Project> findByTopicNameContainingOrDescriptionContainingOrTopicCodeContaining (String topicName, String description, String topicCode, Pageable pageable);
    Optional<Project> findByTopicCodeOrTopicName(String topicCode, String topicName);
}

