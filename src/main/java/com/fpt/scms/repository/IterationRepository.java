package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Iteration;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface IterationRepository extends JpaRepository<Iteration, Long> {
    @Query("SELECT i FROM Iteration i WHERE i.iterationName LIKE %?1% ")
    Page<Iteration> searchByName(String keyword, Pageable pageable);
    @Query("SELECT i FROM Iteration i WHERE i.status LIKE 'ACTIVE'")
    List<Iteration> findActiveIterations();
}
