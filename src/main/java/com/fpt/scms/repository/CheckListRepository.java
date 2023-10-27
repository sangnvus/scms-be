package com.fpt.scms.repository;

import com.fpt.scms.model.entity.CheckList;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CheckListRepository extends JpaRepository<CheckList,Long> {
    @Override
    <S extends CheckList> S save(S entity);

    @Override
    Optional<CheckList> findById(Long id);

    @Override
    List<CheckList> findAll();

    @Override
    void deleteById(Long id);
}
