package com.fpt.scms.repository;

import com.fpt.scms.model.entity.Class;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClassRepository extends JpaRepository<Class,Long> {
    @Override
    List<Class> findAll();

    @Override
    <S extends Class> S save(S entity);

    @Override
    Optional<Class> findById(Long id);

    @Override
    void deleteById(Long id);
}
