package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Semester;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SemesterRepository  extends JpaRepository<Semester, Long> {
}
