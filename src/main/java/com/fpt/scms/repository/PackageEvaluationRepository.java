package com.fpt.scms.repository;

import com.fpt.scms.model.entity.PackageEvaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PackageEvaluationRepository extends JpaRepository<PackageEvaluation, Long> {
    @Query(value = "select p from PackageEvaluation p")
    List<PackageEvaluation> getPackageEvaluationByClassUserId(@Param("classUserId") Long classUserId);

    @Query(value = "select p from PackageEvaluation p where p.classUserId.classUserId = :classUserId and p.evaluationCriteria.criteriaId = :criteriaId")
    PackageEvaluation findByClassUserIdAndCriteriaId(Long classUserId, Long criteriaId);
}
