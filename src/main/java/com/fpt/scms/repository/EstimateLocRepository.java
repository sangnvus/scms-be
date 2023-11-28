package com.fpt.scms.repository;

import com.fpt.scms.model.entity.EstimateLoc;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface EstimateLocRepository extends JpaRepository<EstimateLoc,Integer> {

    @Query(value = "select e from EstimateLoc e where e.functionType=:functionType and e.language=:language")
    EstimateLoc findEstimateLocByFunctionTypeAndLanguage(@Param(value = "functionType") String functionType, @Param(value = "language") String language);
    @Modifying
    @Transactional
    @Query(value = "update EstimateLoc e set e.numberOfLocInput=:numberOfLocInput where e.functionType=:functionType and e.language=:language")
    int updateEstimateLoc(@Param("numberOfLocInput") int  numberOfLocInput,@Param(value = "functionType") String functionType, @Param("language") String language);

    @Query(value = "select e from EstimateLoc e where e.language like :language")
    List<EstimateLoc> findEstimateLocByLanguage(@Param("language")String language);
}
