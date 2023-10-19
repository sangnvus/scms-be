package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Class;
import com.fpt.scms.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;


public interface ClassRepository extends JpaRepository<Class,Long> {
    @Override
    List<Class> findAll();
    @Query("SELECT c FROM Class c WHERE  c.trainer.userId = :trainerId AND c.status LIKE  'ACTIVE'")
    List<Class> findAllByTrainerId(@Param("trainerId") Long trainerId);
    @Override
    <S extends Class> S save(S entity);

    @Override
    Optional<Class> findById(Long aLong);

    @Override
    void deleteById(Long aLong);
}
