package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Role;
import com.fpt.scms.model.entity.Semester;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SemesterRepository  extends JpaRepository<Semester, Long> {
    @Query("SELECT s FROM Semester s WHERE s.semesterName LIKE %?1% ")
    Page<Semester> searchByName(String keyword, Pageable pageable);
}
