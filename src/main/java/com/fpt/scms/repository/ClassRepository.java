package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Class;
import com.fpt.scms.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface ClassRepository extends JpaRepository<Class,Long> {
    @Override
    List<Class> findAll();

    @Override
    <S extends Class> S save(S entity);

    @Override
    Optional<Class> findById(Long aLong);

    @Override
    void deleteById(Long aLong);

}
